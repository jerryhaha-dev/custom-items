package me.jerry.customItems.icefangsaber
import org.bukkit.*
import org.bukkit.entity.BlockDisplay
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.entity.Snowball
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.ProjectileHitEvent
import org.bukkit.event.inventory.CraftItemEvent
import org.bukkit.event.player.PlayerInteractEvent
import org.bukkit.event.player.PlayerMoveEvent
import org.bukkit.inventory.EquipmentSlot
import org.bukkit.inventory.ItemStack
import org.bukkit.persistence.PersistentDataType
import org.bukkit.plugin.java.JavaPlugin
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import org.bukkit.util.Transformation
import org.joml.AxisAngle4f
import org.joml.Vector3f
import java.util.*
import kotlin.random.Random

class IcefangSaberListener(private val plugin: JavaPlugin) : Listener {
    private val key = NamespacedKey(plugin, "icefang_saber")
    private val iceFangCooldowns = mutableMapOf<UUID, Long>()
    private val iceFangFrozen = mutableMapOf<UUID, Boolean>()
    private val iceFangDamageCooldowns = mutableMapOf<UUID, Long>()
    private val iceFangCooldownTime = 30000L // milliseconds (30 seconds)
    @EventHandler
    fun onRightClick(e : PlayerInteractEvent) {
        val now = System.currentTimeMillis()
        val player = e.player
        val item = player.inventory.itemInMainHand
        val clicktype = e.action

        if (e.hand != EquipmentSlot.HAND) return // checking if its main hand not offhand
        if (!clicktype.isRightClick || !player.isSneaking) return // checking for right click

        val meta = item.itemMeta ?: return // getting meta of item
        val id = meta.persistentDataContainer.get(key, PersistentDataType.STRING) ?: return // getting meta key of item
        if (id != "icefang_saber") return

        if (iceFangCooldowns[player.uniqueId]?.let { now - it < iceFangCooldownTime } == true) {
            val timeLeft = (iceFangCooldownTime - (now - iceFangCooldowns[player.uniqueId]!!)) / 1000.0
            player.sendMessage("§cYou must wait ${"%.1f".format(timeLeft)}s before using this again!")
            return
        }
        iceFangCooldowns[player.uniqueId] = now
        val spawnLoc = player.eyeLocation.add(player.location.direction.multiply(1))

        val snowball = player.world.spawn(spawnLoc, Snowball::class.java)
        snowball.item = ItemStack(Material.AIR)
        snowball.velocity = player.location.direction.multiply(0.8)
        val entitykey = NamespacedKey(plugin, "custom_entity")
        snowball.persistentDataContainer[entitykey, PersistentDataType.STRING] = "iceshard_entity"

        snowball.shooter = player
        snowball.setGravity(false)

        val loc = snowball.location.clone()

        val display = player.world.spawn(loc, BlockDisplay::class.java)
        display.block = Material.ICE.createBlockData()

        display.transformation = Transformation(
            Vector3f(-0.5f, -0.5f, -0.5f), // translation offset to center
            AxisAngle4f(0f, 0f, 0f, 1f),   // no rotation initially
            Vector3f(1f, 1f, 1f),          // scale
            AxisAngle4f(0f, 0f, 0f, 1f)
        )

        snowball.addPassenger(display)

        plugin.server.scheduler.runTaskLater(plugin, Runnable {
            snowball.remove()
            display.remove()
        }, 100L)
    }
    @EventHandler
    fun onProjectileHit(e: ProjectileHitEvent) {
        val entitykey = NamespacedKey(plugin, "custom_entity")
        val entity = e.entity
        if (entity !is Snowball) return
        val id = entity.persistentDataContainer.get(entitykey, PersistentDataType.STRING) ?: return
        if (id != "iceshard_entity") return
        val target = e.hitEntity
        if (target is LivingEntity) {
            target.damage(0.1)
            target.health = (target.health - 3.0).coerceAtLeast(0.0)
            target.addPotionEffect(PotionEffect(PotionEffectType.SLOWNESS, 80, 2))
        }
        val block = e.hitBlock
        val hitEntity = e.hitEntity
        block?.world?.playSound(block.location, Sound.BLOCK_GLASS_BREAK, 1f, 1f)
        hitEntity?.world?.playSound(hitEntity.location, Sound.BLOCK_GLASS_BREAK, 1f, 1f)
        val display = entity.passenger
        display?.remove()
    }
    @EventHandler
    fun onHit(e: EntityDamageByEntityEvent) {
        val player = e.damager
        val victim = e.entity
        val now = System.currentTimeMillis()
        if (player is Player && victim is Player) {
            val item = player.inventory.itemInMainHand
            if (!item.hasItemMeta()) return
            val meta = item.itemMeta ?: return // getting meta of item
            val id = meta.persistentDataContainer.get(key, PersistentDataType.STRING) ?: return // getting meta key of item
            if (id != "icefang_saber") return
            if (iceFangDamageCooldowns[player.uniqueId]?.let { now - it < iceFangCooldownTime } == true) return
            val chance = 0.10
            if (Random.nextDouble() < chance) {
                victim.sendMessage("${player.name} HAS FROZE YOU")
                player.sendMessage("YOU HAVE FROZE ${victim.name}")
                iceFangDamageCooldowns[player.uniqueId] = now
                iceFangFrozen[victim.uniqueId] = true
                plugin.server.scheduler.runTaskLater(plugin, Runnable {
                    iceFangFrozen.remove(victim.uniqueId)
                }, 60L)
            }
        }
    }
    @EventHandler
    fun onMove(e: PlayerMoveEvent) {
        val player = e.player
        if (iceFangFrozen[player.uniqueId] == true) {
            e.isCancelled = true
        }
    }
    @EventHandler
    fun onCraft(e: CraftItemEvent) {
        val player = e.whoClicked as? Player ?: return
        val result = e.recipe.result
        val key = NamespacedKey(plugin, "icefang_saber")
        // Check if the result has your custom PersistentData key
        val meta = result.itemMeta ?: return
        val id = meta.persistentDataContainer.get(key, PersistentDataType.STRING) ?: return

        if (id == "icefang_saber") {
            Bukkit.broadcastMessage("${ChatColor.GREEN}${player.displayName} crafted the ${ChatColor.GOLD}IceFang Saber${ChatColor.GREEN}!")
        }
    }
}