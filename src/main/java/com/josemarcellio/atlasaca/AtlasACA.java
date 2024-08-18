package com.josemarcellio.atlasaca;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.event.PacketListenerPriority;
import com.josemarcellio.atlasaca.commands.ban.BanManagerCommand;
import com.josemarcellio.atlasaca.listener.AntiCheatListener;
import com.josemarcellio.atlasaca.listener.PlayerQuitListener;
import com.josemarcellio.atlasaca.manager.BanManager;
import com.josemarcellio.atlasaca.packet.PacketSendReceiveListener;
import io.github.retrooper.packetevents.factory.spigot.SpigotPacketEventsBuilder;
import org.bukkit.plugin.java.JavaPlugin;

public class AtlasACA extends JavaPlugin {

    private static BanManager banManager;

    @Override
    public void onLoad() {
        PacketEvents.setAPI(SpigotPacketEventsBuilder.build(this));
        PacketEvents.getAPI().getSettings().reEncodeByDefault(false)
                .checkForUpdates(false)
                .bStats(false);
        PacketEvents.getAPI().load();
    }

    @Override
    public void onEnable() {
        banManager = new BanManager();
        new BanManagerCommand(this);


        PacketEvents.getAPI().getEventManager().registerListener(new PacketSendReceiveListener(banManager),
                PacketListenerPriority.LOW);

        PacketEvents.getAPI().init();

        getServer().getPluginManager().registerEvents(new AntiCheatListener(), this);
        getServer().getPluginManager().registerEvents(new PlayerQuitListener(banManager), this);
    }

    @Override
    public void onDisable() {
        PacketEvents.getAPI().terminate();
    }

    public static BanManager getBanManager() {
        return banManager;
    }
}
