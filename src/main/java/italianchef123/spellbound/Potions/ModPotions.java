package italianchef123.spellbound.Potions;

import italianchef123.spellbound.Spellbound;
import italianchef123.spellbound.blocks.ModBlocks;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.Items;
import net.minecraft.potion.Potion;
import net.minecraft.potion.Potions;
import net.minecraft.recipe.BrewingRecipeRegistry;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModPotions {
    public static void initialise() {
        registerPotionRecipes();
    }

    public static final Potion INSTANT_MANA = registerPotion("instant_mana", new Potion(new StatusEffectInstance(ModStatusEffects.instantManaEffect, 0, 0)));
    public static final Potion MANA_REGENERATION = registerPotion("mana_regeneration", new Potion(new StatusEffectInstance(ModStatusEffects.manaRegenerationEffect, 600, 0)));
    public static final Potion STRONG_INSTANT_MANA = registerPotion("strong_instant_mana", new Potion(new StatusEffectInstance(ModStatusEffects.instantManaEffect, 0, 1)));
    public static final Potion STRONG_MANA_REGENERATION = registerPotion("strong_mana_regeneration", new Potion(new StatusEffectInstance(ModStatusEffects.manaRegenerationEffect, 600, 1)));

    public static Potion registerPotion(String name, Potion potion) {
        return Registry.register(Registries.POTION, Identifier.of(Spellbound.MOD_ID, name), potion);
    }

    public static void registerPotionRecipes() {
        BrewingRecipeRegistry.registerPotionRecipe(Potions.AWKWARD, ModBlocks.MANA_FLOWER.asItem(), ModPotions.INSTANT_MANA);
        BrewingRecipeRegistry.registerPotionRecipe(ModPotions.INSTANT_MANA, Items.REDSTONE, ModPotions.MANA_REGENERATION);
        BrewingRecipeRegistry.registerPotionRecipe(ModPotions.INSTANT_MANA, Items.GLOWSTONE_DUST, ModPotions.STRONG_INSTANT_MANA);
        BrewingRecipeRegistry.registerPotionRecipe(ModPotions.MANA_REGENERATION, Items.GLOWSTONE_DUST, ModPotions.STRONG_MANA_REGENERATION);
    }
}
