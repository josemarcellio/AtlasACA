package com.josemarcellio.atlasaca.listener;

import com.josemarcellio.atlasaca.commands.CustomCommandSender;
import com.josemarcellio.atlasaca.manager.BanManager;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

import java.util.UUID;

public class PlayerQuitListener implements Listener {

    private final BanManager banManager;

    public PlayerQuitListener(BanManager banManager) {
        this.banManager = banManager;
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        UUID uuid = player.getUniqueId();
        if (banManager.isPlayerBanned(uuid)) {
            String command = "tempban -s " + player.getName() + " " + "5m" + " " + banManager.getVulcanFlagReasonsFormatted(uuid);
            CustomCommandSender customSender = new CustomCommandSender();
            Bukkit.dispatchCommand(customSender, command);
            banManager.unbanPlayer(uuid);
            banManager.removeVulcanFlaggedPlayer(uuid);
        }
    }
}