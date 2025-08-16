package me.jerry.customItems.wardenarmor

import org.bukkit.ChatColor
import org.bukkit.Material
import org.bukkit.entity.EntityType
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.block.BlockPlaceEvent
import org.bukkit.event.entity.EntityDeathEvent
import org.bukkit.inventory.ItemStack
import org.bukkit.plugin.java.JavaPlugin

class WardenDrops (private val plugin: JavaPlugin) : Listener {
    @EventHandler
    fun wardenDeath(e: EntityDeathEvent) {
        val entity = e.entity
        if (entity.type != EntityType.WARDEN) return

        e.drops.add(1, ItemStack(Material.REINFORCED_DEEPSLATE))
        return
    }

    @EventHandler
    fun onPlace(e: BlockPlaceEvent) {
        if (e.block.type != Material.REINFORCED_DEEPSLATE) return
        e.player.sendMessage("${ChatColor.RED}YOU CANT DO THIS!")
        e.isCancelled = true
    }
}