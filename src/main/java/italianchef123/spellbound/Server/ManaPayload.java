package italianchef123.spellbound.Server;

import italianchef123.spellbound.Spellbound;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;

public record ManaPayload(BlockPos pos, Float mana) implements CustomPayload {
    public static final Identifier MANA_PAYLOAD_ID = Identifier.of(Spellbound.MOD_ID, "mana_payload");
    public static final CustomPayload.Id<ManaPayload> ID = new CustomPayload.Id<>(MANA_PAYLOAD_ID);
    public static final PacketCodec<RegistryByteBuf, ManaPayload> CODEC = PacketCodec.tuple(
        BlockPos.PACKET_CODEC, ManaPayload::pos,
        PacketCodecs.FLOAT, ManaPayload::mana,
        ManaPayload::new);

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
