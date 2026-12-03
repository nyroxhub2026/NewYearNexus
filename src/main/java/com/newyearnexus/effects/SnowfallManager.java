package com.newyearnexus.effects;

import com.newyearnexus.NewYearNexus;
import org.bukkit.Bukkit;
import org.bukkit.Particle;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitTask;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public final class SnowfallManager {

    private final NewYearNexus plugin;
    private BukkitTask task;

    public SnowfallManager(NewYearNexus plugin) {
        this.plugin = plugin;
    }

    public void start() {
        stop();
        if (!plugin.getConfig().getBoolean("settings.enabled", true)
                || !plugin.getConfig().getBoolean("holiday.snowfall.enabled", true)) {
            return;
        }

        task = Bukkit.getScheduler().runTaskTimer(plugin, () -> {
            List<String> worlds = plugin.getConfig().getStringList("holiday.snowfall.worlds");
            int amount = Math.max(1, Math.min(100,
                    plugin.getConfig().getInt("holiday.snowfall.amount", 12)));

            for (Player player : Bukkit.getOnlinePlayers()) {
                if (!worlds.isEmpty() && !worlds.contains(player.getWorld().getName())) {
                    continue;
                }

                World world = player.getWorld();
                ThreadLocalRandom random = ThreadLocalRandom.current();
                double x = player.getLocation().getX() + random.nextDouble(-8.0, 8.0);
                double y = player.getLocation().getY() + random.nextDouble(2.0, 8.0);
                double z = player.getLocation().getZ() + random.nextDouble(-8.0, 8.0);

                world.spawnParticle(Particle.SNOWFLAKE, x, y, z, amount,
                        4.0, 3.0, 4.0, 0.01);
            }
        }, 20L, 40L);
    }

    public void stop() {
        if (task != null) {
            task.cancel();
            task = null;
        }
    }
}
