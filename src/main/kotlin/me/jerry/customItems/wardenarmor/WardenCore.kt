package me.jerry.customItems.wardenarmor

import net.md_5.bungee.api.ChatColor
import org.bukkit.Material
import org.bukkit.NamespacedKey
import org.bukkit.inventory.ItemStack
import org.bukkit.persistence.PersistentDataType
import org.bukkit.plugin.java.JavaPlugin

class WardenCore {
    fun createWardenCore(plugin: JavaPlugin) : ItemStack {
        val core = ItemStack(Material.REINFORCED_DEEPSLATE)
        val meta = core.itemMeta

        meta.setDisplayName("${ChatColor.BLUE}WARDEN CORE")
        meta.lore = listOf("${ChatColor.GRAY}ᴜꜱᴇᴅ ᴛᴏ ᴄʀᴀꜰᴛ ᴡᴀʀᴅᴇɴ ᴀʀᴍᴏʀ (ᴜꜱᴇ ɪɴ ᴀɴᴠɪʟ)")
        meta.setEnchantmentGlintOverride(true)

        val key = NamespacedKey(plugin, "warden_core")
        meta.persistentDataContainer.set(key, PersistentDataType.STRING, "warden_core")

        core.itemMeta = meta
        return core
    }
}