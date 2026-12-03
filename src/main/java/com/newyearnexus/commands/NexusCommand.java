package com.newyearnexus.commands;

import com.newyearnexus.NewYearNexus;
import com.newyearnexus.effects.ChristmasTreeManager;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

public final class NexusCommand implements CommandExecutor, TabCompleter {
    private final NewYearNexus plugin;
    public NexusCommand(NewYearNexus plugin) { this.plugin = plugin; }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0 || args[0].equalsIgnoreCase("about")) {
            sender.sendMessage(plugin.message("about").replace("%version%", plugin.getDescription().getVersion()));
            return true;
        }
        switch (args[0].toLowerCase()) {
            case "countdown" -> {
                sender.sendMessage(plugin.message("countdown").replace("%time%", plugin.countdownText()));
                return true;
            }
            case "quests":
            case "menu":
            case "mission" -> {
                if (!(sender instanceof Player player)) {
                    sender.sendMessage(plugin.message("players-only"));
                    return true;
                }
                plugin.questMenu().open(player);
                return true;
            }
            case "reload" -> {
                if (!admin(sender)) return true;
                plugin.reloadConfig();
                plugin.restartEffects();
                sender.sendMessage(plugin.message("reload"));
                return true;
            }
            case "tree" -> {
                if (!(sender instanceof Player player)) {
                    sender.sendMessage(plugin.message("players-only"));
                    return true;
                }
                if (!player.hasPermission("newyearnexus.tree")) {
                    player.sendMessage(plugin.message("no-permission"));
                    return true;
                }
                Location inFront = player.getLocation().clone()
                        .add(player.getLocation().getDirection().setY(0).normalize().multiply(3));
                int x = inFront.getBlockX(), z = inFront.getBlockZ();
                int groundY = player.getWorld().getHighestBlockYAt(x, z);
                Location base = new Location(player.getWorld(), x, groundY + 1, z);
                player.sendMessage(plugin.message(ChristmasTreeManager.create(base) ? "tree-created" : "tree-blocked"));
                return true;
            }
            case "santa" -> {
                if (!(sender instanceof Player player)) {
                    sender.sendMessage(plugin.message("players-only"));
                    return true;
                }
                if (!admin(sender)) return true;
                plugin.santa().spawn(player.getLocation());
                player.sendMessage(plugin.message("santa-spawned"));
                return true;
            }
            case "music" -> {
                if (!(sender instanceof Player player)) {
                    sender.sendMessage(plugin.message("players-only"));
                    return true;
                }
                boolean enabled = plugin.music().toggle(player);
                player.sendMessage(plugin.message(enabled ? "music-on" : "music-off"));
                return true;
            }
            case "language" -> {
                if (!admin(sender)) return true;
                if (args.length < 2 || !List.of("hy", "en", "ru").contains(args[1].toLowerCase())) {
                    sender.sendMessage(plugin.message("usage"));
                    return true;
                }
                plugin.getConfig().set("settings.language", args[1].toLowerCase());
                plugin.saveConfig();
                sender.sendMessage(plugin.message("language-set"));
                return true;
            }
            case "timezone" -> {
                if (!admin(sender)) return true;
                if (args.length < 2) {
                    sender.sendMessage(plugin.message("usage"));
                    return true;
                }
                try {
                    ZoneId.of(args[1]);
                    plugin.getConfig().set("countdown.timezone", args[1]);
                    plugin.saveConfig();
                    plugin.restartEffects();
                    sender.sendMessage(plugin.message("timezone-set").replace("%zone%", args[1]));
                } catch (Exception exception) {
                    sender.sendMessage(plugin.message("timezone-invalid"));
                }
                return true;
            }
            default -> {
                sender.sendMessage(plugin.message("usage"));
                return true;
            }
        }
    }

    private boolean admin(CommandSender sender) {
        if (sender.hasPermission("newyearnexus.admin")) return true;
        sender.sendMessage(plugin.message("no-permission"));
        return false;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        List<String> suggestions = new ArrayList<>();
        if (args.length == 1) {
            for (String value : List.of("about", "countdown", "tree", "santa", "music", "mission", "quests", "menu", "language", "timezone", "reload")) {
                if (value.startsWith(args[0].toLowerCase())) suggestions.add(value);
            }
        } else if (args.length == 2 && args[0].equalsIgnoreCase("language") && sender.hasPermission("newyearnexus.admin")) {
            for (String value : List.of("hy", "en", "ru")) if (value.startsWith(args[1].toLowerCase())) suggestions.add(value);
        }
        return suggestions;
    }
}