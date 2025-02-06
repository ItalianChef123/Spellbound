package italianchef123.spellbound.Potions;

import italianchef123.spellbound.Spellbound;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModStatusEffects {
    public static InstantManaEffect instantManaEffect = new InstantManaEffect();
    public static RegenManaEffect manaRegenerationEffect = new RegenManaEffect();
    public static void registerStatusEffect(String name, StatusEffect statusEffect) {
        Registry.register(Registries.STATUS_EFFECT, Identifier.of(Spellbound.MOD_ID, name), statusEffect);
    }
    public static void initialise() {
        registerStatusEffect("instant_mana", instantManaEffect);
        registerStatusEffect("mana_regeneration", manaRegenerationEffect);
    }
}
