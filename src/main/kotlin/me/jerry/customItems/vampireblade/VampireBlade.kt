package me.jerry.customItems.vampireblade

import org.bukkit.ChatColor
import org.bukkit.Material
import org.bukkit.NamespacedKey
import org.bukkit.inventory.ItemStack
import org.bukkit.persistence.PersistentDataType
import org.bukkit.plugin.java.JavaPlugin

class VampireBlade {
    fun createbloodShard(plugin: JavaPlugin): ItemStack {
        val shard = ItemStack(Material.REDSTONE)
        val meta = shard.itemMeta ?: return shard

        meta.setDisplayName("${ChatColor.DARK_RED}BLOOD ${ChatColor.WHITE}SHARD")
        meta.lore = listOf("${ChatColor.GRAY}ᴜꜱᴇᴅ ᴛᴏ ᴄʀᴀꜰᴛ ᴠᴀᴍᴘɪʀᴇ ʙʟᴀᴅᴇ")
        val key = NamespacedKey(plugin, "blood_shard")
        meta.persistentDataContainer.set(key, PersistentDataType.STRING, "blood_shard")

        shard.itemMeta = meta
        return shard
    }

    fun createVampireBlade(plugin: JavaPlugin) : ItemStack {
        val sword = ItemStack(Material.DIAMOND_SWORD)
        val meta = sword.itemMeta ?: return sword

        meta.setDisplayName("${ChatColor.DARK_RED}VAMPIRE ${ChatColor.WHITE}BLADE")
        meta.lore = listOf(
            "${ChatColor.GRAY}ꜰᴏʀɢᴇᴅ ɪɴ ꜱʜᴀᴅᴏᴡ, ᴡɪᴇʟᴅᴇᴅ ʙʏ ᴀɴᴄɪᴇɴᴛ ᴠᴀᴍᴘɪʀᴇꜱ ᴛᴏ ᴅʀᴀɪɴ ᴛʜᴇ ʟɪꜰᴇ ᴏꜰ ᴛʜᴇɪʀ ꜰᴏᴇꜱ"
            ,""
            ,"${ChatColor.RED}ᴘᴀꜱꜱɪᴠᴇ: ${ChatColor.WHITE}ʟɪꜰᴇꜱᴛᴇᴀʟ"
            ,"${ChatColor.GRAY} • ᴏɴ ʜɪᴛ ʏᴏᴜ ʜᴇᴀʟ ꜰᴏʀ 10% ᴏꜰ ᴅᴀᴍᴀɢᴇ ᴅᴇᴀʟᴛ"
            ,""
            ,"${ChatColor.RED}ᴀʙɪʟɪᴛʏ: ${ChatColor.WHITE}ʙʟᴏᴏᴅ ꜱᴜʀɢᴇ ${ChatColor.GRAY}(ʀɪɢʜᴛ ᴄʟɪᴄᴋ, 45 ꜱᴇᴄ ᴄᴏᴏʟᴅᴏᴡɴ)"
            ,"${ChatColor.GRAY} • ʏᴏᴜ ᴇɴᴛᴇʀ ᴀ ʙʟᴏᴏᴅ ꜰʀᴇɴᴢʏ ꜰᴏʀ 8 ꜱᴇᴄᴏɴᴅꜱ"
            ,"${ChatColor.GRAY} • ʟɪꜰᴇꜱᴛᴇᴀʟ ɪꜱ ᴅᴏᴜʙʟᴇᴅ (20% ᴏꜰ ᴅᴀᴍᴀɢᴇ ᴅᴇᴀʟᴛ)"
            ,"${ChatColor.GRAY} • ᴀᴛᴛᴀᴄᴋ ꜱᴘᴇᴇᴅ ɪꜱ ɪɴᴄʀᴇᴀꜱᴇᴅ ʙʏ 20%"
            ,"${ChatColor.GRAY} • ᴍᴏᴠᴇᴍᴇɴᴛ ꜱᴘᴇᴇᴅ ɪꜱ ɪɴᴄʀᴇᴀꜱᴇᴅ ʙʏ 10%"
        )
        val key = NamespacedKey(plugin, "vampire_blade")
        meta.persistentDataContainer.set(key, PersistentDataType.STRING, "vampire_blade")

        sword.itemMeta = meta
        return sword
    }
}
