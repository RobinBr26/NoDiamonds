package de.robinbr26.nodiamonds;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.PrepareItemCraftEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.Recipe;
import org.bukkit.plugin.java.JavaPlugin;

public class NoDiamonds extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);
        getLogger().info("NoDiamonds enabled - all diamond recipes blocked.");
    }

    @Override
    public void onDisable() {
        getLogger().info("NoDiamonds disabled - diamond recipes restored.");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (command.getName().equalsIgnoreCase("nodiamonds")) {
            sender.sendMessage("NoDiamonds by RobinBr26, Licensed under MIT.");
            return true;
        }
        return false;
    }

    @EventHandler
    public void onPrepareCraft(PrepareItemCraftEvent event) {
        ItemStack[] matrix = event.getInventory().getMatrix();
        for (ItemStack item : matrix) {
            if (item != null && item.getType() == Material.DIAMOND) {
                event.getInventory().setResult(null);
                return;
            }
        }

        Recipe recipe = event.getRecipe();
        if (recipe != null && recipe.getResult().getType() == Material.DIAMOND) {
            event.getInventory().setResult(null);
        }
    }
}
