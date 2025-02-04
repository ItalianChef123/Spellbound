package italianchef123.spellbound;

import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Item;
import net.minecraft.potion.Potion;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModPotions {
    public static void initialise() {
        registerPotion("mana", new Potion(new StatusEffectInstance(StatusEffects.HEALTH_BOOST, 3600, 255)));
    }

    public static void registerPotion(String name, Potion potion) {
        Registry.register(Registries.POTION, Identifier.of(Spellbound.MOD_ID, name), potion);
    }
}
