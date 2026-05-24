package org.example.wleku.legendAfk

import org.bukkit.Bukkit
import org.bukkit.plugin.java.JavaPlugin

class LegendAfk : JavaPlugin() {

    override fun onEnable() {
        // Plugin startup logic

        Bukkit.getLogger().info("LegendAFK has been enabled")
        saveDefaultConfig()

        Bukkit.getPluginManager().registerEvents(EventAFK(this), this)
    }

    override fun onDisable() {
        // Plugin shutdown logic

        Bukkit.getLogger().warning("LegendAFK has been disabled.")
    }
}
