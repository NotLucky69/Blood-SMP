package com.bloodsmp;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.*;

public class BloodTableManager implements Listener {

    private final BloodSMP plugin;

    public BloodTableManager(BloodSMP plugin) {
        this.plugin = plugin;
    }

    // Custom recipe (Nether Star + Obsidian + Enchant Table)
    public void registerRecipe() {
        ItemStack bloodTable = new ItemStack(Material.ENCHANTING_TABLE);
        ItemMeta meta = bloodTable.getItemMeta();
        meta.setDisplayName(ChatColor.DARK_RED + "Blood Table");
        bloodTable.setItemMeta(meta);

        ShapedRecipe recipe = new ShapedRecipe(Bukkit.getNamespacedKeyFromString("blood_table"), bloodTable);
        recipe.shape("ONO", "NEO", "ONO");
        recipe.setIngredient('O', Material.OBSIDIAN);
        recipe.setIngredient('N', Material.NETHER_STAR);
        recipe.setIngredient('E', Material.ENCHANTING_TABLE);

        Bukkit.addRecipe(recipe);
    }

    // Right click on Blood Table
    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        if (event.getClickedBlock() == null) return;
        if (event.getClickedBlock().getType() == Material.ENCHANTING_TABLE) {
            Player player = event.getPlayer();
            ItemStack inHand = new ItemStack(Material.ENCHANTING_TABLE);
            if (inHand.getItemMeta() != null && inHand.getItemMeta().hasDisplayName()
                    && ChatColor.stripColor(inHand.getItemMeta().getDisplayName()).equals("Blood Table")) {
                event.setCancelled(true);
                openBloodGUI(player);
            }
        }
    }

    private void openBloodGUI(Player player) {
        Inventory inv = Bukkit.createInventory(null, 9, ChatColor.DARK_RED + "Blood Enchantments");

        ItemStack tier1 = new ItemStack(Material.REDSTONE);
        ItemMeta m1 = tier1.getItemMeta();
        m1.setDisplayName(ChatColor.RED + "Tier 1 Enchant (Cost: 1 Blood)");
        tier1.setItemMeta(m1);

        ItemStack tier3 = new ItemStack(Material.BLAZE_POWDER);
        ItemMeta m3 = tier3.getItemMeta();
        m3.setDisplayName(ChatColor.GOLD + "Tier 3 Enchant (Cost: 3 Blood)");
        tier3.setItemMeta(m3);

        ItemStack tier5 = new ItemStack(Material.NETHER_STAR);
        ItemMeta m5 = tier5.getItemMeta();
        m5.setDisplayName(ChatColor.DARK_PURPLE + "Tier 5 Enchant (Cost: 5 Blood)");
        tier5.setItemMeta(m5);

        inv.setItem(2, tier1);
        inv.setItem(4, tier3);
        inv.setItem(6, tier5);

        player.openInventory(inv);
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player)) return;
        Player player = (Player) event.getWhoClicked();

        if (event.getView().getTitle().equals(ChatColor.DARK_RED + "Blood Enchantments")) {
            event.setCancelled(true);

            int slot = event.getRawSlot();
            int blood = plugin.getBlood(player);

            if (slot == 2 && blood >= 1) {
                plugin.addBlood(player, -1);
                player.getInventory().getItemInMainHand().addEnchantment(Enchantment.DAMAGE_ALL, 1);
                player.sendMessage(ChatColor.RED + "Your weapon has been infused with Blood Sharpness I!");
            } else if (slot == 4 && blood >= 3) {
                plugin.addBlood(player, -3);
                player.getInventory().getItemInMainHand().addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 2);
                player.sendMessage(ChatColor.GOLD + "You gained Vampiric Protection II!");
            } else if (slot == 6 && blood >= 5) {
                plugin.addBlood(player, -5);
                player.getInventory().getItemInMainHand().addEnchantment(Enchantment.DAMAGE_ALL, 5);
                player.sendMessage(ChatColor.DARK_PURPLE + "You received Hemorrhage V!");
            } else {
                player.sendMessage(ChatColor.RED + "Not enough blood!");
            }
        }
    }
}
