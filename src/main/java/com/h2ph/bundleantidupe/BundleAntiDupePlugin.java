package com.h2ph.bundleantidupe;

import com.h2ph.bundleantidupe.listeners.BundleAntiDupeListener;
import org.bukkit.plugin.java.JavaPlugin;

public final class BundleAntiDupePlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(new BundleAntiDupeListener(), this);
        getLogger().info("BundleAntiDupe enabled.");
    }
}
