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
    private int maxMana = 100;
    @Unique
    private float mana = maxMana;

    @Inject(method = "writeCustomDataToNbt", at = @At("HEAD"))
    private void saveManaData(NbtCompound nbt, CallbackInfo ci) {
        nbt.putFloat("mana", this.mana);
        nbt.putInt("maxMana", this.maxMana);
    }

    @Inject(method = "readCustomDataFromNbt", at = @At("HEAD"))
    private void loadManaData(NbtCompound nbt, CallbackInfo ci) {
        if (nbt.contains("mana")) {
            this.mana = nbt.getFloat("mana");
        }
        if (nbt.contains("maxMana")) {
            this.maxMana = nbt.getInt("maxMana");
        }
    }

    @Override
    public float getMana() {
        return this.mana;
    }

    @Override
    public void setMana(float mana) {
        if (mana > this.maxMana) {
            this.mana = this.maxMana;
        } else if (mana < 0) {
            this.mana = 0;
        } else {
            this.mana = mana;
        }
    }

    @Override
    public int getMaxMana() {
        return this.maxMana;
    }

    public void setMaxMana(int maxMana) {
        this.maxMana = Math.max(maxMana, 0);
    }
}
