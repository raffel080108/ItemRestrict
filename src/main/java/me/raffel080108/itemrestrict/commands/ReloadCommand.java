package me.raffel080108.itemrestrict.commands;

import me.raffel080108.itemrestrict.ItemRestrict;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.bukkit.annotation.CommandPermission;
import revxrsal.commands.command.CommandActor;

public final class ReloadCommand {
    private final ItemRestrict main;

    public ReloadCommand(ItemRestrict main) {
        this.main = main;
    }

    @Command("itemRestrict reload")
    @CommandPermission("itemRestrict.reload")
    private void reloadCommand(CommandActor sender) {
        main.saveDefaultConfig();
        main.reloadConfig();
        sender.reply("§aConfiguration reloaded");
        main.getLogger().info("Configuration reloaded by " + sender.getName());
    }
}
