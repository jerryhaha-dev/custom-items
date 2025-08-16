package me.jerry.customItems.icefangsaber
import org.bukkit.ChatColor
import org.bukkit.Material
import org.bukkit.NamespacedKey
import org.bukkit.inventory.ItemStack
import org.bukkit.persistence.PersistentDataType
import org.bukkit.plugin.java.JavaPlugin

class IcefangSaber {
    fun createIceFang(plugin: JavaPlugin) : ItemStack {
        val saber = ItemStack(Material.DIAMOND_SWORD)
        val meta = saber.itemMeta ?: return saber

        meta.setDisplayName("${ChatColor.DARK_BLUE}ICEFANG ${ChatColor.WHITE}SABER")
        meta.lore = listOf(
            "${ChatColor.GRAY}ꜰᴏʀɢᴇᴅ ɪɴ ᴀ ᴇɴᴅʟᴇꜱꜱ ᴡɪɴᴛᴇʀ, ᴀ ʙʟᴀᴅᴇ ᴛʜᴀᴛ ᴛᴜʀɴꜱ ʟɪꜰᴇ ᴛᴏ ɪᴄᴇ."
            ,""
            ,"${ChatColor.DARK_BLUE}ᴘᴀꜱꜱɪᴠᴇ: ${ChatColor.WHITE}ꜰʀᴏꜱᴛʙɪᴛᴇ"
            ,"${ChatColor.GRAY}ᴏɴ ʜɪᴛ 10% ᴄʜᴀɴᴄᴇ ᴛᴏ ꜰʀᴇᴇᴢᴇ ᴠɪᴄᴛɪᴍ ꜰᴏʀ 3 ꜱᴇᴄᴏɴᴅꜱ"
            ,""
            ,"${ChatColor.DARK_BLUE}ᴀʙɪʟɪᴛʏ: ${ChatColor.WHITE}ɢʟᴀᴄɪᴇʀ"
            ,"${ChatColor.GRAY}ꜰɪʀᴇꜱ ᴀ ꜱʟᴏᴡ-ᴍᴏᴠɪɴɢ ɪᴄᴇ ꜱʜᴀʀᴅ ᴘʀᴏᴊᴇᴄᴛɪʟᴇ (ʀɪɢʜᴛ ᴄʟɪᴄᴋ, 30 ꜱᴇᴄ ᴄᴏᴏʟᴅᴏᴡɴ)"
            ,"${ChatColor.GRAY} • ᴀᴘᴘʟɪᴇꜱ ꜱʟᴏᴡɴᴇꜱꜱ ɪɪɪ ꜰᴏʀ 4 ꜱᴇᴄᴏɴᴅꜱ."
            ,"${ChatColor.GRAY} • ᴅᴇᴀʟꜱ 2 ʜᴇᴀʀᴛꜱ ᴏꜰ ᴅᴀᴍᴀɢᴇ (ɪɢɴᴏʀᴇꜱ ᴀʀᴍᴏʀ)."
        )
        val key = NamespacedKey(plugin, "icefang_saber")
        meta.persistentDataContainer.set(key, PersistentDataType.STRING, "icefang_saber")

        saber.itemMeta = meta
        return saber

    }
}