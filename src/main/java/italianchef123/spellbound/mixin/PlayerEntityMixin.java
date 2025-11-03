package italianchef123.spellbound.mixin;

import italianchef123.spellbound.util.IEntityDataSaver;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntity.class)
public class PlayerEntityMixin implements IEntityDataSaver {
    @Unique
    private NbtCompound spellboundPersistentData = new NbtCompound();

    @Override
    public NbtCompound getPersistentData() {
        if (this.spellboundPersistentData == null) {
            this.spellboundPersistentData = new NbtCompound();
        }
        return spellboundPersistentData;
    }

    @Override
    public void setPersistentData(NbtCompound nbt) {
        this.spellboundPersistentData = nbt;
    }

    @Inject(method = "writeCustomDataToNbt", at = @At("TAIL"))
    private void writeCustomDataToNbt(NbtCompound nbt, CallbackInfo ci) {
        if (spellboundPersistentData != null) {
            nbt.put("teleport_locations", spellboundPersistentData);
        }
    }

    @Inject(method = "readCustomDataFromNbt", at = @At("TAIL"))
    private void readCustomDataFromNbt(NbtCompound nbt, CallbackInfo ci) {
        if (nbt.contains("teleport_locations")) {
            spellboundPersistentData = nbt.getCompound("teleport_locations");
        }
    }
}
