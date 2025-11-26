package italianchef123.spellbound.Items;

import italianchef123.spellbound.Server.ManaManager;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.FoodComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class MaxManaLevelUpConsumable extends Item {
    private final int maxMana;

    public MaxManaLevelUpConsumable(FabricItemSettings settings, int maxMana) {
        super(settings.food(new FoodComponent.Builder().alwaysEdible().hunger(20).saturationModifier(20).build()));
        this.maxMana = maxMana;
    }

    @Override
    public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
        if (!world.isClient && user instanceof PlayerEntity player) {
            int oldMax = ManaManager.getMaxMana(player);
            ManaManager.setMaxMana(player, maxMana);
            System.out.println("[Spellbound] Food applied maxMana change to " + user.getName().getString() +
                " oldMax=" + oldMax + " newMax=" + ManaManager.getMaxMana(player));
        }
        return super.finishUsing(stack, world, user);
    }
}
