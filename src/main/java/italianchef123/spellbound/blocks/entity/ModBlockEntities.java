package italianchef123.spellbound.blocks.entity;

import italianchef123.spellbound.Spellbound;
import italianchef123.spellbound.blocks.ModBlocks;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlockEntities {
    public static final BlockEntityType<MagicWorkbenchBlockEntity> MAGIC_WORKBENCH_BLOCK_ENTITY = Registry.register(Registries.BLOCK_ENTITY_TYPE, Identifier.of(Spellbound.MOD_ID, "magic_workbench_block_entity"),
        FabricBlockEntityTypeBuilder.create(MagicWorkbenchBlockEntity::new, ModBlocks.MAGIC_WORKBENCH).build());

    public static final BlockEntityType<GreenhouseBlockEntity> GREENHOUSE_BLOCK_ENTITY = Registry.register(Registries.BLOCK_ENTITY_TYPE, Identifier.of(Spellbound.MOD_ID, "greenhouse_block_entity"),
        FabricBlockEntityTypeBuilder.create(GreenhouseBlockEntity::new, ModBlocks.GREENHOUSE).build());

    public static void registerBlockEntities() {
        Spellbound.LOGGER.info("Registering blocks entities");
    }
}
