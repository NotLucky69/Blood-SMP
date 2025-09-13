package com.bloodsmp;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

public class PlayerEvents implements Listener {

    private final BloodSMP plugin;

    public PlayerEvents(BloodSMP plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {
        Player dead = event.getEntity();
        Player killer = dead.getKiller();

        if (killer != null && killer != dead) {
            killer.sendMessage(ChatColor.RED + "You gained 1 blood!");
        }
    }
}

// Dead player ka blood -1
        plugin.addBlood(dead, -1);
        dead.sendMessage(ChatColor.DARK_RED + "You lost 1 blood! Now you have " + plugin.getBlood(dead) + " blood.");
    }
}
package com.bloodsmp;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

public class PlayerEvents implements Listener {

    private final BloodSMP plugin;

    public PlayerEvents(BloodSMP plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {
        Player dead = event.getEntity();
        Player killer = dead.getKiller();

        if (killer != null && killer != dead) {
            plugin.addBlood(killer, 1);
            killer.sendMessage(ChatColor.RED + "You gained +1 blood! Now you have " + plugin.getBlood(killer) + " blood.");
        }

        plugin.addBlood(dead, -1);
        dead.sendMessage(ChatColor.DARK_RED + "You lost 1 blood! Now you have " + plugin.getBlood(dead) + " blood.");
    }
}
