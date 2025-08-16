package me.jerry.customItems.vampireblade
import org.bukkit.Bukkit
import org.bukkit.ChatColor
import org.bukkit.NamespacedKey
import org.bukkit.Sound
import org.bukkit.attribute.Attribute
import org.bukkit.attribute.AttributeModifier
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.inventory.CraftItemEvent
import org.bukkit.event.player.PlayerInteractEvent
import org.bukkit.inventory.EquipmentSlot
import org.bukkit.persistence.PersistentDataType
import org.bukkit.plugin.java.JavaPlugin
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.*

class VampireBladeListener(private val plugin: JavaPlugin) : Listener {
    private val key = NamespacedKey(plugin, "vampire_blade")
    private val vampireCooldowns = mutableMapOf<UUID, Long>()
    private val vampireAbilities = mutableMapOf<UUID, Boolean>()
    private val vampireCooldownTime = 45000L // milliseconds (45 seconds)

    @EventHandler
    fun onRightClick(event: PlayerInteractEvent) {
        val player = event.player // Player
        val item = player.inventory.itemInMainHand // Item in hand
        val now = System.currentTimeMillis() // what time it is now
        val clicktype = event.action // click type to see if its right click

        if (event.hand != EquipmentSlot.HAND) return // checking if its main hand not offhand
        if (!clicktype.isRightClick || !player.isSneaking) return // checking for right click

        val meta = item.itemMeta ?: return // getting meta of item
        val id = meta.persistentDataContainer.get(key, PersistentDataType.STRING) ?: return // getting meta key of item
        if (id != "vampire_blade") return

        if (vampireCooldowns[player.uniqueId]?.let { now - it < vampireCooldownTime } == true) {
            val timeLeft = (vampireCooldownTime - (now - vampireCooldowns[player.uniqueId]!!)) / 1000.0
            player.sendMessage("§cYou must wait ${"%.1f".format(timeLeft)}s before using this again!")
            return
        }

        vampireAbilities[player.uniqueId] = true // Ability Activating

        player.sendMessage("${ChatColor.GREEN}BLOOD SURGE ACTIVATED!")
        player.world.playSound(player.location, Sound.ENTITY_ENDER_DRAGON_SHOOT, 1f, 1f)
        vampireCooldowns[player.uniqueId] = now // Cooldown Activating
        addBoost(player)
        plugin.server.scheduler.runTaskLater(plugin, Runnable {
            removeBoost(player)
            vampireAbilities.remove(player.uniqueId)
            player.sendMessage("${ChatColor.RED}BLOOD SURGE DEACTIVATED")
            player.addPotionEffect(PotionEffect(PotionEffectType.WEAKNESS, 100, 1))
        }, 160L)
    }
    @EventHandler
    fun onDamage(event: EntityDamageByEntityEvent) {
        val player = event.damager
        val damage = event.damage
        if (player !is Player) return

        val item = player.inventory.itemInMainHand
        val meta = item.itemMeta ?: return // getting meta of item
        val id = meta.persistentDataContainer.get(key, PersistentDataType.STRING) ?: return // getting meta key of item
        if (id != "vampire_blade") return


        if (vampireAbilities[player.uniqueId] == true) {
            val percent = 0.20
            val healAmount = damage * percent
            player.health = (player.health + healAmount).coerceAtMost(player.maxHealth)
        } else {
            val percent = 0.10
            val healAmount = damage * percent
            player.health = (player.health + healAmount).coerceAtMost(player.maxHealth)
        }
    }
    private val attackKey = NamespacedKey(plugin, "attack_speed_boost")
    private val speedKey = NamespacedKey(plugin, "movement_speed_boost")
    private fun addBoost(player: Player) {
        val speedAttribute = player.getAttribute(Attribute.MOVEMENT_SPEED)
        val attackAttribute = player.getAttribute(Attribute.ATTACK_SPEED)
        val attackModifier = AttributeModifier(
            attackKey,
            0.03,
            AttributeModifier.Operation.ADD_NUMBER
        )
        attackAttribute?.addModifier(attackModifier)
        val speedModifier = AttributeModifier(
            speedKey,
            0.03,
            AttributeModifier.Operation.ADD_NUMBER
        )
        speedAttribute?.addModifier(speedModifier)
    }
    private fun removeBoost(player: Player) {
        val speedAttribute = player.getAttribute(Attribute.MOVEMENT_SPEED)
        val attackAttribute = player.getAttribute(Attribute.ATTACK_SPEED)
        attackAttribute?.removeModifier(attackKey)
        speedAttribute?.removeModifier(speedKey)
    }
    @EventHandler
    fun onCraft(e: CraftItemEvent) {
        val player = e.whoClicked as? Player ?: return
        val result = e.recipe.result
        val key = NamespacedKey(plugin, "vampire_blade")
        // Check if the result has your custom PersistentData key
        val meta = result.itemMeta ?: return
        val id = meta.persistentDataContainer.get(key, PersistentDataType.STRING) ?: return

        if (id == "vampire_blade") {
            Bukkit.broadcastMessage("${ChatColor.GREEN}${player.displayName} crafted the ${ChatColor.GOLD}Vampire Blade${ChatColor.GREEN}!")
        }
    }
}