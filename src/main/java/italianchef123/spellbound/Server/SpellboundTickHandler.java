package italianchef123.spellbound.Server;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.entity.FallingBlockEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

import java.util.*;

public class SpellboundTickHandler {
    public static final Map<FallingBlockEntity, TelekinesisEntry> telekinesisBlocks = new HashMap<>();
    public static final Set<FallingBlockEntity> landedBlocks = new HashSet<>();

    public static void initialise() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            Iterator<Map.Entry<FallingBlockEntity, TelekinesisEntry>> iterator = telekinesisBlocks.entrySet().iterator();

            while (iterator.hasNext()) {

                Map.Entry<FallingBlockEntity, TelekinesisEntry> entry = iterator.next();
                FallingBlockEntity block = entry.getKey();
                TelekinesisEntry data = entry.getValue();

                if (block.isRemoved()) {
                    iterator.remove();
                    continue;
                }
                block.setNoGravity(true);
                if (data.ticksLeft > 5) {
                    block.addVelocity(block.getVelocity().x, 0.2, block.getVelocity().z);
                    data.ticksLeft--;
                } else if (data.ticksLeft <= 0) {
                    block.addVelocity(data.direction);
                    iterator.remove();
                    block.setNoGravity(false);
                    landedBlocks.add(block);
                } else {
                    data.ticksLeft--;
                }
            }

            Iterator<FallingBlockEntity> landIterator = landedBlocks.iterator();
            while (landIterator.hasNext()) {
                FallingBlockEntity block = landIterator.next();

                if (block.isOnGround()) {
                    BlockPos pos = block.getBlockPos();
                    if (block.getWorld().getBlockState(pos).isAir()) {
                        block.getWorld().setBlockState(pos, block.getBlockState());
                    }
                    block.discard();
                    landIterator.remove();
                }
            }
        });
    }

    public static class TelekinesisEntry {
        public int ticksLeft;
        public Vec3d direction;

        public TelekinesisEntry(int ticksLeft, Vec3d direction) {
            this.ticksLeft = ticksLeft;
            this.direction = direction;
        }
    }
}
