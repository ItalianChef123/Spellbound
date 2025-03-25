package italianchef123.spellbound.Items;

import italianchef123.spellbound.Spells.Spell;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;

public class Scroll extends Item {
    public Spell getStoredSpell() {
        return this.storedSpell;
    }

    public Spell storedSpell;
    public Scroll(Settings settings, Spell storedSpell) {
        super(settings);
        this.storedSpell = storedSpell;
    }

    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        this.storedSpell.cast(user);
        user.getMainHandStack().decrement(1);
        return ActionResult.SUCCESS;
    }
}
