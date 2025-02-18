package italianchef123.spellbound.Items;

import italianchef123.spellbound.Spells.Spell;
import italianchef123.spellbound.Spells.Spells;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

import java.util.Arrays;
import java.util.List;

public class Wand extends Item {
    List<Spell> spells = Arrays.asList(Spells.fireball, Spells.healing, Spells.swiftStep);
    private static Integer index = 0;
    public Wand(Settings settings) {
        super(settings);
    }

    public static void incrementIndex() {
        index++;
        if (index > 2) {
            index = 0;
        }
    }

    public static void decrementIndex() {
        index --;
        if (index < 0) {
            index = 2;
        }
    }

    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        this.spells.get(index).cast(user);
        return TypedActionResult.pass(user.getMainHandStack());
    }
}
