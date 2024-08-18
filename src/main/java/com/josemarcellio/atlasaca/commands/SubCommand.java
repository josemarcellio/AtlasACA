package com.josemarcellio.atlasaca.commands;

import org.bukkit.command.CommandSender;

import java.util.List;

public abstract class SubCommand {

    public abstract String getCommandName();

    public abstract String getPermission();

    public abstract String getDescription();

    public abstract List<String> getAliases();

    public abstract void execute(CommandSender commandSender, String[] args);
}