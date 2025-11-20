package italianchef123.spellbound.Server;

import italianchef123.spellbound.Spells.Spell;
import italianchef123.spellbound.Spells.SpellRegistry;
import italianchef123.spellbound.screen.SpellLoadoutScreen;
import io.netty.buffer.Unpooled;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.advancement.AdvancementProgress;

import java.util.ArrayList;
import java.util.List;

public class MasteredAdvancementsS2CPacket {
    public static final Identifier ID = new Identifier("spellbound", "sync_mastered_advancements");

    public static void send(ServerPlayerEntity player, ServerWorld serverWorld) {
        PacketByteBuf buf = new PacketByteBuf(Unpooled.buffer());
        List<String> masteredSpellIds = new ArrayList<>();

        serverWorld.getServer().getAdvancementLoader().getAdvancements().forEach(advancement -> {
            Identifier id = advancement.getId();
            if (id.getNamespace().equals("spellbound") && id.getPath().startsWith("master_")) {
                AdvancementProgress progress = player.getAdvancementTracker().getProgress(advancement);
                if (progress != null && progress.isDone()) {
                    String spellId = id.getPath().substring("master_".length());
                    masteredSpellIds.add(spellId);
                }
            }
        });

        buf.writeInt(masteredSpellIds.size());
        for (String spellId : masteredSpellIds) {
            buf.writeString(spellId);
        }


        ServerPlayNetworking.send(player, ID, buf);
    }

    public static void receive(MinecraftClient client, PacketByteBuf buf) {
        int size = buf.readInt();
        List<Spell> masteredSpells = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            String spellPath = buf.readString(32767);
            String fullId = "spellbound:" + spellPath;
            Spell spell = SpellRegistry.get(fullId);
            if (spell != null) masteredSpells.add(spell);
        }

        client.execute(() -> {
            ClientSpellData.masteredSpells.clear();
            ClientSpellData.masteredSpells.addAll(masteredSpells);

            if (client.currentScreen instanceof SpellLoadoutScreen screen) {
                screen.init();
            }

        });
    }
}
