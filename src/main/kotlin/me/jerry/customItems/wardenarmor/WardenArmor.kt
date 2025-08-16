package me.jerry.customItems.wardenarmor

import net.md_5.bungee.api.ChatColor
import org.bukkit.Material
import org.bukkit.NamespacedKey
import org.bukkit.inventory.ItemFlag
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.meta.ArmorMeta
import org.bukkit.inventory.meta.trim.ArmorTrim
import org.bukkit.inventory.meta.trim.TrimMaterial
import org.bukkit.inventory.meta.trim.TrimPattern
import org.bukkit.persistence.PersistentDataType
import org.bukkit.plugin.java.JavaPlugin

class WardenArmor {
    //===== WARDEN HELMET =====
    fun createWardenHelm(plugin: JavaPlugin, helmet: ItemStack? = null) : ItemStack {
        val helm = helmet?.clone() ?: ItemStack(Material.DIAMOND_HELMET)

        val meta = helm.itemMeta as ArmorMeta
        val trim = ArmorTrim(TrimMaterial.NETHERITE, TrimPattern.SILENCE)
        meta.trim = trim

        meta.setDisplayName("${ChatColor.BLUE}ᴡᴀʀᴅᴇɴ ʜᴇʟᴍᴇᴛ")
        meta.lore = listOf("${ChatColor.GRAY}ʜᴇʟᴍᴇᴛ ᴄʀᴀꜰᴛᴇᴅ ꜰʀᴏᴍ ᴛʜᴇ ʀᴇᴍᴀɪɴꜱ ᴏꜰ ᴛʜᴇ ᴡᴀʀᴅᴇɴ")
        meta.addItemFlags(ItemFlag.HIDE_ARMOR_TRIM)

        val key = NamespacedKey(plugin, "warden_helm")
        meta.persistentDataContainer.set(key, PersistentDataType.STRING, "warden_helm")

        helm.itemMeta = meta
        return helm
}
    //===== WARDEN CHESTPLATE =====
    fun createWardenChestplate(plugin: JavaPlugin, chestplate: ItemStack? = null) : ItemStack {
        val chest = chestplate?.clone() ?: ItemStack(Material.DIAMOND_CHESTPLATE)

        val meta = chest.itemMeta as ArmorMeta
        val trim = ArmorTrim(TrimMaterial.NETHERITE, TrimPattern.SILENCE)
        meta.trim = trim

        meta.setDisplayName("${ChatColor.BLUE}ᴡᴀʀᴅᴇɴ ᴄʜᴇꜱᴛᴘʟᴀᴛᴇ")
        meta.lore = listOf("${ChatColor.GRAY}ᴄʜᴇꜱᴛᴘʟᴀᴛᴇ ᴄʀᴀꜰᴛᴇᴅ ꜰʀᴏᴍ ᴛʜᴇ ʀᴇᴍᴀɪɴꜱ ᴏꜰ ᴛʜᴇ ᴡᴀʀᴅᴇɴ")
        meta.addItemFlags(ItemFlag.HIDE_ARMOR_TRIM)

        val key = NamespacedKey(plugin, "warden_chestplate")
        meta.persistentDataContainer.set(key, PersistentDataType.STRING, "warden_chestplate")

        chest.itemMeta = meta
        return chest
    }
    //===== WARDEN LEGGINGS =====
    fun createWardenLeggings(plugin: JavaPlugin, leggings: ItemStack? = null) : ItemStack {
        val legs = leggings?.clone() ?: ItemStack(Material.DIAMOND_LEGGINGS)

        val meta = legs.itemMeta as ArmorMeta
        val trim = ArmorTrim(TrimMaterial.NETHERITE, TrimPattern.SILENCE)
        meta.trim = trim

        meta.setDisplayName("${ChatColor.BLUE}ᴡᴀʀᴅᴇɴ ʟᴇɢɢɪɴɢꜱ")
        meta.lore = listOf("${ChatColor.GRAY}ʟᴇɢɢɪɴɢꜱ ᴄʀᴀꜰᴛᴇᴅ ꜰʀᴏᴍ ᴛʜᴇ ʀᴇᴍᴀɪɴꜱ ᴏꜰ ᴛʜᴇ ᴡᴀʀᴅᴇɴ")
        meta.addItemFlags(ItemFlag.HIDE_ARMOR_TRIM)

        val key = NamespacedKey(plugin, "warden_leggings")
        meta.persistentDataContainer.set(key, PersistentDataType.STRING, "warden_leggings")

        legs.itemMeta = meta
        return legs
    }
    //===== WARDEN BOOTS =====
    fun createWardenBoots(plugin: JavaPlugin, bootss: ItemStack? = null) : ItemStack {
        val boots = bootss?.clone() ?: ItemStack(Material.DIAMOND_BOOTS)

        val meta = boots.itemMeta as ArmorMeta
        val trim = ArmorTrim(TrimMaterial.NETHERITE, TrimPattern.SILENCE)
        meta.trim = trim

        meta.setDisplayName("${ChatColor.BLUE}ᴡᴀʀᴅᴇɴ ʙᴏᴏᴛꜱ")
        meta.lore = listOf("${ChatColor.GRAY}ʙᴏᴏᴛꜱ ᴄʀᴀꜰᴛᴇᴅ ꜰʀᴏᴍ ᴛʜᴇ ʀᴇᴍᴀɪɴꜱ ᴏꜰ ᴛʜᴇ ᴡᴀʀᴅᴇɴ")
        meta.addItemFlags(ItemFlag.HIDE_ARMOR_TRIM)

        val key = NamespacedKey(plugin, "warden_boots")
        meta.persistentDataContainer.set(key, PersistentDataType.STRING, "warden_boots")

        boots.itemMeta = meta
        return boots
    }
}