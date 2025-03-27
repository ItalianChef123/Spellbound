package italianchef123.spellbound.mixin;

import italianchef123.spellbound.Server.ManaAcessor;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntity.class)
public class ManaComponentMixin implements ManaAcessor {
    @Unique
    private float mana = 100.0f; // Default mana value

    @Inject(method = "writeCustomDataToNbt", at = @At("HEAD"))
    private void saveManaData(NbtCompound nbt, CallbackInfo ci) {
        nbt.putFloat("mana", this.mana);
    }

    @Inject(method = "readCustomDataFromNbt", at = @At("HEAD"))
    private void loadManaData(NbtCompound nbt, CallbackInfo ci) {
        if (nbt.contains("mana")) {
            this.mana = nbt.getFloat("mana").get();
        }
    }

    @Override
    public float getMana() {
        return this.mana;
    }

    @Override
    public void setMana(float mana) {
        if (mana > 100) {
            this.mana = 100;
        } else if (mana < 0) {
            this.mana = 0;
        } else {
            this.mana = mana;
        }
    }
}
