package com.josemarcellio.atlasaca.commands.ban;

import com.josemarcellio.atlasaca.AtlasACA;
import com.josemarcellio.atlasaca.commands.SubCommand;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

public class BanCommand extends SubCommand {

    @Override
    public String getCommandName() {
        return "ban";
    }

    @Override
    public String getPermission() {
        return "banmanager.tempban";
    }

    @Override
    public String getDescription() {
        return "Ban player.";
    }

    @Override
    public List<String> getAliases() {
        return Arrays.asList("banplayer", "banned");
    }

    @Override
    public void execute(CommandSender commandSender, String[] args) {
        if (args.length < 2) {
            commandSender.sendMessage("Usage: /ban <player>");
            return;
        }

        Player target = Bukkit.getPlayer(args[1]);
        if (target == null) {
            commandSender.sendMessage("Player not found or not online.");
            return;
        }

        UUID targetUUID = target.getUniqueId();
        if (!AtlasACA.getBanManager().isPlayerBanned(targetUUID)) {
            AtlasACA.getBanManager().banPlayer(targetUUID);
            String reasons = AtlasACA.getBanManager().getVulcanFlagReasonsFormatted(targetUUID);
            commandSender.sendMessage("Player " + target.getName() + " has been banned. Flag reasons: " + reasons);
        }
    }
}
