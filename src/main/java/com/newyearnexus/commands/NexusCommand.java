package com.newyearnexus.commands;

import com.newyearnexus.NewYearNexus;
import com.newyearnexus.effects.ChristmasTreeManager;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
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
        if (args[0].equalsIgnoreCase("countdown")) {
            sender.sendMessage(plugin.message("countdown").replace("%time%", plugin.countdownText()));
            return true;
        }
        if (args[0].equalsIgnoreCase("reload")) {
            if (!sender.hasPermission("newyearnexus.admin")) {
                sender.sendMessage(plugin.message("no-permission"));
                return true;
            }
            plugin.reloadConfig();
            plugin.restartEffects();
            sender.sendMessage(plugin.message("reload"));
            return true;
        }
        if (args[0].equalsIgnoreCase("tree")) {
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
            if (ChristmasTreeManager.create(base)) player.sendMessage(plugin.message("tree-created"));
            else player.sendMessage(plugin.message("tree-blocked"));
            return true;
        }
        sender.sendMessage(plugin.message("usage"));
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        List<String> suggestions = new ArrayList<>();
        if (args.length == 1) {
            if ("about".startsWith(args[0].toLowerCase())) suggestions.add("about");
            if ("countdown".startsWith(args[0].toLowerCase())) suggestions.add("countdown");
            if (sender.hasPermission("newyearnexus.admin") && "reload".startsWith(args[0].toLowerCase()))
                suggestions.add("reload");
            if (sender.hasPermission("newyearnexus.tree") && "tree".startsWith(args[0].toLowerCase()))
                suggestions.add("tree");
        }
        return suggestions;
    }
}
