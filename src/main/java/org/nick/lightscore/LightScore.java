package org.nick.lightscore;

import org.bukkit.plugin.java.JavaPlugin;

public final class LightScore extends JavaPlugin {
    public static JavaPlugin instance;

    @Override
    public void onEnable() {
        // Plugin startup logic
        instance=this;


    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
