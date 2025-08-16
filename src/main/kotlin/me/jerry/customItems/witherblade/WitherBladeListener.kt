package me.jerry.customItems.witherblade
import org.bukkit.Bukkit
import org.bukkit.ChatColor
import org.bukkit.NamespacedKey
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.entity.WitherSkull
import org.bukkit.event.EventHandler
import org.bukkit.event.player.PlayerInteractEvent
import org.bukkit.inventory.EquipmentSlot
import org.bukkit.persistence.PersistentDataType
import org.bukkit.plugin.java.JavaPlugin
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.ProjectileHitEvent
import org.bukkit.event.inventory.CraftItemEvent
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.UUID
import kotlin.random.Random

class WitherBladeListener(private val plugin: JavaPlugin) : Listener {
    private val key = NamespacedKey(plugin, "wither_blade")
    private val witherSkullCooldowns = mutableMapOf<UUID, Long>()
    private val witherCooldowns = mutableMapOf<UUID, Long>()
    private val witherCooldownTime = 30000L // milliseconds (30 seconds)

    @EventHandler
    fun skullShoot(e: PlayerInteractEvent) {

        val now = System.currentTimeMillis()
        val player = e.player
        val item = player.inventory.itemInMainHand
        val clicktype = e.action

        if (e.hand != EquipmentSlot.HAND) return // checking if its main hand not off hand

        if (!clicktype.isRightClick || !player.isSneaking) return // checking for right click

        if (!item.hasItemMeta()) return // making sure item isnt null
        val meta = item.itemMeta ?: return // getting meta of item
        val id = meta.persistentDataContainer.get(key, PersistentDataType.STRING) ?: return // getting meta key of item
        if (id != "wither_blade") return

        if (witherSkullCooldowns[player.uniqueId]?.let { now - it < witherCooldownTime } == true) {
            val timeLeft = (witherCooldownTime - (now - witherSkullCooldowns[player.uniqueId]!!)) / 1000.0
            player.sendMessage("§cYou must wait ${"%.1f".format(timeLeft)}s before using this again!")
            return
        }

            val spawnLoc = player.eyeLocation.add(player.location.direction.multiply(1))
            val skull = player.world.spawn(spawnLoc, WitherSkull::class.java)
            skull.velocity = player.location.direction.multiply(1.5)
            skull.isCharged = true
            skull.shooter = player

            witherSkullCooldowns[player.uniqueId] = now

    }

    @EventHandler
    fun onSkullHit(event: ProjectileHitEvent) {
        val e = event.entity
        if (e is WitherSkull && e.shooter is Player) {
            val target = event.hitEntity
            if (target is LivingEntity) {
                target.noDamageTicks = 0
                target.health = (target.health - 6.0).coerceAtLeast(0.0)
            }
        }
    }

    @EventHandler
    fun onWitherDamage(event: EntityDamageByEntityEvent) {
        val player = event.damager
        val victim = event.entity
        val now = System.currentTimeMillis()
        if (player is Player && victim is Player) {
            val item = player.inventory.itemInMainHand
            if (!item.hasItemMeta()) return
            val meta = item.itemMeta ?: return // getting meta of item
            val id = meta.persistentDataContainer.get(key, PersistentDataType.STRING) ?: return // getting meta key of item
            if (id != "wither_blade") return
            if (witherCooldowns[player.uniqueId]?.let { now - it < 10000L } == true) return
            val chance = 0.10
            if (Random.nextDouble() < chance) {
                victim.addPotionEffect(PotionEffect(PotionEffectType.WITHER, 100, 2))
                victim.sendMessage("${player.name} has given you wither")
                player.sendMessage("you have given wither to ${victim.name}")
                witherCooldowns[player.uniqueId] = now
            }
        }
    }
    @EventHandler
    fun onCraft(e: CraftItemEvent) {
        val player = e.whoClicked as? Player ?: return
        val result = e.recipe.result
        val key = NamespacedKey(plugin, "wither_blade")
        // Check if the result has your custom PersistentData key
        val meta = result.itemMeta ?: return
        val id = meta.persistentDataContainer.get(key, PersistentDataType.STRING) ?: return

        if (id == "wither_blade") {
            Bukkit.broadcastMessage("${ChatColor.GREEN}${player.displayName} crafted the ${ChatColor.GOLD}Wither Blade${ChatColor.GREEN}!")
        }
    }
}