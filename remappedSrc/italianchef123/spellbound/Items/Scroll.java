package italianchef123.spellbound.Items;

import italianchef123.spellbound.Spells.Spell;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class Scroll extends Item {
    public Spell getStoredSpell() {
        return this.storedSpell;
    }

    public Spell storedSpell;
    public Scroll(net.minecraft.item.Item.Settings settings, Spell storedSpell) {
        super(settings);
        this.storedSpell = storedSpell;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        this.storedSpell.cast(user);
        user.getMainHandStack().decrement(1);
        return TypedActionResult.pass(user.getMainHandStack());
    }
}
