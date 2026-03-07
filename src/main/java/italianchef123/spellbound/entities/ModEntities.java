package italianchef123.spellbound.entities;

import italianchef123.spellbound.Spellbound;
import italianchef123.spellbound.entities.custom.ArcaneBulwarkEntity;
import italianchef123.spellbound.entities.custom.ExplosionlessFireball;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModEntities {
    public static final EntityType<ExplosionlessFireball> EXPLOSIONLESS_FIREBALL = Registry.register(
        Registries.ENTITY_TYPE,
        new Identifier(Spellbound.MOD_ID, "explosionless_fireball"),
        FabricEntityTypeBuilder.<ExplosionlessFireball>create(SpawnGroup.MISC, ExplosionlessFireball::new)
            .dimensions(EntityDimensions.fixed(0.25f, 0.25f))
            .trackRangeBlocks(64)
            .trackedUpdateRate(10)
            .build()
    );

    public static final EntityType<ArcaneBulwarkEntity> ARCANE_BULWARK = Registry.register(Registries.ENTITY_TYPE,
        new Identifier(Spellbound.MOD_ID, "arcane_bulwark"),
        FabricEntityTypeBuilder.create(SpawnGroup.MISC, ArcaneBulwarkEntity::new).dimensions(EntityDimensions.fixed(0.1f, 0.1f)).build());
}
