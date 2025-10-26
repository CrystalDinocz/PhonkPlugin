package org.cyril.phonkplugin;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.components.EquippableComponent;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;

import java.util.HashMap;
import java.util.Random;

public class PlayPhonk {
    public static HashMap<String, Boolean> strBoolMap = new HashMap<>();
    private static int getTime(int sound) {
        return switch (sound) {
            case 1 -> 62;
            case 2, 3, 12 -> 61;
            case 4 -> 64;
            case 5 -> 60;
            case 6, 11 -> 65;
            case 7 -> 66;
            case 8, 9 -> 68;
            case 10 -> 63;
            default -> 0;
        };
    }
    public static void playPhonk() {
        if(strBoolMap.get("inEdit")) {
            return;
        }
        Random random = new Random();
        double triggerChance = Phonkplugin.getMainInstance().getConfig().getDouble("trigger-chance");
        double phonkRoll = random.nextDouble();
        if(phonkRoll > triggerChance) {
            return;
        }
        strBoolMap.put("inEdit", true);
        Bukkit.getServer().getServerTickManager().setFrozen(true);
        int randomInt = random.nextInt(12) + 1;
        int randomInt2 = random.nextInt(11) + 1;
        int playTime = getTime(randomInt);
        for(Player player : Bukkit.getOnlinePlayers()) {
            String key = "custom/emoji" + randomInt2;
            String soundName = "minecraft:custom.phonk" + randomInt;
            player.playSound(player, soundName, 1, 1);
            player.setGravity(false);
            //
            ItemStack helmet = player.getInventory().getHelmet();
            ItemStack headPiece = new ItemStack(Material.BONE);
            ItemMeta itemMeta = headPiece.getItemMeta();
            EquippableComponent equippableComponent = itemMeta.getEquippable();
            equippableComponent.setCameraOverlay(new NamespacedKey("minecraft", key));
            itemMeta.setEquippable(equippableComponent);
            headPiece.setItemMeta(itemMeta);
            player.getInventory().setHelmet(headPiece);
            //
            BukkitTask delay = new BukkitRunnable() {
                @Override
                public void run() {
                    player.setGravity(true);
                    if(helmet == null) {
                        player.getInventory().setHelmet(null);
                    } else {
                        ItemStack finalHelmet = new ItemStack(helmet.getType());
                        finalHelmet.addEnchantments(helmet.getEnchantments());
                        player.getInventory().setHelmet(finalHelmet);
                    }
                }
            }.runTaskLater(Phonkplugin.getMainInstance(), playTime);
        }
        BukkitTask delay = new BukkitRunnable() {
            @Override
            public void run() {
                strBoolMap.put("inEdit", false);
                Bukkit.getServer().getServerTickManager().setFrozen(false);
            }
        }.runTaskLater(Phonkplugin.getMainInstance(), playTime);
    }
}
