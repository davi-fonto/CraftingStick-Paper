package com.ms.plugins;

import org.bukkit.NamespacedKey;
import org.bukkit.Server;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.event.Listener;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.entity.Player;

public class App extends JavaPlugin implements Listener {
    @Override
    public void onEnable() {
        Server server = getServer();
        server.getPluginManager().registerEvents(this, this);

        // Create crafting stick item
        ItemStack craftingStick = new ItemStack(Material.STICK);
        ItemMeta meta = craftingStick.getItemMeta();
        if (meta != null) {
            meta.setItemName("crafting_stick");
            meta.setDisplayName("§6Crafting stick");
            craftingStick.setItemMeta(meta);
        }

        // Add recipe for crafting stick
        server.addRecipe(new ShapedRecipe(new NamespacedKey(this, "crafting_stick"), craftingStick)
                .shape("  C", " S ").setIngredient('C', Material.CRAFTING_TABLE).setIngredient('S', Material.STICK));
    }

    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        ItemStack item = player.getInventory().getItemInMainHand();
        if (item != null && item.hasItemMeta() && item.getItemMeta().getItemName() != null) {
            if ("crafting_stick".equals(item.getItemMeta().getItemName())) {
                player.openWorkbench(null, true);
            }
        }
    }
}