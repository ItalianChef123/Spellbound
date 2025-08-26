package italianchef123.spellbound.blocks.screenhandlers;

import italianchef123.spellbound.Spellbound;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.Identifier;

public class ModScreenHandlers {
    public static final ScreenHandlerType<MagicWorkbenchScreenHandler> MAGIC_WORKBENCH_SCREEN_HANDLER =
        Registry.register(Registries.SCREEN_HANDLER, Identifier.of(Spellbound.MOD_ID, "magic_workbench"),
            new ExtendedScreenHandlerType<>(MagicWorkbenchScreenHandler::new));

    public static final ScreenHandlerType<GreenhouseScreenHandler> GREENHOUSE_SCREEN_HANDLER =
        Registry.register(Registries.SCREEN_HANDLER, Identifier.of(Spellbound.MOD_ID, "greenhouse"),
            new ExtendedScreenHandlerType<>(GreenhouseScreenHandler::new));

    public static void registerScreenHandlers() {
        Spellbound.LOGGER.info("Registering screen handlers");
    }
}
