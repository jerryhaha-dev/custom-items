package me.jerry.customItems

import org.bukkit.NamespacedKey
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerJoinEvent
import org.bukkit.plugin.java.JavaPlugin

class UnlockRecipes(private val plugin: JavaPlugin) : Listener {
    private fun unlockRecipes(player: Player) {
        player.discoverRecipe(NamespacedKey(plugin, "wither_blade_recipe"))
        player.discoverRecipe(NamespacedKey(plugin, "blood_shard_recipe"))
        player.discoverRecipe(NamespacedKey(plugin, "vampire_blade_recipe"))
        player.discoverRecipe(NamespacedKey(plugin, "icefang_saber_recipe"))
        player.discoverRecipe(NamespacedKey(plugin, "2x2_pickaxe_recipe"))
        player.discoverRecipe(NamespacedKey(plugin, "pick_shard_recipe"))
        player.discoverRecipe(NamespacedKey(plugin, "three_in_one_recipe"))
        player.discoverRecipe(NamespacedKey(plugin, "warden_core_recipe"))
    }
    @EventHandler
    fun onJoin(event: PlayerJoinEvent) {
        unlockRecipes(event.player)
    }
}