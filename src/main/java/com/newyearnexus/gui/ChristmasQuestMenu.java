package com.newyearnexus.gui;

import com.newyearnexus.NewYearNexus;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Arrays;
import java.util.Collections;

public final class ChristmasQuestMenu implements Listener {
    private final NewYearNexus plugin;

    public ChristmasQuestMenu(NewYearNexus plugin) {
        this.plugin = plugin;
    }

    public void open(Player player) {
        String lang = plugin.getConfig().getString("settings.language", "hy").toLowerCase();
        MenuHolder holder = new MenuHolder();
        Inventory inventory = Bukkit.createInventory(holder, 27, color(title(lang)));
        holder.setInventory(inventory);

        for (int slot = 0; slot < 27; slot++) {
            if (slot < 9 || slot > 17 || slot % 9 == 0 || slot % 9 == 8) {
                Material pane = (slot % 2 == 0) ? Material.RED_STAINED_GLASS_PANE : Material.GREEN_STAINED_GLASS_PANE;
                inventory.setItem(slot, item(pane, " ", Collections.emptyList()));
            }
        }

        int goal = Math.max(1, plugin.getConfig().getInt("missions.snowball-goal", 16));
        String date = LocalDate.now(zone()).toString();
        String base = "player-data." + player.getUniqueId() + ".mission.";
        int count = date.equals(plugin.getConfig().getString(base + "date", ""))
                ? plugin.getConfig().getInt(base + "snowballs", 0) : 0;
        boolean complete = date.equals(plugin.getConfig().getString(base + "date", ""))
                && plugin.getConfig().getBoolean(base + "complete", false);
        String progress = complete ? doneText(lang) : Math.min(count, goal) + "/" + goal;

        inventory.setItem(11, item(Material.SNOWBALL, questTitle(lang), Arrays.asList(
                line(lang, "quest-desc"),
                line(lang, "quest-progress") + progress,
                line(lang, "quest-goal") + goal,
                line(lang, "quest-click")
        )));
        inventory.setItem(13, item(Material.EMERALD, rewardTitle(lang), Arrays.asList(
                line(lang, "reward-desc"),
                line(lang, "reward-count"),
                line(lang, "reward-condition")
        )));
        inventory.setItem(15, item(Material.NOTE_BLOCK, musicTitle(lang), Arrays.asList(
                line(lang, "music-desc"),
                line(lang, "music-click")
        )));
        inventory.setItem(22, item(Material.BARRIER, closeTitle(lang), Collections.singletonList(line(lang, "close-desc"))));

        player.openInventory(inventory);
    }

    @EventHandler
    public void onMenuClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player player)) return;
        Inventory top = event.getView().getTopInventory();
        if (!(top.getHolder() instanceof MenuHolder)) return;
        event.setCancelled(true);
        if (event.getClickedInventory() == null || event.getClickedInventory() != top) return;

        String lang = plugin.getConfig().getString("settings.language", "hy").toLowerCase();
        int slot = event.getRawSlot();
        if (slot == 15) {
            boolean enabled = plugin.music().toggle(player);
            player.sendMessage(plugin.message(enabled ? "music-on" : "music-off"));
            open(player);
        } else if (slot == 11) {
            player.sendMessage(plugin.message("mission-hint"));
        } else if (slot == 22) {
            player.closeInventory();
        }
    }

    @EventHandler
    public void onMenuDrag(InventoryDragEvent event) {
        if (event.getView().getTopInventory().getHolder() instanceof MenuHolder) {
            event.setCancelled(true);
        }
    }

    private ItemStack item(Material material, String name, java.util.List<String> lore) {
        ItemStack stack = new ItemStack(material);
        ItemMeta meta = stack.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(color(name));
            meta.setLore(lore);
            stack.setItemMeta(meta);
        }
        return stack;
    }

    private ZoneId zone() {
        try {
            return ZoneId.of(plugin.getConfig().getString("countdown.timezone", "Asia/Yerevan"));
        } catch (Exception ignored) {
            return ZoneId.of("UTC");
        }
    }

    private String color(String text) {
        return ChatColor.translateAlternateColorCodes('&', text);
    }

    private String title(String l) {
        if (l.equals("hy")) return "&8✦ &cԱմանորյա &fԱռաջադրանքներ &8✦";
        if (l.equals("ru")) return "&8✦ &cРождественские &fЗадания &8✦";
        return "&8✦ &cChristmas &fQuests &8✦";
    }
    private String questTitle(String l) {
        if (l.equals("hy")) return "&b❄ Օրվա ձնագնդիների առաջադրանք";
        if (l.equals("ru")) return "&b❄ Задание дня: снежки";
        return "&b❄ Daily Snowball Quest";
    }
    private String rewardTitle(String l) {
        if (l.equals("hy")) return "&6✦ Պարգև";
        if (l.equals("ru")) return "&6✦ Награда";
        return "&6✦ Quest Reward";
    }
    private String musicTitle(String l) {
        if (l.equals("hy")) return "&d♫ Ամանորյա երաժշտություն";
        if (l.equals("ru")) return "&d♫ Новогодняя музыка";
        return "&d♫ New Year Music";
    }
    private String closeTitle(String l) {
        if (l.equals("hy")) return "&cՓակել";
        if (l.equals("ru")) return "&cЗакрыть";
        return "&cClose Menu";
    }
    private String doneText(String l) {
        if (l.equals("hy")) return "&aԿատարված է";
        if (l.equals("ru")) return "&aВыполнено";
        return "&aCompleted";
    }
    private String line(String l, String key) {
        switch (key) {
            case "quest-desc":
                if (l.equals("hy")) return "&7Հավաքիր ձնագնդիներ՝ տոնական պարգև ստանալու համար";
                if (l.equals("ru")) return "&7Собирайте снежки и получите праздничную награду";
                return "&7Collect snowballs to earn a festive reward";
            case "quest-progress":
                if (l.equals("hy")) return "&eԱռաջընթաց՝ &f";
                if (l.equals("ru")) return "&eПрогресс: &f";
                return "&eProgress: &f";
            case "quest-goal":
                if (l.equals("hy")) return "&eՆպատակ՝ &f";
                if (l.equals("ru")) return "&eЦель: &f";
                return "&eGoal: &f";
            case "quest-click":
                if (l.equals("hy")) return "&aՍեղմիր՝ առաջադրանքի մասին";
                if (l.equals("ru")) return "&aНажмите для подробностей";
                return "&aClick for quest details";
            case "reward-desc":
                if (l.equals("hy")) return "&7Առաջադրանքն ավարտելուց հետո";
                if (l.equals("ru")) return "&7После выполнения задания";
                return "&7When the quest is completed";
            case "reward-count":
                if (l.equals("hy")) return "&a+3 զմրուխտ";
                if (l.equals("ru")) return "&a+3 изумруда";
                return "&a+3 emeralds";
            case "reward-condition":
                if (l.equals("hy")) return "&8Պարգևը տրվում է ավտոմատ";
                if (l.equals("ru")) return "&8Награда выдаётся автоматически";
                return "&8Reward is granted automatically";
            case "music-desc":
                if (l.equals("hy")) return "&7Միացրու կամ անջատիր մեղեդին";
                if (l.equals("ru")) return "&7Включите или выключите мелодию";
                return "&7Toggle the festive melody";
            case "music-click":
                if (l.equals("hy")) return "&eՍեղմիր՝ փոխելու համար";
                if (l.equals("ru")) return "&eНажмите, чтобы переключить";
                return "&eClick to toggle";
            case "close-desc":
                if (l.equals("hy")) return "&7Փակել այս պատուհանը";
                if (l.equals("ru")) return "&7Закрыть это меню";
                return "&7Close this menu";
            default:
                return "";
        }
    }

    private static final class MenuHolder implements InventoryHolder {
        private Inventory inventory;
        void setInventory(Inventory inventory) { this.inventory = inventory; }
        @Override
        public Inventory getInventory() { return inventory; }
    }
}