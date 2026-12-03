package com.newyearnexus.effects;

import com.newyearnexus.NewYearNexus;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.FireworkEffect;
import org.bukkit.Location;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Player;
import org.bukkit.inventory.meta.FireworkMeta;
import org.bukkit.scheduler.BukkitTask;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeParseException;

public final class CountdownManager {
    private final NewYearNexus plugin;
    private BukkitTask countdownTask;
    private BukkitTask fireworksTask;
    private ZonedDateTime target;

    public CountdownManager(NewYearNexus plugin) { this.plugin = plugin; }

    public void start() {
        stop();
        if (!plugin.getConfig().getBoolean("settings.enabled", true)
                || !plugin.getConfig().getBoolean("countdown.enabled", true)) return;
        try {
            ZoneId zone = ZoneId.of(plugin.getConfig().getString("countdown.timezone", "Asia/Yerevan"));
            LocalDateTime dateTime = LocalDateTime.parse(
                    plugin.getConfig().getString("countdown.target", "2027-01-01T00:00:00"));
            target = dateTime.atZone(zone);
        } catch (DateTimeParseException | java.time.DateTimeException exception) {
            plugin.getLogger().severe("Invalid countdown date or timezone: " + exception.getMessage());
            return;
        }
        countdownTask = Bukkit.getScheduler().runTaskTimer(plugin, this::tick, 20L, 20L);
        tick();
    }

    public void stop() {
        if (countdownTask != null) { countdownTask.cancel(); countdownTask = null; }
        if (fireworksTask != null) { fireworksTask.cancel(); fireworksTask = null; }
    }

    public String getRemainingText() {
        if (target == null) return "Countdown is unavailable. Check the configuration.";
        Duration d = Duration.between(ZonedDateTime.now(target.getZone()), target);
        if (d.isNegative() || d.isZero()) return "The New Year celebration has begun!";
        return String.format("%d days, %02d hours, %02d minutes, %02d seconds",
                d.toDays(), d.toHoursPart(), d.toMinutesPart(), d.toSecondsPart());
    }

    private void tick() {
        if (target == null || plugin.getConfig().getBoolean("countdown.completed", false)) return;
        if (!ZonedDateTime.now(target.getZone()).isBefore(target)) celebrate();
    }

    private void celebrate() {
        plugin.getConfig().set("countdown.completed", true);
        plugin.saveConfig();
        String msg = plugin.getConfig().getString("messages.new-year",
                "&6&lHAPPY NEW YEAR 2027! &aWelcome to a new adventure!");
        Bukkit.broadcastMessage(org.bukkit.ChatColor.translateAlternateColorCodes('&', msg));
        if (!plugin.getConfig().getBoolean("fireworks.enabled", true)) return;

        final int[] bursts = {0};
        final int maxBursts = Math.max(1, Math.min(10, plugin.getConfig().getInt("fireworks.bursts", 4)));
        fireworksTask = Bukkit.getScheduler().runTaskTimer(plugin, () -> {
            for (Player player : Bukkit.getOnlinePlayers()) {
                Location loc = player.getLocation().clone().add(0, 2, 0);
                Firework firework = player.getWorld().spawn(loc, Firework.class);
                FireworkMeta meta = firework.getFireworkMeta();
                meta.addEffect(FireworkEffect.builder().with(FireworkEffect.Type.BALL_LARGE)
                        .withColor(Color.RED, Color.GREEN, Color.YELLOW).withFade(Color.WHITE)
                        .trail(true).flicker(true).build());
                meta.setPower(1);
                firework.setFireworkMeta(meta);
            }
            if (++bursts[0] >= maxBursts) {
                fireworksTask.cancel();
                fireworksTask = null;
            }
        }, 0L, 20L);
    }
}
