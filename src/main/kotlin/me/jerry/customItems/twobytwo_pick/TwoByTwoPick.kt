package me.jerry.customItems.twobytwo_pick

import org.bukkit.ChatColor
import org.bukkit.Material
import org.bukkit.NamespacedKey
import org.bukkit.inventory.ItemStack
import org.bukkit.persistence.PersistentDataType
import org.bukkit.plugin.java.JavaPlugin

class TwoByTwoPick {
    fun createPickaxe(plugin: JavaPlugin) : ItemStack{
        val pick = ItemStack(Material.DIAMOND_PICKAXE)
        val meta = pick.itemMeta ?: return pick

        meta.setDisplayName("${ChatColor.YELLOW}3x3 Pickaxe")
        meta.lore = listOf("${ChatColor.GRAY}ʀɪɢʜᴛ ᴄʟɪᴄᴋ ᴛᴏ ᴀᴄᴛɪᴠᴀᴛᴇ 5x5!")

        val key = NamespacedKey(plugin, "2x2_pickaxe")
        meta.persistentDataContainer.set(key, PersistentDataType.STRING, "2x2_pickaxe")

        pick.itemMeta = meta
        return pick
    }

    fun createPickShard(plugin: JavaPlugin) : ItemStack {
        val shard = ItemStack(Material.PRISMARINE_SHARD)
        val meta = shard.itemMeta

        meta.setDisplayName("${ChatColor.YELLOW}Pickaxe Shard")
        meta.lore = listOf(
            ""
            ,"${ChatColor.GRAY}ᴜꜱᴇᴅ ᴛᴏ ᴄʀᴀꜰᴛ 3x3 ᴘɪᴄᴋᴀxᴇ"
        )
        val key = NamespacedKey(plugin, "pick_shard")
        meta.persistentDataContainer.set(key, PersistentDataType.STRING, "pick_shard")

        shard.itemMeta = meta
        return shard
    }
}