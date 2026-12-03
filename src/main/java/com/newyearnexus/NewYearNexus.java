package com.newyearnexus;

import com.newyearnexus.commands.NexusCommand;
import com.newyearnexus.effects.CountdownManager;
import com.newyearnexus.effects.NewYearMusicManager;
import com.newyearnexus.effects.SnowfallManager;
import com.newyearnexus.holiday.SantaManager;
import com.newyearnexus.gui.ChristmasQuestMenu;
import org.bukkit.ChatColor;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class NewYearNexus extends JavaPlugin {
    private SnowfallManager snowfallManager;
    private CountdownManager countdownManager;
    private NewYearMusicManager musicManager;
    private SantaManager santaManager;
    private ChristmasQuestMenu questMenu;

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
        musicManager = new NewYearMusicManager(this);
        santaManager = new SantaManager(this);
        questMenu = new ChristmasQuestMenu(this);
        getServer().getPluginManager().registerEvents(santaManager, this);
        getServer().getPluginManager().registerEvents(questMenu, this);
        snowfallManager.start();
        countdownManager.start();
        musicManager.start();
        NexusCommand executor = new NexusCommand(this);
        command.setExecutor(executor);
        command.setTabCompleter(executor);
        getLogger().info("NewYearNexus v" + getDescription().getVersion() + " has been enabled!");
    }

    @Override
    public void onDisable() {
        if (snowfallManager != null) snowfallManager.stop();
        if (countdownManager != null) countdownManager.stop();
        if (musicManager != null) musicManager.stop();
        getLogger().info("NewYearNexus has been disabled.");
    }

    public void restartEffects() {
        if (snowfallManager != null) snowfallManager.start();
        if (countdownManager != null) countdownManager.start();
        if (musicManager != null) musicManager.start();
    }

    public String countdownText() {
        return countdownManager == null ? "—" : countdownManager.getRemainingText();
    }

    public NewYearMusicManager music() { return musicManager; }
    public SantaManager santa() { return santaManager; }
    public ChristmasQuestMenu questMenu() { return questMenu; }

    public String text(String path) {
        String language = getConfig().getString("settings.language", "hy").toLowerCase();
        if (!language.equals("hy") && !language.equals("en") && !language.equals("ru")) language = "en";
        String body = getConfig().getString("messages.translations." + language + "." + path,
                getConfig().getString("messages.translations.en." + path, path));
        return ChatColor.translateAlternateColorCodes('&', body);
    }

    public String message(String path) {
        String prefix = getConfig().getString("messages.translations."
                + getConfig().getString("settings.language", "hy") + ".prefix", "&b&lNewYearNexus &8» ");
        return ChatColor.translateAlternateColorCodes('&', prefix) + text(path);
    }
}