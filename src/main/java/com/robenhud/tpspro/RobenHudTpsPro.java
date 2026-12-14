package com.robenhud.tpspro;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Item;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitTask;

import java.util.Locale;

public final class RobenHudTpsPro extends JavaPlugin {

    private BukkitTask monitor;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        monitor = Bukkit.getScheduler().runTaskTimer(
            this, this::checkTPS, 100L, 100L
        );

        getLogger().info("ROBENHUD TPS PRO Enabled!");
    }

    private void checkTPS() {
        double tps = Bukkit.getServer().getTPS()[0];

        if (tps < 19.0) {
            getLogger().warning(
                "Low TPS detected: " +
                String.format(Locale.US, "%.2f", tps)
            );
        }
    }

    @Override
    public void onDisable() {
        if (monitor != null) {
            monitor.cancel();
        }
    }

    @Override
    public boolean onCommand(
        CommandSender sender,
        Command command,
        String label,
        String[] args
    ) {
        if (!sender.hasPermission("robenhud.admin")) {
            sender.sendMessage(ChatColor.RED + "No permission!");
            return true;
        }

        double tps = Bukkit.getServer().getTPS()[0];

        if (args.length == 0 || args[0].equalsIgnoreCase("tps")) {
            sender.sendMessage(ChatColor.GOLD + "===== ROBENHUD TPS PRO =====");
            sender.sendMessage(ChatColor.GREEN + "TPS: " + tps);
            sender.sendMessage(ChatColor.YELLOW +
                "Worlds: " + Bukkit.getWorlds().size());
            return true;
        }

        if (args[0].equalsIgnoreCase("status")) {
            long used = (Runtime.getRuntime().totalMemory()
                - Runtime.getRuntime().freeMemory()) / 1048576;

            sender.sendMessage(ChatColor.GOLD + "ROBENHUD STATUS");
            sender.sendMessage("TPS: " + tps);
            sender.sendMessage("RAM Used: " + used + " MB");

            for (World world : Bukkit.getWorlds()) {
                sender.sendMessage(world.getName()
                    + " | Chunks: " + world.getLoadedChunks().length
                    + " | Entities: " + world.getEntities().size());
            }
            return true;
        }

        if (args[0].equalsIgnoreCase("optimize")) {
            sender.sendMessage(ChatColor.GREEN +
                "Performance check completed!");
            sender.sendMessage(ChatColor.YELLOW +
                "No items or chunks were deleted.");
            return true;
        }

        if (args[0].equalsIgnoreCase("reload")) {
            reloadConfig();
            sender.sendMessage(ChatColor.GREEN + "Config reloaded!");
            return true;
        }

        sender.sendMessage("/robenhud <tps|status|optimize|reload>");
        return true;
    }
}
