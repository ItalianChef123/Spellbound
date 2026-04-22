package italianchef123.spellbound.Items;

import italianchef123.spellbound.Spells.Spell;
import italianchef123.spellbound.Spells.SpellRegistry;
import italianchef123.spellbound.blocks.ModBlocks;
import italianchef123.spellbound.screen.SpellLoadoutScreen;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtInt;
import net.minecraft.nbt.NbtList;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import vazkii.patchouli.common.item.ItemModBook;

import java.util.*;

public class Wand extends Item {

    public static List<Spell> getAllSpellsList() {
        return new ArrayList<>(SpellRegistry.getAllSpells().values());
    }

    private static final Map<UUID, Integer> usingMap = new HashMap<>();

    public Integer powerLevel;
    public Integer numOfSlots;
    public Integer levelUpCost;

    public Wand(Settings settings, Integer powerLevel, Integer numOfSlots, Integer levelUpCost) {
        super(settings);
        this.powerLevel = powerLevel;
        this.numOfSlots = numOfSlots;
        this.levelUpCost = levelUpCost;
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
        HitResult hitResult = user.raycast(5.0d, 1.0f, false);
        markUsing(user);

        if (hitResult.getType() == HitResult.Type.BLOCK ) {
            BlockPos blockPos = BlockPos.ofFloored(hitResult.getPos());
            BlockState block = user.getWorld().getBlockState(blockPos);
            if (block.getBlock().equals(ModBlocks.MAGIC_WORKBENCH) && user.getOffHandStack().getItem() instanceof ItemModBook) {
                if (user.getWorld().isClient) {
                    MinecraftClient client = MinecraftClient.getInstance();
                    client.execute(() -> client.setScreen(new SpellLoadoutScreen(user)));
                }
                return TypedActionResult.success(user.getStackInHand(hand));
            }
        }

        if (!getSpells(MinecraftClient.getInstance().player.getStackInHand(hand)).isEmpty()) {
            Spell currentSpell = getSpells(MinecraftClient.getInstance().player.getStackInHand(hand)).get(getIndex(MinecraftClient.getInstance().player.getStackInHand(hand)));
            if (currentSpell.powerLevel <= this.powerLevel) {
                currentSpell.cast(user);
                NbtCompound nbt = MinecraftClient.getInstance().player.getStackInHand(hand).getOrCreateNbt();
                nbt.put("wand_mastery", NbtInt.of(nbt.getInt("wand_mastery") + (currentSpell.manaCost * currentSpell.powerLevel)));
                if (nbt.getInt("wand_mastery") >= this.levelUpCost && this.levelUpCost != -1) {
                    int currentWandIndex = ModItems.WANDS.indexOf(MinecraftClient.getInstance().player.getStackInHand(hand).getItem());
                    ItemStack newWand = new ItemStack(ModItems.WANDS.get(currentWandIndex + 1));
                    newWand.setNbt(MinecraftClient.getInstance().player.getStackInHand(hand).getNbt());
                    assert newWand.getNbt() != null;
                    newWand.getNbt().put("wand_mastery", NbtInt.of(0));
                    MinecraftClient.getInstance().player.setStackInHand(hand, newWand);
                }
            }
            return TypedActionResult.success(user.getMainHandStack());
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

    public static int getIndex(ItemStack stack) {
        NbtCompound nbt = stack.getOrCreateNbt();
        int index = nbt.getInt("spell_index");

        List<Spell> spells = getSpells(stack);
        if (spells.isEmpty()) {
            setIndex(stack, 0);
            return 0;
        }

        if (index < 0) {
            setIndex(stack, 0);
            return 0;
        }

        if (index >= spells.size()) {
            index = spells.size() - 1;
            setIndex(stack, index);
        }

        return index;
    }

    @Override
    public void inventoryTick(ItemStack stack, World world, Entity entity, int slot, boolean selected) {
        if (!world.isClient && entity instanceof PlayerEntity) {
            if (!stack.hasNbt()) {
                setSpells(stack, new ArrayList<>());
            }
        }
    }

    public static void setIndex(ItemStack stack, int index) {
        NbtCompound nbt = stack.getOrCreateNbt();
        nbt.putInt("spell_index", index);
    }

    public static void markUsing(PlayerEntity player) {
        usingMap.put(player.getUuid(), 5);
    }

    public static boolean isPlayerUsing(PlayerEntity player) {
        return usingMap.getOrDefault(player.getUuid(), 0) > 0;
    }

    public static void tickUsage() {
        usingMap.replaceAll((uuid, ticks) -> ticks >0 ? ticks - 1 : 0);
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        super.appendTooltip(stack, world, tooltip, context);
        NbtCompound nbt = stack.getNbt();
        int wandMastery = 0;
        if (nbt != null){
            wandMastery = nbt.getInt("wand_mastery");
        }
        if (stack.getItem() != ModItems.DRAGON_WAND) {
            tooltip.add(Text.literal("Mastery: " + wandMastery + "/" + this.levelUpCost));
        } else {
            tooltip.add(Text.literal("Mastery: " + wandMastery));
        }
    }
}
