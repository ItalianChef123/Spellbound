package italianchef123.spellbound;

import com.mojang.serialization.Codec;
import net.minecraft.component.ComponentType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import java.util.List;

public class ModDataComponents {
    public static final ComponentType<Integer> SPELL_INDEX = Registry.register(
        Registries.DATA_COMPONENT_TYPE,
        Identifier.of(Spellbound.MOD_ID, "spell_index"),
        ComponentType.<Integer>builder().codec(Codec.INT).build()
    );

    public static final ComponentType<List<String>> STORED_SPELLS = Registry.register(
        Registries.DATA_COMPONENT_TYPE,
        Identifier.of(Spellbound.MOD_ID, "stored_spells"),
        ComponentType.<List<String>>builder().codec(Codec.list(Codec.STRING)).build()
    );
}
