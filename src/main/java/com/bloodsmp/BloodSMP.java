package com.bloodsmp;

import org.bukkit.plugin.java.JavaPlugin;

public class BloodSMP extends JavaPlugin {
    @Override
    public void onEnable() {
        getLogger().info("BloodSMP Enabled!");
        getServer().getPluginManager().registerEvents(new PlayerEvents(this), this);
        getCommand("blood").setExecutor(new BloodCommand(this));
    }

    @Override
    public void onDisable() {
        getLogger().info("BloodSMP Disabled!");
    }
}

// Server stop hone pe sab BossBar remove
        for (BossBar bar : bossBars.values()) {
            bar.removeAll();
        }
    }

    public int getBlood(Player player) {
        return bloodMap.getOrDefault(player.getUniqueId(), 0);
    }

    public void addBlood(Player player, int amount) {
        int current = getBlood(player);
        int newBlood = Math.max(0, Math.min(MAX_BLOOD, current + amount)); // 0–MAX_BLOOD ke beech rakhe
        bloodMap.put(player.getUniqueId(), newBlood);
        updateBossBar(player);
    }

    public void setBlood(Player player, int amount) {
        int newBlood = Math.max(0, Math.min(MAX_BLOOD, amount));
        bloodMap.put(player.getUniqueId(), newBlood);
        updateBossBar(player);
    }

    private void updateBossBar(Player player) {
        int blood = getBlood(player);
        BossBar bar = bossBars.get(player.getUniqueId());

        if (bar == null) {
            bar = Bukkit.createBossBar("§cBlood Meter", BarColor.RED, BarStyle.SOLID);
            bar.addPlayer(player);
            bossBars.put(player.getUniqueId(), bar);
        }

        double progress = (double) blood / MAX_BLOOD;
        bar.setProgress(progress);
        bar.setTitle("§cBlood: §4" + blood + " / " + MAX_BLOOD);
    }

    // /blood command
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Only players can use this command.");
            return true;
        }

        Player player = (Player) sender;

        if (command.getName().equalsIgnoreCase("blood")) {
            int blood = getBlood(player);
            player.sendMessage("§cYour current blood: §4" + blood + " ❤");
            updateBossBar(player); // ensure BossBar shows when player uses /blood
            return true;
        }

        return false;
    }
}
package com.bloodsmp;

import org.bukkit.Bukkit;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashMap;
import java.util.UUID;

public class BloodSMP extends JavaPlugin {

    private HashMap<UUID, Integer> bloodMap = new HashMap<>();
    private HashMap<UUID, BossBar> bossBars = new HashMap<>();

    private final int MAX_BLOOD = 5; // config se bhi ban sakta hai later

    @Override
    public void onEnable() {
        getLogger().info("BloodSMP Plugin Enabled!");
        getServer().getPluginManager().registerEvents(new PlayerEvents(this), this);
    }

    @Override
    public void onDisable() {
        getLogger().info("BloodSMP Plugin Disabled!");
        // Server stop hone pe sab BossBar remove
        for (BossBar bar : bossBars.values()) {
            bar.removeAll();
        }
    }

    public int getBlood(Player player) {
        return bloodMap.getOrDefault(player.getUniqueId(), 0);
    }

    public void addBlood(Player player, int amount) {
        int current = getBlood(player);
        int newBlood = Math.max(0, Math.min(MAX_BLOOD, current + amount)); // 0–MAX_BLOOD ke beech rakhe
        bloodMap.put(player.getUniqueId(), newBlood);
        updateBossBar(player);
    }

    public void setBlood(Player player, int amount) {
        int newBlood = Math.max(0, Math.min(MAX_BLOOD, amount));
        bloodMap.put(player.getUniqueId(), newBlood);
        updateBossBar(player);
    }

    private void updateBossBar(Player player) {
        int blood = getBlood(player);
        BossBar bar = bossBars.get(player.getUniqueId());

        if (bar == null) {
            bar = Bukkit.createBossBar("§cBlood Meter", BarColor.RED, BarStyle.SOLID);
            bar.addPlayer(player);
            bossBars.put(player.getUniqueId(), bar);
        }

        double progress = (double) blood / MAX_BLOOD;
        bar.setProgress(progress);
        bar.setTitle("§cBlood: §4" + blood + " / " + MAX_BLOOD);
    }

    // /blood command
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Only players can use this command.");
            return true;
        }

        Player player = (Player) sender;

        if (command.getName().equalsIgnoreCase("blood")) {
            int blood = getBlood(player);
            player.sendMessage("§cYour current blood: §4" + blood + " ❤");
            updateBossBar(player); // ensure BossBar shows when player uses /blood
            return true;
        }

        return false;
    }
}
@Override
public void onEnable() {
    getLogger().info("BloodSMP Plugin Enabled!");

    // Events
    getServer().getPluginManager().registerEvents(new PlayerEvents(this), this);

    // Blood Table
    BloodTableManager tableManager = new BloodTableManager(this);
    getServer().getPluginManager().registerEvents(tableManager, this);
    tableManager.registerRecipe();
}
