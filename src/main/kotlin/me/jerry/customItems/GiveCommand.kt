package me.jerry.customItems

import me.jerry.customItems.icefangsaber.IcefangSaber
import me.jerry.customItems.twobytwo_pick.TwoByTwoPick
import me.jerry.customItems.vampireblade.VampireBlade
import me.jerry.customItems.witherblade.WitherBlade
import me.jerry.customItems.wardenarmor.WardenArmor
import org.bukkit.command.Command
import org.bukkit.command.CommandExecutor
import org.bukkit.command.CommandSender
import org.bukkit.entity.Player
import org.bukkit.plugin.java.JavaPlugin

class GiveCommand(private val plugin: JavaPlugin) : CommandExecutor{
    override fun onCommand(
        sender: CommandSender,
        command: Command,
        label: String,
        args: Array<out String>
    ): Boolean {
        if (sender !is Player) {
            sender.sendMessage("only players can send this message!")
            return true
        }

        sender.give(
            IcefangSaber().createIceFang(plugin),
            TwoByTwoPick().createPickaxe(plugin),
            VampireBlade().createVampireBlade(plugin),
            WitherBlade().createwitherBlade(plugin),
            WardenArmor().createWardenHelm(plugin),
            WardenArmor().createWardenChestplate(plugin),
            WardenArmor().createWardenLeggings(plugin),
            WardenArmor().createWardenBoots(plugin)
        )
        return true
    }
}