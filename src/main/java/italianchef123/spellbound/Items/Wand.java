package italianchef123.spellbound.Items;

import italianchef123.spellbound.Spells.Spell;
import italianchef123.spellbound.Spells.SpellRegistry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtInt;
import net.minecraft.nbt.NbtList;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.List;

public class Wand extends Item {

    public static List<Spell> getAllSpellsList() {
        return new ArrayList<>(SpellRegistry.getAllSpells().values());
    }

    public Integer powerLevel;

    public Wand(Settings settings, Integer powerLevel) {
        super(settings);
        this.powerLevel = powerLevel;
    }

    public static void incrementIndex(ItemStack stack) {
        if (stack.getItem() instanceof Wand) {
            NbtCompound nbt = stack.getOrCreateNbt();
            int newIndex = nbt.getInt("spell_index") + 1;
            if (newIndex > getSpells(stack).size() - 1) {
                newIndex = 0;
            }
            nbt.put("spell_index", NbtInt.of(newIndex));
        }
    }

    public static void decrementIndex(ItemStack stack) {
        if (stack.getItem() instanceof Wand) {
            NbtCompound nbt = stack.getOrCreateNbt();
            int newIndex = nbt.getInt("spell_index") - 1;
            if (newIndex < 0) {
                newIndex = getSpells(stack).size() - 1;
            }
            nbt.put("spell_index", NbtInt.of(newIndex));
        }
    }

    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        assert MinecraftClient.getInstance().player != null;
        if (!getSpells(MinecraftClient.getInstance().player.getMainHandStack()).isEmpty()) {
            Spell currentSpell = getSpells(MinecraftClient.getInstance().player.getMainHandStack()).get(getIndex(MinecraftClient.getInstance().player.getMainHandStack()));
            if (currentSpell.powerLevel <= this.powerLevel) {
                currentSpell.cast(user);
            }
            return TypedActionResult.pass(user.getMainHandStack());
        }
        return TypedActionResult.fail(user.getMainHandStack());
    }

    public static void setSpells(ItemStack stack, List<Spell> spells) {
        NbtCompound nbt = stack.getOrCreateNbt();
        NbtList spellList = new NbtList();

        for (Spell spell: spells) {
            spellList.add(NbtInt.of(getAllSpellsList().indexOf(spell)));
        }

        nbt.put("stored_spells", spellList);
    }

    public static List<Spell> getSpells(ItemStack stack) {
        List<Spell> spells = new ArrayList<>();
        NbtCompound nbt = stack.getNbt();

        if (nbt != null && nbt.contains("stored_spells", NbtElement.LIST_TYPE)) {
            NbtList spellList = nbt.getList("stored_spells", NbtElement.INT_TYPE);
            for (int i = 0; i < spellList.size(); i++) {
                spells.add(getAllSpellsList().get(spellList.getInt(i)));
            }
        }
        return spells;
    }

    public static Integer getIndex(ItemStack stack) {
        NbtCompound nbt = stack.getOrCreateNbt();
        return nbt.getInt("spell_index");
    }
    //TODO: Make sure you remove once you've added functionality for the spell workbench, e.g. adding and removing spells
    @Override
    public void inventoryTick(ItemStack stack, World world, Entity entity, int slot, boolean selected) {
        if (!world.isClient && entity instanceof PlayerEntity) {
            if (!stack.hasNbt()) {
                setSpells(stack, getAllSpellsList());
            }
        }
    }
}
