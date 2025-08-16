package me.jerry.customItems.allinone

import org.bukkit.ChatColor
import org.bukkit.Color
import org.bukkit.Material
import org.bukkit.NamespacedKey
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.meta.PotionMeta
import org.bukkit.persistence.PersistentDataType
import org.bukkit.plugin.java.JavaPlugin
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import org.bukkit.potion.PotionType

class ThreeInOne {
    fun createThreeInOne(plugin: JavaPlugin) : ItemStack{
        val potion = ItemStack(Material.SPLASH_POTION)
        val meta = potion.itemMeta as PotionMeta
        meta.basePotionType = PotionType.WATER

        meta.setDisplayName("${ChatColor.BOLD}${ChatColor.GOLD}ᴛʜʀᴇᴇ ɪɴ ᴏɴᴇ")
        meta.color = Color.fromRGB(255, 192, 203)

        meta.addCustomEffect(PotionEffect(PotionEffectType.STRENGTH, 3600, 1), true)
        meta.addCustomEffect(PotionEffect(PotionEffectType.SPEED, 3600, 1), true)
        meta.addCustomEffect(PotionEffect(PotionEffectType.FIRE_RESISTANCE, 9600, 0), true)

        val key = NamespacedKey(plugin, "three_in_one")
        meta.persistentDataContainer.set(key, PersistentDataType.STRING, "three_in_one")

        potion.itemMeta = meta
        return potion
    }
    fun speed(plugin: JavaPlugin) : ItemStack{
        val potion = ItemStack(Material.SPLASH_POTION)
        val meta = potion.itemMeta as PotionMeta
        meta.basePotionType = PotionType.STRONG_SWIFTNESS

        potion.itemMeta = meta
        return potion
    }
    fun strength(plugin: JavaPlugin) : ItemStack{
        val potion = ItemStack(Material.SPLASH_POTION)
        val meta = potion.itemMeta as PotionMeta
        meta.basePotionType = PotionType.STRONG_STRENGTH

        potion.itemMeta = meta
        return potion
    }
    fun fireRes(plugin: JavaPlugin) : ItemStack{
        val potion = ItemStack(Material.SPLASH_POTION)
        val meta = potion.itemMeta as PotionMeta
        meta.basePotionType = PotionType.LONG_FIRE_RESISTANCE

        potion.itemMeta = meta
        return potion
    }
}