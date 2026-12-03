package com.newyearnexus;

import com.newyearnexus.commands.NexusCommand;
import com.newyearnexus.effects.CountdownManager;
import com.newyearnexus.effects.SnowfallManager;
import org.bukkit.ChatColor;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class NewYearNexus extends JavaPlugin {
    private SnowfallManager snowfallManager;
    private CountdownManager countdownManager;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        PluginCommand command = getCommand("nynexus");
        if (command == null) {
            getLogger().severe("Command 'nynexus' is missing from plugin.yml. Disabling plugin.");
            getServer().getPluginManager().disablePlugin(this);
            return;
        }
        snowfallManager = new SnowfallManager(this);
        countdownManager = new CountdownManager(this);
        snowfallManager.start();
        countdownManager.start();
        NexusCommand executor = new NexusCommand(this);
        command.setExecutor(executor);
        command.setTabCompleter(executor);
        if (getConfig().getBoolean("settings.enabled", true))
            getLogger().info("NewYearNexus v" + getDescription().getVersion() + " has been enabled!");
        else getLogger().warning("The plugin is loaded, but settings.enabled is false.");
    }

    @Override
    public void onDisable() {
        if (snowfallManager != null) snowfallManager.stop();
        if (countdownManager != null) countdownManager.stop();
        getLogger().info("NewYearNexus has been disabled.");
    }

    public void restartEffects() {
        if (snowfallManager != null) snowfallManager.start();
        if (countdownManager != null) countdownManager.start();
    }

    public String countdownText() {
        return countdownManager == null ? "Countdown is unavailable." : countdownManager.getRemainingText();
    }

    public String message(String path) {
        String prefix = getConfig().getString("messages.prefix", "&b&lNewYearNexus &8» ");
        String body = getConfig().getString("messages." + path, "&cMissing message: " + path);
        return ChatColor.translateAlternateColorCodes('&', prefix + body);
    }
}
