package italianchef123.spellbound.Potions;

import italianchef123.spellbound.Spellbound;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.potion.Potion;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModPotions {
    public static void initialise() {
        registerPotion("instant_mana", new Potion( "instant_mana", new StatusEffectInstance(ModStatusEffects.instantManaEffect, 0, 0)));
        registerPotion("mana_regeneration", new Potion("mana_regeneration", new StatusEffectInstance(ModStatusEffects.manaRegenerationEffect, 600, 0)));
        registerPotion("strong_instant_mana", new Potion("strong_instant_mana", new StatusEffectInstance(ModStatusEffects.instantManaEffect, 0, 1)));
        registerPotion("strong_mana_regeneration", new Potion("strong_mana_regeneration", new StatusEffectInstance(ModStatusEffects.manaRegenerationEffect, 600, 1)));
    }

    public static void registerPotion(String name, Potion potion) {
        Registry.register(Registries.POTION, Identifier.of(Spellbound.MOD_ID, name), potion);
    }
}
