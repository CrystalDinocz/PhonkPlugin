package org.cyril.phonkplugin;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.*;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.player.*;

import java.util.ArrayList;
import java.util.List;

public class Listener implements org.bukkit.event.Listener {
    private List<Material> getUsableMaterials() {
        List<Material> materialList = new ArrayList<>();
        materialList.add(Material.ENDER_EYE);
        materialList.add(Material.ENDER_PEARL);
        materialList.add(Material.SNOWBALL);
        materialList.add(Material.EGG);
        materialList.add(Material.WATER_BUCKET);
        materialList.add(Material.FIREWORK_ROCKET);
        materialList.add(Material.WIND_CHARGE);
        materialList.add(Material.END_CRYSTAL);
        materialList.add(Material.MAP);
        materialList.add(Material.GOAT_HORN);
        materialList.add(Material.BONE_MEAL);
        return materialList;
    }
    @EventHandler
    public void onPlayerMove(PlayerMoveEvent event) {
        if(PlayPhonk.strBoolMap.get("inEdit")) {
            event.setCancelled(true);
        }
    }
    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        if(PlayPhonk.strBoolMap.get("inEdit")) {
            event.setCancelled(true);
            return;
        }
        PlayPhonk.playPhonk();
    }
    @EventHandler
    public void onBlockPlace(BlockPlaceEvent event) {
        if(PlayPhonk.strBoolMap.get("inEdit")) {
            event.setCancelled(true);
            return;
        }
        PlayPhonk.playPhonk();
    }
    @EventHandler
    public void onItemPickup(EntityPickupItemEvent event) {
        if(PlayPhonk.strBoolMap.get("inEdit")) {
            event.setCancelled(true);
            return;
        }
        if(!(event.getEntity() instanceof Player player)) {
            return;
        }
        PlayPhonk.playPhonk();
    }
    @EventHandler
    public void onEntityDamage(EntityDamageByEntityEvent event) {
        if(PlayPhonk.strBoolMap.get("inEdit")) {
            event.setCancelled(true);
            return;
        }
        if(!(event.getDamager() instanceof Player player)) {
            return;
        }
        PlayPhonk.playPhonk();
    }
    @EventHandler
    public void onAdvancement(PlayerAdvancementDoneEvent event) {
        if(!event.getAdvancement().getDisplay().shouldAnnounceChat()) {
            return;
        }
        PlayPhonk.playPhonk();
    }
    @EventHandler
    public void onInventoryClose(InventoryCloseEvent event) {
        PlayPhonk.playPhonk();
    }
    @EventHandler
    public void onItemDrop(PlayerDropItemEvent event) {
        if(PlayPhonk.strBoolMap.get("inEdit")) {
            event.setCancelled(true);
            return;
        }
        PlayPhonk.playPhonk();
    }
    @EventHandler
    public void onHotbarSwitch(PlayerItemHeldEvent event) {
        if(PlayPhonk.strBoolMap.get("inEdit")) {
            event.setCancelled(true);
            return;
        }
        PlayPhonk.playPhonk();
    }
    @EventHandler
    public void onOffhandSwitch(PlayerSwapHandItemsEvent event) {
        if(PlayPhonk.strBoolMap.get("inEdit")) {
            event.setCancelled(true);
            return;
        }
        PlayPhonk.playPhonk();
    }
    @EventHandler
    public void onItemConsume(PlayerItemConsumeEvent event) {
        if(PlayPhonk.strBoolMap.get("inEdit")) {
            event.setCancelled(true);
            return;
        }
        PlayPhonk.playPhonk();
    }
    @EventHandler
    public void onItemBreak(PlayerItemBreakEvent event) {
        PlayPhonk.playPhonk();
    }
    @EventHandler
    public void onItemUse(PlayerInteractEvent event) {
        if(PlayPhonk.strBoolMap.get("inEdit")) {
            event.setCancelled(true);
            return;
        }
        if(!(event.getAction().equals(Action.RIGHT_CLICK_AIR) || event.getAction().equals(Action.RIGHT_CLICK_BLOCK))) {
            return;
        }
        if(!event.hasItem()) {
            return;
        }
        if(event.isBlockInHand()) {
            return;
        }
        if(!getUsableMaterials().contains(event.getMaterial())) {
            return;
        }
        if(event.getMaterial().equals(Material.BONE_MEAL) && event.getAction().equals(Action.RIGHT_CLICK_AIR)) {
            return;
        }
        try {
            if (event.getClickedBlock().getBlockData().getMaterial().isInteractable()) {
                return;
            }
        } catch (NullPointerException ignore) {
        }
        try {
            if(event.getPlayer().getCooldown(event.getItem()) != 0) {
                return;
            }
        } catch (NullPointerException ignore) {
        }
        PlayPhonk.playPhonk();
    }
    @EventHandler
    public void onBowShoot(EntityShootBowEvent event) {
        if(PlayPhonk.strBoolMap.get("inEdit")) {
            event.setCancelled(true);
            return;
        }
        if(!(event.getEntity() instanceof  Player player)) {
            return;
        }
        PlayPhonk.playPhonk();
    }
    @EventHandler
    public void onFish(PlayerFishEvent event) {
        if(PlayPhonk.strBoolMap.get("inEdit")) {
            event.setCancelled(true);
            return;
        }
        PlayPhonk.playPhonk();
    }
    @EventHandler
    public void onBedEnter(PlayerBedEnterEvent event) {
        if(PlayPhonk.strBoolMap.get("inEdit")) {
            event.setCancelled(true);
            return;
        }
        PlayPhonk.playPhonk();
    }
    @EventHandler
    public void onBedLeave(PlayerBedLeaveEvent event) {
        if(PlayPhonk.strBoolMap.get("inEdit")) {
            event.setCancelled(true);
            return;
        }
        PlayPhonk.playPhonk();
    }
    @EventHandler
    public void onShear(PlayerShearEntityEvent event) {
        if(PlayPhonk.strBoolMap.get("inEdit")) {
            event.setCancelled(true);
            return;
        }
        PlayPhonk.playPhonk();
    }
    @EventHandler
    public void onTeleport(PlayerTeleportEvent event) {
        if(PlayPhonk.strBoolMap.get("inEdit")) {
            event.setCancelled(true);
            return;
        }
        PlayPhonk.playPhonk();
    }
    @EventHandler
    public void onLeash(PlayerLeashEntityEvent event) {
        if(PlayPhonk.strBoolMap.get("inEdit")) {
            event.setCancelled(true);
            return;
        }
        PlayPhonk.playPhonk();
    }
    @EventHandler
    public void onUnleash(PlayerUnleashEntityEvent event) {
        if(PlayPhonk.strBoolMap.get("inEdit")) {
            event.setCancelled(true);
            return;
        }
        PlayPhonk.playPhonk();
    }
    @EventHandler
    public void onTakeLecternBook(PlayerTakeLecternBookEvent event) {
        if(PlayPhonk.strBoolMap.get("inEdit")) {
            event.setCancelled(true);
            return;
        }
        PlayPhonk.playPhonk();
    }
}
