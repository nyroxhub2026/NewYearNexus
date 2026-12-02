package com.newyearnexus.commands;

import com.newyearnexus.NewYearNexus;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

import java.util.ArrayList;
import java.util.List;

public final class NexusCommand implements CommandExecutor, TabCompleter {

    private final NewYearNexus plugin;

    public NexusCommand(NewYearNexus plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0 || args[0].equalsIgnoreCase("about")) {
            sender.sendMessage(plugin.message("about")
                    .replace("%version%", plugin.getDescription().getVersion()));
            return true;
        }

        if (args[0].equalsIgnoreCase("reload")) {
            if (!sender.hasPermission("newyearnexus.admin")) {
                sender.sendMessage(plugin.message("no-permission"));
                return true;
            }

            plugin.reloadConfig();
            sender.sendMessage(plugin.message("reload"));
            return true;
        }

        sender.sendMessage(plugin.message("usage"));
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        List<String> suggestions = new ArrayList<>();
        if (args.length == 1) {
            if ("about".startsWith(args[0].toLowerCase())) {
                suggestions.add("about");
            }
            if (sender.hasPermission("newyearnexus.admin")
                    && "reload".startsWith(args[0].toLowerCase())) {
                suggestions.add("reload");
            }
        }
        return suggestions;
    }
}
