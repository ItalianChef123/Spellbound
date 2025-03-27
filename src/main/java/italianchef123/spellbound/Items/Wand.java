package italianchef123.spellbound.Items;

import italianchef123.spellbound.ModDataComponents;
import italianchef123.spellbound.Spells.Spell;
import italianchef123.spellbound.Spells.Spells;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class Wand extends Item {
    public static List<Spell> allSpells = Arrays.asList(Spells.fireball, Spells.healing, Spells.swiftStep, Spells.graveDigger);
    public Integer powerLevel;

    public Wand(Settings settings, Integer powerLevel) {
        super(settings);
        this.powerLevel = powerLevel;
    }

    public static void incrementIndex(ItemStack stack) {
        Integer spellIndex = stack.get(ModDataComponents.SPELL_INDEX);
        if (spellIndex != null) {
            int newIndex = spellIndex + 1;
            if (newIndex > getSpells(stack).size() - 1) {
                newIndex = 0;
            }
            stack.set(ModDataComponents.SPELL_INDEX, newIndex);
        }
    }

    public static void decrementIndex(ItemStack stack) {
        Integer spellIndex = stack.get(ModDataComponents.SPELL_INDEX);
        if (spellIndex != null) {
            int newIndex = spellIndex - 1;
            if (newIndex < 0) {
                newIndex = getSpells(stack).size() - 1;
            }
            stack.set(ModDataComponents.SPELL_INDEX, newIndex);
        }
    }

    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        assert MinecraftClient.getInstance().player != null;
        Spell currentSpell = getSpells(MinecraftClient.getInstance().player.getMainHandStack()).get(getIndex(MinecraftClient.getInstance().player.getMainHandStack()));
        if (currentSpell.powerLevel <= this.powerLevel) {
            currentSpell.cast(user);
        }
        return ActionResult.SUCCESS;
    }

    public static void setSpells(ItemStack stack, List<Spell> spells) {
        List<String> storedSpells = stack.get(ModDataComponents.STORED_SPELLS);

        assert storedSpells != null;
        for (Spell spell: spells) {
            if (spell.equals(Spells.fireball)) {
                storedSpells.add("fireball");
            } else if (spell.equals(Spells.healing)) {
                storedSpells.add("healing");
            } else if (spell.equals(Spells.swiftStep)) {
                storedSpells.add("swiftStep");
            } else if (spell.equals(Spells.graveDigger)) {
                storedSpells.add("graveDigger");
            } else {
                throw new IllegalArgumentException("Not recognized spell type");
            }
        }

        stack.set(ModDataComponents.STORED_SPELLS, storedSpells);
    }

    public static List<Spell> getSpells(ItemStack stack) {
        List<String> storedSpells = stack.get(ModDataComponents.STORED_SPELLS);
        List<Spell> spells = new ArrayList<>();

        if (storedSpells != null) {
            for (String spell : storedSpells) {
                switch (spell) {
                    case "fireball" -> spells.add(Spells.fireball);
                    case "healing" -> spells.add(Spells.healing);
                    case "swiftStep" -> spells.add(Spells.swiftStep);
                    case "graveDigger" -> spells.add(Spells.graveDigger);
                    default -> throw new IllegalArgumentException("Not recognized spell type");
                }
            }
        }
        return spells;
    }

    public static Integer getIndex(ItemStack stack) {
        return stack.get(ModDataComponents.SPELL_INDEX);
    }

    //TODO: Make sure you remove once you've added functionality for the spell workbench, e.g. adding and removing spells
    @Override
    public void inventoryTick(ItemStack stack, ServerWorld world, Entity entity, @Nullable EquipmentSlot slot) {
        if (!world.isClient && entity instanceof PlayerEntity) {
            List<String> emptyList = new ArrayList<>();
            if (Objects.equals(stack.get(ModDataComponents.STORED_SPELLS), emptyList)){
                setSpells(stack, allSpells);
            }
        }
    }
}
