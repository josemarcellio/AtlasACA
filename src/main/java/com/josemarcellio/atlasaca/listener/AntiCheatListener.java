package com.josemarcellio.atlasaca.listener;

import ac.grim.grimac.api.events.FlagEvent;
import com.josemarcellio.atlasaca.AtlasACA;
import me.frep.vulcan.api.event.VulcanFlagEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class AntiCheatListener implements Listener {

    @EventHandler
    public void onVulcanFlag(VulcanFlagEvent event) {
        String reason = event.getCheck().getName().toLowerCase();
        AtlasACA.getBanManager().addVulcanFlaggedPlayer(event.getPlayer().getUniqueId(), reason);
    }

    @EventHandler
    public void onGrimFlag(FlagEvent event) {
        String reason = event.getCheck().getCheckName().toLowerCase();
        AtlasACA.getBanManager().addVulcanFlaggedPlayer(event.getPlayer().getUniqueId(),
                reason.replace("simulation", "invalidmovement")
                        .replace("knockback", "velocity"));
    }
}
