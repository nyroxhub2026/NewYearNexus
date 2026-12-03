package com.newyearnexus.effects;

import com.newyearnexus.NewYearNexus;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitTask;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public final class NewYearMusicManager {
    private static final float[] MELODY = {
            1.00f, 1.19f, 1.34f, 1.19f, 1.50f, 1.34f, 1.19f, 1.00f,
            1.12f, 1.34f, 1.50f, 1.34f, 1.19f, 1.12f, 1.00f, 0.89f
    };
    private final NewYearNexus plugin;
    private final Set<UUID> enabledPlayers = new HashSet<>();
    private BukkitTask task;
    private int note;

    public NewYearMusicManager(NewYearNexus plugin) { this.plugin = plugin; }

    public void start() {
        stopTask();
        if (!plugin.getConfig().getBoolean("settings.enabled", true)
                || !plugin.getConfig().getBoolean("music.enabled", true)) return;
        note = 0;
        long interval = Math.max(4L, plugin.getConfig().getLong("music.note-interval-ticks", 10L));
        task = Bukkit.getScheduler().runTaskTimer(plugin, this::playNextNote, 20L, interval);
    }

    public boolean toggle(Player player) {
        UUID id = player.getUniqueId();
        if (enabledPlayers.remove(id)) return false;
        enabledPlayers.add(id);
        return true;
    }

    public void stopFor(Player player) { enabledPlayers.remove(player.getUniqueId()); }

    public void stop() {
        stopTask();
        enabledPlayers.clear();
    }

    private void stopTask() {
        if (task != null) { task.cancel(); task = null; }
    }

    private void playNextNote() {
        if (enabledPlayers.isEmpty()) return;
        float pitch = MELODY[note];
        float volume = (float) Math.max(0.0, Math.min(1.0,
                plugin.getConfig().getDouble("music.volume", 0.65)));
        for (UUID id : Set.copyOf(enabledPlayers)) {
            Player player = Bukkit.getPlayer(id);
            if (player == null || !player.isOnline()) {
                enabledPlayers.remove(id);
                continue;
            }
            player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_BELL, volume, pitch);
            if (note % 4 == 0) {
                player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_CHIME,
                        volume * 0.55f, Math.min(2.0f, pitch * 1.5f));
            }
        }
        note = (note + 1) % MELODY.length;
    }
}
