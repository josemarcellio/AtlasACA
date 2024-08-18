package com.josemarcellio.atlasaca.commands.ban;

import com.josemarcellio.atlasaca.commands.SubCommand;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class BanManagerCommand implements CommandExecutor {

    private final Map<String, SubCommand> subCommands = new HashMap<>();
    private final Set<SubCommand> uniqueSubCommands = new HashSet<>();

    public BanManagerCommand(JavaPlugin plugin) {
        addSubCommand(new BanCommand());
        plugin.getCommand("banmanager").setExecutor(this);
    }

    private void addSubCommand(SubCommand subCommand) {
        subCommands.put(subCommand.getCommandName().toLowerCase(), subCommand);
        uniqueSubCommands.add(subCommand);
        for (String alias : subCommand.getAliases()) {
            subCommands.put(alias.toLowerCase(), subCommand);
        }
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, String[] args) {
        if (args.length == 0) {
            sender.sendMessage("Available sub-commands:");
            for (SubCommand subCommand : uniqueSubCommands) {
                if (sender.hasPermission(subCommand.getPermission())) {
                    String aliases = String.join(", ", subCommand.getAliases());
                    sender.sendMessage("- " + subCommand.getCommandName() + (aliases.isEmpty() ? "" : " (aliases: " + aliases + ")") + ": " + subCommand.getDescription());
                }
            }
            return true;
        }

        SubCommand subCommand = subCommands.get(args[0].toLowerCase());

        if (subCommand != null) {
            if (sender.hasPermission(subCommand.getPermission())) {
                subCommand.execute(sender, args);
            } else {
                sender.sendMessage("You do not have permission to use this command.");
            }
        } else {
            sender.sendMessage("Usage: /banmanager (sub-commands). Available sub-commands:");
            for (SubCommand sc : uniqueSubCommands) {
                if (sender.hasPermission(subCommand.getPermission())) {
                    String aliases = String.join(", ", sc.getAliases());
                    sender.sendMessage("- " + sc.getCommandName() + (aliases.isEmpty() ? "" : " (aliases: " + aliases + ")") + ": " + sc.getDescription());
                }
            }
        }

        return true;
    }
}
