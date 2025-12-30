package italianchef123.spellbound.Spells;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;

import java.util.List;

public class Divinate extends Spell {

    public Divinate(int manaCost, String id, String name, Integer powerLevel) {
        super(manaCost, id, name, powerLevel);
    }

    @Override
    public void cast(PlayerEntity player) {
        if (!(player instanceof ServerPlayerEntity)) return;

        double radius = 25;
        Vec3d pos = player.getPos();
        Box box = new Box(
            pos.x - radius, pos.y - radius, pos.z - radius,
            pos.x + radius, pos.y + radius, pos.z + radius
        );

        List<Entity> entities = player.getWorld()
            .getOtherEntities(player, box)
            .stream()
            .filter(e -> e instanceof LivingEntity && !(e instanceof PlayerEntity))
            .toList();

        for (Entity entity : entities) {
            LivingEntity le = (LivingEntity) entity;
            le.addStatusEffect(new StatusEffectInstance(StatusEffects.GLOWING, 100, 0, false, false));
        }
    }
}
