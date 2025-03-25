package italianchef123.spellbound.blocks;

import italianchef123.spellbound.Spellbound;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;

public class ModScreenHandlers {
    public static final ScreenHandlerType<MagicWorkbenchScreenHandler> MAGIC_WORKBENCH_SCREEN_HANDLER =
        Registry.register(Registries.SCREEN_HANDLER, Identifier.of(Spellbound.MOD_ID, "magic_workbench_screen_handler"),
            new ExtendedScreenHandlerType<>(MagicWorkbenchScreenHandler::new, BlockPos.PACKET_CODEC));

    public static void registerScreenHandlers() {
        Spellbound.LOGGER.info("Registering screen handlers");
    }
}
