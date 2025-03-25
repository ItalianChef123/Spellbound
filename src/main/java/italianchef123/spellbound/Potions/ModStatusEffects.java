package italianchef123.spellbound.Potions;

import italianchef123.spellbound.Spellbound;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

public class ModStatusEffects {
    public static RegistryEntry<StatusEffect> instantManaEffect = registerStatusEffect("instant_mana", new InstantManaEffect());
    public static RegistryEntry<StatusEffect> manaRegenerationEffect = registerStatusEffect("mana_regeneration", new RegenManaEffect());

    public static RegistryEntry<StatusEffect> registerStatusEffect(String name, StatusEffect statusEffect) {
        return Registry.registerReference(Registries.STATUS_EFFECT, Identifier.of(Spellbound.MOD_ID, name), statusEffect);
    }
    public static void initialise() {
    }
}
