package italianchef123.spellbound.Items;

import italianchef123.spellbound.Server.ManaManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class EmptyManaCrystal extends Item {
    public EmptyManaCrystal(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        if (ManaManager.getMana(user) >= 100) {
            user.getStackInHand(hand).decrement(1);
            ManaManager.addMana(user, -100);
            user.giveItemStack(new ItemStack(ModItems.FULL_MANA_CRYSTAL));
            return TypedActionResult.success(user.getStackInHand(hand));
        }
        return TypedActionResult.fail(user.getStackInHand(hand));
    }
}
