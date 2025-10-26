package org.cyril.phonkplugin.commands;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.cyril.phonkplugin.Phonkplugin;

public class PhonkCommand implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {
        if(strings.length != 2) {
            commandSender.sendMessage("Incorrect command usage");
            return false;
        }
        if(!strings[0].equals("percentage")) {
            commandSender.sendMessage("Incorrect command usage");
            return false;
        }
        int percentage;
        try {
            percentage = Integer.parseInt(strings[1]);
        } catch (NumberFormatException exception) {
            commandSender.sendMessage("Incorrect command usage");
            return false;
        }
        if(percentage < 0 || percentage > 100) {
            commandSender.sendMessage("Incorrect command usage");
            return false;
        }
        double triggerChance = ((double) percentage) / 100;
        Phonkplugin.getMainInstance().getConfig().set("trigger-chance", triggerChance);
        Phonkplugin.getMainInstance().saveConfig();
        Bukkit.broadcastMessage("The trigger rate has been set to " + percentage + "%");
        return true;
    }
}
