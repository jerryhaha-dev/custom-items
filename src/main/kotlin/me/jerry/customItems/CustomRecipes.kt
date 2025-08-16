package me.jerry.customItems

import me.jerry.customItems.allinone.ThreeInOne
import me.jerry.customItems.icefangsaber.IcefangSaber
import me.jerry.customItems.twobytwo_pick.TwoByTwoPick
import me.jerry.customItems.vampireblade.VampireBlade
import me.jerry.customItems.wardenarmor.WardenCore
import me.jerry.customItems.witherblade.WitherBlade
import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.NamespacedKey
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.ShapedRecipe
import org.bukkit.inventory.ShapelessRecipe
import org.bukkit.inventory.meta.PotionMeta
import org.bukkit.plugin.java.JavaPlugin
import org.bukkit.potion.PotionType


class CustomRecipes {
    fun registerWitherBlade(plugin: JavaPlugin) { // ===== WITHER BLADE =====
        val sword = WitherBlade().createwitherBlade(plugin)
        val key = NamespacedKey(plugin, "wither_blade_recipe")

        val recipe = ShapedRecipe(key, sword)
        recipe.shape(
            " N ",
            " N ",
            " S "
        )

        recipe.setIngredient('N', Material.NETHER_STAR)
        recipe.setIngredient('S', Material.STICK)

        Bukkit.addRecipe(recipe)
    }

    fun registerBloodShard(plugin: JavaPlugin) { // ===== BLOOD SHARD =====
        val shard = VampireBlade().createbloodShard(plugin)
        val key = NamespacedKey(plugin, "blood_shard_recipe")

        val recipe = ShapedRecipe(key, shard)
        recipe.shape(
            " R ",
            "RER",
            " R "
        )
        recipe.setIngredient('R', Material.REDSTONE)
        recipe.setIngredient('E', Material.FERMENTED_SPIDER_EYE)

        Bukkit.addRecipe(recipe)
    }

    fun registerVampireBlade(plugin: JavaPlugin) { // ===== VAMPIRE BLADE =====
        val bloodshard = VampireBlade().createbloodShard(plugin)
        val sword = VampireBlade().createVampireBlade(plugin)
        val key = NamespacedKey(plugin, "vampire_blade_recipe")

        val recipe = ShapedRecipe(key, sword)
        recipe.shape(
            " B ",
            "TBG",
            " S "
        )
        recipe.setIngredient('B', bloodshard)
        recipe.setIngredient('T', Material.TOTEM_OF_UNDYING)
        recipe.setIngredient('G', Material.GHAST_TEAR)
        recipe.setIngredient('S', Material.DIAMOND_SWORD)

        Bukkit.addRecipe(recipe)
    }

    fun registerIceFangSaber(plugin: JavaPlugin) { // ===== ICEFANG SABER =====
        val sword = IcefangSaber().createIceFang(plugin)
        val key = NamespacedKey(plugin, "icefang_saber_recipe")

        val recipe = ShapedRecipe(key, sword)
        recipe.shape(
            " H ",
            "PBP",
            " S "
        )
        recipe.setIngredient('H', Material.HEART_OF_THE_SEA)
        recipe.setIngredient('P', Material.PACKED_ICE)
        recipe.setIngredient('B', Material.BLUE_ICE)
        recipe.setIngredient('S', Material.DIAMOND_SWORD)

        Bukkit.addRecipe(recipe)
    }

    fun registerTwoByTwo(plugin: JavaPlugin) { // ===== 2x2 Pickaxe =====
        val shard = TwoByTwoPick().createPickShard(plugin)
        val pick = TwoByTwoPick().createPickaxe(plugin)
        val key = NamespacedKey(plugin, "2x2_pickaxe_recipe")
        val potion = ItemStack(Material.POTION)
        val potmeta = potion.itemMeta as PotionMeta
        potmeta.basePotionType = PotionType.STRONG_STRENGTH
        potion.itemMeta = potmeta

        val recipe = ShapedRecipe(key, pick)
        recipe.shape(
            "SSS",
            "APA",
            " D "
        )
        recipe.setIngredient('S', shard)
        recipe.setIngredient('P', Material.DIAMOND_PICKAXE)
        recipe.setIngredient('D', Material.STICK)
        recipe.setIngredient('A', potion)

        Bukkit.addRecipe(recipe)
    }
    fun registerPickShard(plugin: JavaPlugin) {
        val shard = TwoByTwoPick().createPickShard(plugin)
        val key = NamespacedKey(plugin, "pick_shard_recipe")

        val recipe = ShapedRecipe(key,shard)
        recipe.shape(
            "DDD",
            "DED",
            "DDD"
        )
        recipe.setIngredient('D', Material.DIAMOND)
        recipe.setIngredient('E', Material.ECHO_SHARD)

        Bukkit.addRecipe(recipe)
    }
    fun registerThreeInOne(plugin: JavaPlugin) {
        val potion = ThreeInOne().createThreeInOne(plugin)
        val key = NamespacedKey(plugin, "three_in_one_recipe")
        val speed = ThreeInOne().speed(plugin)
        val strength = ThreeInOne().strength(plugin)
        val fireRes = ThreeInOne().fireRes(plugin)
        val recipe = ShapelessRecipe(key,potion)

        recipe.addIngredient(speed)
        recipe.addIngredient(strength)
        recipe.addIngredient(fireRes)

        Bukkit.addRecipe(recipe)
    }

    fun registerWardenCore(plugin: JavaPlugin) {
        val core = WardenCore().createWardenCore(plugin)
        val key = NamespacedKey(plugin, "warden_core_recipe")
        val recipe = ShapedRecipe(key, core)

        recipe.shape(
            "SSS",
            "SDS",
            "SSS"
        )

        recipe.setIngredient('S', Material.ECHO_SHARD)
        recipe.setIngredient('D', Material.REINFORCED_DEEPSLATE)

        Bukkit.addRecipe(recipe)
    }
}