package italianchef123.spellbound.Items;

import italianchef123.spellbound.Spells.Spell;
import italianchef123.spellbound.Spells.SpellRegistry;
import net.minecraft.advancement.Advancement;
import net.minecraft.advancement.AdvancementProgress;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class Scroll extends Item {
    public Scroll(Settings settings) {
        super(settings);
    }

    public void setStoredSpell(ItemStack stack, Spell storedSpell) {
        if (storedSpell != null) {
            NbtCompound compound = stack.getOrCreateNbt();
            compound.putString("spellbound:stored_spell", storedSpell.id);
        }
    }

    public Spell getStoredSpell(ItemStack stack) {
        if (stack.hasNbt()) {
            assert stack.getNbt() != null;
            if (stack.getNbt().contains("spellbound:stored_spell")) {
                String spellId = stack.getNbt().getString("spellbound:stored_spell");
                return SpellRegistry.get(spellId);
            }
        }
        return null;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        Spell spell = getStoredSpell(stack);
        assert stack.getNbt() != null;
        String spellId = stack.getNbt().getString("spellbound:stored_spell");

        if (!user.isSneaking()) {
            if (spell != null) {
                spell.cast(user);
                stack.decrement(1);
                return TypedActionResult.success(stack, world.isClient());
            }
            return TypedActionResult.fail(stack);
        } else {
            if (spell != null) {
                if (user instanceof ServerPlayerEntity serverPlayer && world instanceof ServerWorld serverWorld) {
                    String cleanSpellId = spellId.contains(":") ? spellId.split(":")[1] : spellId;
                    Advancement advancement = serverWorld.getServer().getAdvancementLoader()
                        .get(new Identifier("spellbound", "unlock_" + cleanSpellId.toLowerCase()));
                    if (advancement != null) {
                        AdvancementProgress progress = serverPlayer.getAdvancementTracker().getProgress(advancement);
                        for (String criterion : progress.getUnobtainedCriteria()) {
                            serverPlayer.getAdvancementTracker().grantCriterion(advancement, criterion);
                        }
                        return TypedActionResult.success(stack, world.isClient());
                    }
                }
            }
            return TypedActionResult.fail(stack);
        }
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        Spell spell = getStoredSpell(stack);

        if (spell != null) {
            tooltip.add(Text.translatable("tooltip.spellbound.scroll.contains", spell.name));
        }

        super.appendTooltip(stack, world, tooltip, context);
    }
}
