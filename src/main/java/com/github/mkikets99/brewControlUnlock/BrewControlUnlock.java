package com.github.mkikets99.brewControlUnlock;

import com.github.mkikets99.brewControlUnlock.listener.BrewingControl;
import com.github.mkikets99.brewControlUnlock.registries.PotionRegistry;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public final class BrewControlUnlock extends JavaPlugin {

    // Enable crating of Luck and Bad Luck potions by making a triple potions recipes...
    // will be possible extended to support multi layer in config file with multiple items recipes
    //

    private PotionRegistry pR = new PotionRegistry();

    @Override
    public void onEnable() {
        ConfigManager.getManager().setupFiles();
        pR.loadRecipes();
        // Plugin startup logic
        Bukkit.getPluginManager().registerEvents(new BrewingControl(this),this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    public PotionRegistry getpR() {
        return pR;
    }
}
