package org.cyril.phonkplugin.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

import java.util.ArrayList;
import java.util.List;

public class TabCompletion implements TabCompleter {
    @Override
    public List<String> onTabComplete(CommandSender commandSender, Command command, String s, String[] strings) {
        int index = strings.length;
        if(index == 1) {
            return List.of("percentage");
        } else if(index == 2) {
            List<String> percentages = new ArrayList<>();
            for(int i = 0; i <= 100; i++) {
                percentages.add(String.valueOf(i));
            }
            return percentages;
        } else {
            return new ArrayList<>();
        }
    }
}
