package me.jerry.customItems.witherblade
import org.bukkit.ChatColor
import org.bukkit.Material
import org.bukkit.NamespacedKey
import org.bukkit.inventory.ItemStack
import org.bukkit.persistence.PersistentDataType
import org.bukkit.plugin.java.JavaPlugin

class WitherBlade {
    fun createwitherBlade(plugin: JavaPlugin): ItemStack {
        val sword = ItemStack(Material.DIAMOND_SWORD)
        val meta = sword.itemMeta ?: return sword


        meta.setDisplayName("${ChatColor.DARK_GRAY}WITHER BLADE")
        meta.lore = listOf(
            "${ChatColor.GRAY}ʙʟᴀᴅᴇ ꜰᴏʀɢᴇᴅ ꜰʀᴏᴍ ᴛʜᴇ ᴇꜱꜱᴇɴᴄᴇ ᴏꜰ ᴀ ᴡɪᴛʜᴇʀ",
            "",
            "${ChatColor.DARK_GRAY}ᴘᴀꜱꜱɪᴠᴇ: ${ChatColor.WHITE}ɴᴇᴄʀᴏᴛɪᴄ ᴛᴏᴜᴄʜ",
            "${ChatColor.GRAY}  • ᴏɴ ʜɪᴛ 10% ᴄʜᴀɴᴄᴇ ᴛᴏ ɢɪᴠᴇ ʏᴏᴜʀ ᴠɪᴄᴛɪᴍ ᴡɪᴛʜᴇʀ ᴇꜰꜰᴇᴄᴛ!",
            "",
            "${ChatColor.DARK_GRAY}ᴀʙɪʟɪᴛʏ: ${ChatColor.WHITE}ᴡɪᴛʜᴇʀ ʙʟᴀꜱᴛ",
            "${ChatColor.GRAY}  • ꜱʜᴏᴏᴛꜱ ᴡɪᴛʜᴇʀ ʜᴇᴀᴅ ${ChatColor.GRAY}(ʀɪɢʜᴛ ᴄʟɪᴄᴋ, 30 ꜱᴇᴄ ᴄᴏᴏʟᴅᴏᴡɴ)",

        )
        val key = NamespacedKey(plugin, "wither_blade")
        meta.persistentDataContainer.set(key, PersistentDataType.STRING, "wither_blade")

        sword.itemMeta = meta
        return sword
    }

}