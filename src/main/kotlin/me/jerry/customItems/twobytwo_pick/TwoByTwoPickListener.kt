package me.jerry.customItems.twobytwo_pick

import org.bukkit.Bukkit
import org.bukkit.ChatColor
import org.bukkit.Material
import org.bukkit.NamespacedKey
import org.bukkit.block.Block
import org.bukkit.block.BlockFace
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.block.BlockBreakEvent
import org.bukkit.event.inventory.CraftItemEvent
import org.bukkit.event.player.PlayerInteractEvent
import org.bukkit.inventory.EquipmentSlot
import org.bukkit.persistence.PersistentDataType
import org.bukkit.plugin.java.JavaPlugin
import java.util.*

class TwoByTwoPickListener(private val plugin: JavaPlugin) : Listener {
    private val key = NamespacedKey(plugin, "2x2_pickaxe")
    private val twoByTwoAbilities = mutableMapOf<UUID, Boolean>()
    private val twoByTwoCooldowns = mutableMapOf<UUID, Long>()
    @EventHandler
    fun onRightClick(e: PlayerInteractEvent) {
        val player = e.player // Player
        val item = player.inventory.itemInMainHand // Item in hand
        val now = System.currentTimeMillis() // what time it is now
        val clicktype = e.action // click type to see if its right click
        if (!clicktype.isRightClick) return
        if (e.hand != EquipmentSlot.HAND) return
        val meta = item.itemMeta ?: return // getting meta of item
        val id = meta.persistentDataContainer.get(key, PersistentDataType.STRING) ?: return // getting meta key of item
        if (id != "2x2_pickaxe") return

        if (twoByTwoCooldowns[player.uniqueId]?.let { now - it < 15000 } == true) {
            val timeLeft = (15000 - (now - twoByTwoCooldowns[player.uniqueId]!!)) / 1000.0
            player.sendMessage("§cYou must wait ${"%.1f".format(timeLeft)}s before using this again!")
            return
        }
        twoByTwoCooldowns[player.uniqueId] = now
        twoByTwoAbilities[player.uniqueId] = true
        player.sendMessage("${ChatColor.GREEN}SURGE ACTIVATED!")

        plugin.server.scheduler.runTaskLater(plugin, Runnable {
            twoByTwoAbilities.remove(player.uniqueId)
            player.sendMessage("${ChatColor.RED}SURGE DEACTIVATED")
        }, 160L)
    }
    @EventHandler
    fun onBreak(e: BlockBreakEvent) {
        val player = e.player
        val block = e.block
        val item = player.inventory.itemInMainHand

        val meta = item.itemMeta ?: return
        val id = meta.persistentDataContainer.get(key, PersistentDataType.STRING) ?: return
        if (id != "2x2_pickaxe") return

        val world = block.world
        val direction = player.getTargetBlockFace(10)?.oppositeFace ?: return
        val extra = if (twoByTwoAbilities[player.uniqueId] == true) 1 else 0 // surge makes radius bigger if you want

        val blocksToBreak = mutableListOf<Block>()

        when (direction) {
            BlockFace.NORTH, BlockFace.SOUTH -> {
                // Face towards +/- Z axis → vary X and Y
                for (dx in -1-extra..1+extra) {
                    for (dy in -1-extra..1+extra) {
                        blocksToBreak.add(world.getBlockAt(block.x + dx, block.y + dy, block.z))
                    }
                }
            }
            BlockFace.EAST, BlockFace.WEST -> {
                // Face towards +/- X axis → vary Z and Y
                for (dz in -1-extra..1+extra) {
                    for (dy in -1-extra..1+extra) {
                        blocksToBreak.add(world.getBlockAt(block.x, block.y + dy, block.z + dz))
                    }
                }
            }
            BlockFace.UP, BlockFace.DOWN -> {
                // Face vertically → vary X and Z
                for (dx in -1-extra..1+extra) {
                    for (dz in -1-extra..1+extra) {
                        blocksToBreak.add(world.getBlockAt(block.x + dx, block.y, block.z + dz))
                    }
                }
            }
            else -> return
        }

        // Break all blocks
        for (b in blocksToBreak) {
            if (b.type.isAir || b.type == Material.BEDROCK) continue
            b.breakNaturally(item)
        }
    }
    @EventHandler
    fun onCraft(e: CraftItemEvent) {
        val player = e.whoClicked as? Player ?: return
        val result = e.recipe.result
        val key = NamespacedKey(plugin, "2x2_pickaxe")
        // Check if the result has your custom PersistentData key
        val meta = result.itemMeta ?: return
        val id = meta.persistentDataContainer.get(key, PersistentDataType.STRING) ?: return

        if (id == "2x2_pickaxe") {
            Bukkit.broadcastMessage("${ChatColor.GREEN}${player.displayName} crafted the ${ChatColor.GOLD}3x3 Pickaxe${ChatColor.GREEN}!")
        }
    }
}
