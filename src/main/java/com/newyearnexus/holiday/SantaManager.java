package com.newyearnexus.holiday;

import com.newyearnexus.NewYearNexus;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.entity.Villager;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityPickupItemEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.persistence.PersistentDataType;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.UUID;

public final class SantaManager implements Listener {
    private final NewYearNexus plugin;
    private final NamespacedKey santaKey;

    public SantaManager(NewYearNexus plugin) {
        this.plugin = plugin;
        this.santaKey = new NamespacedKey(plugin, "santa_npc");
    }

    public void spawn(Location location) {
        Villager santa = (Villager) location.getWorld().spawnEntity(location, EntityType.VILLAGER);
        santa.setCustomName(color(plugin.getConfig().getString("santa.name", "&c&lSanta Claus")));
        santa.setCustomNameVisible(true);
        santa.setAI(false);
        santa.setInvulnerable(true);
        santa.setCollidable(false);
        santa.setProfession(Villager.Profession.CLERIC);
        santa.getPersistentDataContainer().set(santaKey, PersistentDataType.BYTE, (byte) 1);
    }

    @EventHandler
    public void onSantaClick(PlayerInteractEntityEvent event) {
        Entity clicked = event.getRightClicked();
        if (!(clicked instanceof Villager)
                || !clicked.getPersistentDataContainer().has(santaKey, PersistentDataType.BYTE)) return;
        event.setCancelled(true);
        Player player = event.getPlayer();
        String date = LocalDate.now(zone()).toString();
        String path = "player-data." + player.getUniqueId() + ".gift-date";
        if (!date.equals(plugin.getConfig().getString(path, ""))) {
            plugin.getConfig().set(path, date);
            player.getInventory().addItem(new org.bukkit.inventory.ItemStack(Material.COOKIE, 12));
            player.getInventory().addItem(new org.bukkit.inventory.ItemStack(Material.GOLD_INGOT, 2));
            plugin.saveConfig();
            player.sendMessage(plugin.message("santa-gift"));
        } else {
            player.sendMessage(plugin.message("santa-again"));
        }
        player.sendMessage(plugin.message("mission-hint"));
    }

    @EventHandler
    public void onSnowballPickup(EntityPickupItemEvent event) {
        if (!(event.getEntity() instanceof Player player)
                || event.getItem().getItemStack().getType() != Material.SNOWBALL) return;
        String date = LocalDate.now(zone()).toString();
        String base = "player-data." + player.getUniqueId() + ".mission.";
        if (date.equals(plugin.getConfig().getString(base + "date", ""))
                && plugin.getConfig().getBoolean(base + "complete", false)) return;
        int count = date.equals(plugin.getConfig().getString(base + "date", ""))
                ? plugin.getConfig().getInt(base + "snowballs", 0) : 0;
        count += event.getItem().getItemStack().getAmount();
        int goal = Math.max(1, plugin.getConfig().getInt("missions.snowball-goal", 16));
        plugin.getConfig().set(base + "date", date);
        plugin.getConfig().set(base + "snowballs", count);
        if (count >= goal) {
            plugin.getConfig().set(base + "complete", true);
            player.getInventory().addItem(new org.bukkit.inventory.ItemStack(Material.EMERALD, 3));
            player.sendMessage(plugin.message("mission-complete"));
        }
        plugin.saveConfig();
    }

    public void showMission(Player player) {
        String base = "player-data." + player.getUniqueId() + ".mission.";
        String date = LocalDate.now(zone()).toString();
        int count = date.equals(plugin.getConfig().getString(base + "date", ""))
                ? plugin.getConfig().getInt(base + "snowballs", 0) : 0;
        int goal = Math.max(1, plugin.getConfig().getInt("missions.snowball-goal", 16));
        boolean complete = date.equals(plugin.getConfig().getString(base + "date", ""))
                && plugin.getConfig().getBoolean(base + "complete", false);
        String status = complete ? plugin.getConfig().getString("messages.mission-done-status", "Completed")
                : count + "/" + goal;
        player.sendMessage(plugin.message("mission-status").replace("%progress%", status));
    }

    public void removeAllSantaNpcs() {
        for (org.bukkit.World world : Bukkit.getWorlds()) {
            for (Entity entity : world.getEntities()) {
                if (entity.getPersistentDataContainer().has(santaKey, PersistentDataType.BYTE)) entity.remove();
            }
        }
    }

    private ZoneId zone() {
        try { return ZoneId.of(plugin.getConfig().getString("countdown.timezone", "Asia/Yerevan")); }
        catch (Exception ignored) { return ZoneId.of("UTC"); }
    }

    private String color(String value) { return ChatColor.translateAlternateColorCodes('&', value); }
}
