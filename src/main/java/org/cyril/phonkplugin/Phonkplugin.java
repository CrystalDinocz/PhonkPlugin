package org.cyril.phonkplugin;

import org.bukkit.plugin.java.JavaPlugin;
import org.cyril.phonkplugin.commands.PhonkCommand;
import org.cyril.phonkplugin.commands.TabCompletion;

public final class Phonkplugin extends JavaPlugin {
    private static Phonkplugin phonkplugin;
    @Override
    public void onEnable() {
        phonkplugin = this;
        phonkplugin.saveDefaultConfig();
        if(!getConfig().isSet("trigger-chance")) {
            getConfig().set("trigger-chance", 0.33d);
        }
        getServer().getPluginCommand("phonk").setExecutor(new PhonkCommand());
        getServer().getPluginCommand("phonk").setTabCompleter(new TabCompletion());
        getServer().getPluginManager().registerEvents(new Listener(), this);
        PlayPhonk.strBoolMap.put("inEdit", false);
        System.out.println("Phonk plugin enabled");
    }
    public static Phonkplugin getMainInstance() {
        return phonkplugin;
    }
}
