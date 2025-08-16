package me.jerry.customItems.allinone

import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.inventory.BrewEvent
import org.bukkit.plugin.java.JavaPlugin

class Brew(private val plugin: JavaPlugin) : Listener{
    @EventHandler
    fun brew (e: BrewEvent) {
        val inventory = e.contents
        val ingredient = inventory.ingredient
        e.results
        inventory.getItem(0)
    }
}