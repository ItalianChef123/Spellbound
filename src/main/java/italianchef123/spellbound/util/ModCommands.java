package italianchef123.spellbound.util;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import italianchef123.spellbound.Server.ManaManager;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;

import static net.minecraft.server.command.CommandManager.literal;

public class ModCommands {
    public static void initialise() {
        CommandRegistrationCallback.EVENT.register((dispatcher, dedicated, modded) -> registerCommands(dispatcher));
    }

    private static void registerCommands(CommandDispatcher<ServerCommandSource> dispatcher) {
        dispatcher.register(literal("mana")
            .requires(source -> source.hasPermissionLevel(2))
                .then(literal("add")
                    .then(CommandManager.argument("amount", IntegerArgumentType.integer())
                        .executes(context -> {
                            ManaManager.addMana(context.getSource().getPlayer(), IntegerArgumentType.getInteger(context, "amount"));
                            return 0;
                            })))
                .then(literal("remove")
                    .then(CommandManager.argument("amount", IntegerArgumentType.integer())
                        .executes(context -> {
                            ManaManager.addMana(context.getSource().getPlayer(), -IntegerArgumentType.getInteger(context, "amount"));
                            return 0;
                        })))
                .then(literal("set")
                    .then(CommandManager.argument("amount", IntegerArgumentType.integer())
                        .executes(context -> {
                            ManaManager.setMana(context.getSource().getPlayer(), IntegerArgumentType.getInteger(context, "amount"));
                            return 0;
                        })))
        );
    }
}
