package me.jerry.customItems
import me.jerry.customItems.icefangsaber.IcefangSaberListener
import me.jerry.customItems.twobytwo_pick.TwoByTwoPickListener
import me.jerry.customItems.vampireblade.VampireBladeListener
import me.jerry.customItems.wardenarmor.WardenAnvil
import me.jerry.customItems.wardenarmor.WardenDrops
import me.jerry.customItems.witherblade.WitherBladeListener
import org.bukkit.plugin.java.JavaPlugin

class CustomItems : JavaPlugin() {

    override fun onEnable() {
        // MAKING THE RECIPE
        val recipes = CustomRecipes()
        recipes.registerWitherBlade(this)
        recipes.registerBloodShard(this)
        recipes.registerVampireBlade(this)
        recipes.registerIceFangSaber(this)
        recipes.registerTwoByTwo(this)
        recipes.registerPickShard(this)
        recipes.registerThreeInOne(this)
        recipes.registerWardenCore(this)

        // UNLOCKING ALL RECIPES
        server.pluginManager.registerEvents(UnlockRecipes(this), this)
        // CUSTOM ABILITIES
        server.pluginManager.registerEvents(WitherBladeListener(this), this)
        server.pluginManager.registerEvents(VampireBladeListener(this), this)
        server.pluginManager.registerEvents(IcefangSaberListener(this), this)
        server.pluginManager.registerEvents(TwoByTwoPickListener(this), this)
        server.pluginManager.registerEvents(WardenAnvil(this),this)
        server.pluginManager.registerEvents(WardenDrops(this), this)
        // GIVE COMMAND
        getCommand("givejerrysitems")?.setExecutor(GiveCommand(this))

    }

    override fun onDisable() {
    }
}
