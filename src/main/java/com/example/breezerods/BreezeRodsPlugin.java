package com.example.breezerods;

import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

public class BreezeRodsPlugin extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
    }

    @EventHandler
    public void onBreezeDeath(EntityDeathEvent event) {
        if (event.getEntityType() != EntityType.BREEZE) return;

        Player killer = event.getEntity().getKiller();
        if (killer == null) return; // only player kills get the custom drops

        ItemStack weapon = killer.getInventory().getItemInMainHand();
        int looting = weapon.getEnchantmentLevel(Enchantment.LOOTING);

        int amount;
        if (looting >= 3) {
            amount = 10;
        } else if (looting == 2) {
            amount = 8;
        } else if (looting == 1) {
            amount = 6;
        } else {
            amount = 4;
        }

        // Remove vanilla breeze rod drops, then add ours
        event.getDrops().removeIf(item -> item.getType() == Material.BREEZE_ROD);
        event.getDrops().add(new ItemStack(Material.BREEZE_ROD, amount));
    }
}
