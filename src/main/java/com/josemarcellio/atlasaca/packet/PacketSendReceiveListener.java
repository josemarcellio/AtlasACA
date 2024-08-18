package com.josemarcellio.atlasaca.packet;

import com.github.retrooper.packetevents.event.PacketListener;
import com.github.retrooper.packetevents.event.PacketReceiveEvent;
import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.protocol.player.User;
import com.josemarcellio.atlasaca.manager.BanManager;

import java.util.UUID;

public class PacketSendReceiveListener implements PacketListener {

    private final BanManager banManager;

    public PacketSendReceiveListener(BanManager banManager) {
        this.banManager = banManager;
    }

    @Override
    public void onPacketSend(PacketSendEvent event) {
        User user = event.getUser();
        UUID uuid = user.getUUID();

        if (banManager.isPlayerBanned(uuid)) {
            event.setCancelled(true);
        }
    }

    @Override
    public void onPacketReceive(PacketReceiveEvent event) {
        User user = event.getUser();
        UUID uuid = user.getUUID();

        if (banManager.isPlayerBanned(uuid)) {
            event.setCancelled(true);
        }
    }
}
