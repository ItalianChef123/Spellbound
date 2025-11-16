package italianchef123.spellbound.blocks.entity;

import italianchef123.spellbound.blocks.ImplementedInventory;
import italianchef123.spellbound.recipe.MagicWorkbenchRecipe;
import italianchef123.spellbound.screen.screenhandlers.MagicWorkbenchScreenHandler;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventories;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.recipe.Ingredient;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public class MagicWorkbenchBlockEntity extends BlockEntity implements ExtendedScreenHandlerFactory, ImplementedInventory {
    private final DefaultedList<ItemStack> inventory = DefaultedList.ofSize(9, ItemStack.EMPTY);

    private static final int OUTPUT_SLOT = 8;

    protected final PropertyDelegate propertyDelegate;
    private int progress = 0;
    private int maxProgress = 72;

    public MagicWorkbenchBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.MAGIC_WORKBENCH_BLOCK_ENTITY, pos, state);
        this.propertyDelegate = new PropertyDelegate() {
            @Override
            public int get(int index) {
                return switch(index) {
                    case 0 -> MagicWorkbenchBlockEntity.this.progress;
                    case 1 -> MagicWorkbenchBlockEntity.this.maxProgress;
                    default -> 0;
                };
            }

            @Override
            public void set(int index, int value) {
                switch (index) {
                    case 0 -> MagicWorkbenchBlockEntity.this.progress = value;
                    case 1 -> MagicWorkbenchBlockEntity.this.maxProgress = value;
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
        return new MagicWorkbenchScreenHandler(syncId, playerInventory, this, this.propertyDelegate);
    }

    private boolean hasRecipe() {
        Optional<MagicWorkbenchRecipe> recipe = getCurrentRecipe();

        if (recipe.isEmpty()) return false;

        assert getWorld() != null;
        ItemStack outputStack = recipe.get().getOutput(getWorld().getRegistryManager());

        return canInsertIntoOutputSlot(outputStack) && hasAllIngredientsShapeless(recipe.get(), new SimpleInventory(inventory.size()) {{
            for (int i = 0; i < inventory.size(); i++) setStack(i, MagicWorkbenchBlockEntity.this.getStack(i));
        }});

    }

    private Optional<MagicWorkbenchRecipe> getCurrentRecipe() {
        SimpleInventory inv = new SimpleInventory(this.size());
        for (int i = 0; i < this.size(); i++) {
            inv.setStack(i, this.getStack(i));
        }

        assert getWorld() != null;
        return getWorld().getRecipeManager().getFirstMatch(MagicWorkbenchRecipe.Type.INSTANCE, inv, getWorld());
    }

    private boolean hasAllIngredients(MagicWorkbenchRecipe recipe) {
        for (int i = 0; i < 8; i++) {
            if (!recipe.getIngredients().get(i).test(this.getStack(i))) {
                return false;
            }
        }
        return true;
    }

    private boolean hasAllIngredientsShapeless(MagicWorkbenchRecipe recipe, SimpleInventory inventory) {
        DefaultedList<ItemStack> remaining = DefaultedList.ofSize(inventory.size(), ItemStack.EMPTY);
        for (int i = 0; i < inventory.size(); i++) {
            remaining.set(i, inventory.getStack(i).copy());
        }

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


    private boolean canInsertIntoOutputSlot(ItemStack stack) {
        ItemStack outputSlotStack = this.getStack(OUTPUT_SLOT);

        if (outputSlotStack.isEmpty()) return true;
        if (!outputSlotStack.isOf(stack.getItem())) return false;

        return outputSlotStack.getCount() + stack.getCount() <= outputSlotStack.getMaxCount();
    }

    public static void tick(World world, BlockPos pos, BlockState state, MagicWorkbenchBlockEntity blockEntity) {
        if (world.isClient()) return;

        if (blockEntity.hasRecipe()) {
            blockEntity.progress++;

            if (blockEntity.progress >= blockEntity.maxProgress) {
                blockEntity.craftItem();
            }
        } else {
            blockEntity.resetProgress();
        }

        blockEntity.markDirty();
    }

    private void craftItem() {
        Optional<MagicWorkbenchRecipe> recipe = getCurrentRecipe();
        if (recipe.isEmpty()) return;

        assert getWorld() != null;
        ItemStack result = recipe.get().getOutput(getWorld().getRegistryManager()).copy();
        ItemStack outputStack = this.getStack(OUTPUT_SLOT);

        if (outputStack.isEmpty()) {
            this.setStack(OUTPUT_SLOT, result);
        } else {
            outputStack.increment(result.getCount());
            this.setStack(OUTPUT_SLOT, outputStack);
        }

        for (int i = 0; i < 8; i++) {
            this.removeStack(i, 1);
        }

        resetProgress();
    }

    private void resetProgress() {
        this.progress = 0;
    }
}
