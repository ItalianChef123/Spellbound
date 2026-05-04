package italianchef123.spellbound.blocks.entity;

import italianchef123.spellbound.Items.Scroll;
import italianchef123.spellbound.Spells.SpellRegistry;
import italianchef123.spellbound.blocks.ImplementedInventory;
import italianchef123.spellbound.recipe.MagicWorkbenchRecipe;
import italianchef123.spellbound.screen.screenhandlers.MagicWorkbenchScreenHandler;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.minecraft.advancement.Advancement;
import net.minecraft.advancement.AdvancementProgress;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventories;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import net.minecraft.nbt.NbtString;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.Registries;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

import static italianchef123.spellbound.Items.ModItems.SCROLL;

public class MagicWorkbenchBlockEntity extends BlockEntity implements ExtendedScreenHandlerFactory, ImplementedInventory {
    private final DefaultedList<ItemStack> inventory = DefaultedList.ofSize(9, ItemStack.EMPTY);
    private static final int SPELLBOOK_SLOT = 8;

    protected final PropertyDelegate propertyDelegate;
    private int progress = 0;
    private int maxProgress = 72;
    private ServerPlayerEntity craftingPlayer;

    public MagicWorkbenchBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.MAGIC_WORKBENCH_BLOCK_ENTITY, pos, state);
        this.propertyDelegate = new PropertyDelegate() {
            @Override
            public int get(int index) {
                return switch (index) {
                    case 0 -> progress;
                    case 1 -> maxProgress;
                    default -> 0;
                };
            }

            @Override
            public void set(int index, int value) {
                switch (index) {
                    case 0 -> progress = value;
                    case 1 -> maxProgress = value;
                }
            }

            @Override
            public int size() {
                return 2;
            }
        };
    }

    @Override
    public DefaultedList<ItemStack> getItems() {
        return inventory;
    }

    @Override
    public void readNbt(NbtCompound nbt) {
        super.readNbt(nbt);
        Inventories.readNbt(nbt, inventory);
        progress = nbt.getInt("magic_workbench.progress");
    }

    @Override
    protected void writeNbt(NbtCompound nbt) {
        super.writeNbt(nbt);
        Inventories.writeNbt(nbt, inventory);
        nbt.putInt("magic_workbench.progress", progress);
    }

    @Override
    public void writeScreenOpeningData(ServerPlayerEntity serverPlayerEntity, PacketByteBuf packetByteBuf) {
        packetByteBuf.writeBlockPos(this.pos);
    }

    @Override
    public Text getDisplayName() {
        return Text.translatable("block.entity.magic_workbench");
    }

    @Override
    public @Nullable ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity player) {
        return new MagicWorkbenchScreenHandler(syncId, playerInventory, this, propertyDelegate);
    }

    private Optional<MagicWorkbenchRecipe> getCurrentRecipe() {
        SimpleInventory inv = new SimpleInventory(this.size());
        for (int i = 0; i < this.size(); i++) {
            inv.setStack(i, this.getStack(i));
        }

        assert getWorld() != null;
        return getWorld().getRecipeManager().getFirstMatch(MagicWorkbenchRecipe.Type.INSTANCE, inv, getWorld());
    }

    private boolean hasRecipe() {
        Optional<MagicWorkbenchRecipe> recipe = getCurrentRecipe();
        if (recipe.isEmpty()) return false;

        ItemStack spellbook = getStack(SPELLBOOK_SLOT);
        if (spellbook.isEmpty()) return false;

        return hasAllIngredientsShapeless(recipe.get(), new SimpleInventory(inventory.size()) {{
            for (int i = 0; i < inventory.size(); i++) setStack(i, inventory.get(i));
        }});
    }

    private boolean hasAllIngredientsShapeless(MagicWorkbenchRecipe recipe, SimpleInventory inv) {
        DefaultedList<ItemStack> remaining = DefaultedList.ofSize(inv.size(), ItemStack.EMPTY);
        for (int i = 0; i < inv.size(); i++) remaining.set(i, inv.getStack(i).copy());

        for (Ingredient ingredient : recipe.getIngredients()) {
            boolean matched = false;
            for (int i = 0; i < remaining.size(); i++) {
                ItemStack stack = remaining.get(i);
                if (ingredient.test(stack)) {
                    stack.decrement(1);
                    remaining.set(i, stack);
                    matched = true;
                    break;
                }
            }
            if (!matched) return false;
        }
        return true;
    }

    public static void tick(World world, MagicWorkbenchBlockEntity blockEntity) {
        if (world.isClient()) return;

        if (blockEntity.hasRecipe()) {
            blockEntity.progress++;
            if (blockEntity.progress >= blockEntity.maxProgress) {

                if (blockEntity.craftingPlayer != null) {
                    blockEntity.addSpellToBook(blockEntity.craftingPlayer);
                }
            }
        } else {
            blockEntity.resetProgress();
        }

        blockEntity.markDirty();
    }

    private void addSpellToBook(ServerPlayerEntity serverPlayer) {
        Optional<MagicWorkbenchRecipe> recipeOpt = getCurrentRecipe();
        if (recipeOpt.isEmpty()) return;

        MagicWorkbenchRecipe recipe = recipeOpt.get();
        ItemStack spellbook = getStack(SPELLBOOK_SLOT);
        if (spellbook.isEmpty()) return;

        String spellId = recipe.getSpellId();

        if (spellbook.isOf(Registries.ITEM.get(new Identifier("patchouli:guide_book")))) {
            NbtCompound nbt = spellbook.getOrCreateNbt();
            NbtList list = nbt.getList("SpellboundSpells", NbtElement.STRING_TYPE);
            if (!list.contains(NbtString.of(spellId))) {
                list.add(NbtString.of(spellId));
            }
            nbt.put("SpellboundSpells", list);
            spellbook.setNbt(nbt);
            setStack(SPELLBOOK_SLOT, spellbook);

            if (world instanceof ServerWorld serverWorld) {
                String cleanSpellId = spellId.contains(":") ? spellId.split(":")[1] : spellId;
                Advancement advancement = serverWorld.getServer().getAdvancementLoader()
                    .get(new Identifier("spellbound", "master_" + cleanSpellId.toLowerCase()));
                Advancement advancement2 = serverWorld.getServer().getAdvancementLoader()
                    .get(new Identifier("spellbound", "unlock_" + cleanSpellId.toLowerCase()));
                if (advancement != null) {
                    AdvancementProgress progress = serverPlayer.getAdvancementTracker().getProgress(advancement);
                    for (String criterion : progress.getUnobtainedCriteria()) {
                        serverPlayer.getAdvancementTracker().grantCriterion(advancement, criterion);
                    }
                }
                if (advancement2 != null) {
                    AdvancementProgress progress = serverPlayer.getAdvancementTracker().getProgress(advancement2);
                    for (String criterion : progress.getUnobtainedCriteria()) {
                        serverPlayer.getAdvancementTracker().grantCriterion(advancement2, criterion);
                    }
                }
            }
        } else if (spellbook.isOf(Items.PAPER)) {
            ItemStack scrollStack = new ItemStack(SCROLL);

            if (scrollStack.getItem() instanceof Scroll scroll) {
                scroll.setStoredSpell(scrollStack, SpellRegistry.get(spellId));
            }

            setStack(SPELLBOOK_SLOT, scrollStack);
        }

        for (int i = 0; i < 8; i++) removeStack(i, 1);

        resetProgress();
        this.craftingPlayer = null;
    }

    private void resetProgress() {
        progress = 0;
    }

    public void setCraftingPlayer(@Nullable ServerPlayerEntity player) {
        this.craftingPlayer = player;
    }
}
