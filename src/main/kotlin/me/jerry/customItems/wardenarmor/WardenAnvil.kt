package me.jerry.customItems.wardenarmor

import org.bukkit.*
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.inventory.InventoryClickEvent
import org.bukkit.event.inventory.InventoryType
import org.bukkit.event.inventory.PrepareAnvilEvent
import org.bukkit.inventory.AnvilInventory
import org.bukkit.persistence.PersistentDataType
import org.bukkit.plugin.java.JavaPlugin

class WardenAnvil(private val plugin: JavaPlugin) : Listener {
    private val wardenHelmKey = NamespacedKey(plugin, "warden_helm")
    private val wardenChestKey = NamespacedKey(plugin, "warden_chestplate")
    private val wardenLegsKey = NamespacedKey(plugin, "warden_leggings")
    private val wardenBootsKey = NamespacedKey(plugin, "warden_boots")
    @EventHandler
    fun craftWardenArmor(e: PrepareAnvilEvent) {
        val slotOne = e.inventory.firstItem
        val slotTwo = e.inventory.secondItem
        val core = WardenCore().createWardenCore(plugin)
        if (slotTwo != core) return
        when (slotOne?.type) {
            Material.DIAMOND_HELMET -> e.result = WardenArmor().createWardenHelm(plugin, slotOne)
            Material.DIAMOND_CHESTPLATE -> e.result = WardenArmor().createWardenChestplate(plugin, slotOne)
            Material.DIAMOND_LEGGINGS -> e.result = WardenArmor().createWardenLeggings(plugin, slotOne)
            Material.DIAMOND_BOOTS -> e.result = WardenArmor().createWardenBoots(plugin, slotOne)
            else -> e.result = null
        }
    }
    @EventHandler
    fun craftWardenClick(e: InventoryClickEvent) {
        if (e.inventory.type != InventoryType.ANVIL) return
        if (e.slot != 2) return
        val inv = e.inventory as AnvilInventory
        val player = e.whoClicked
        val result = e.currentItem ?: return

        val pdc = result.itemMeta?.persistentDataContainer
        val keyType = when {
            pdc?.has(wardenHelmKey, PersistentDataType.STRING) == true -> "warden_helm"
            pdc?.has(wardenChestKey, PersistentDataType.STRING) == true -> "warden_chestplate"
            pdc?.has(wardenLegsKey, PersistentDataType.STRING) == true -> "warden_leggings"
            pdc?.has(wardenBootsKey, PersistentDataType.STRING) == true -> "warden_boots"
            else -> return
        }

        inv.firstItem = null
        inv.secondItem = null

        player.inventory.addItem(result)
        player.world.playSound(player.location, Sound.BLOCK_ANVIL_USE, 1f, 1f)
        //hitEntity?.world?.playSound(hitEntity.location, Sound.BLOCK_GLASS_BREAK, 1f, 1f)
        Bukkit.broadcastMessage("${ChatColor.GOLD}${player.name} ${ChatColor.GREEN}has crafted ${ChatColor.GOLD}${result.itemMeta.displayName}")
        e.isCancelled = true
    }
}