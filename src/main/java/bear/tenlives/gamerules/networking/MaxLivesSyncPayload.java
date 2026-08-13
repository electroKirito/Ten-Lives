package bear.tenlives.gamerules.networking;

import bear.tenlives.TenLives;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record MaxLivesSyncPayload(int value) implements CustomPayload {
    public static final Id<MaxLivesSyncPayload> ID = new Id<>(Identifier.of(TenLives.MOD_ID, "max_lives_sync"));
    public static final PacketCodec<RegistryByteBuf, MaxLivesSyncPayload> CODEC = PacketCodec.tuple(
            PacketCodecs.INTEGER, MaxLivesSyncPayload::value, MaxLivesSyncPayload::new
    );

    @Override
    public Id<? extends CustomPayload> getId() { return ID; }

    public static void sendToAll(net.minecraft.server.MinecraftServer server, int newValue) {
        server.getPlayerManager().getPlayerList().forEach(player -> 
            ServerPlayNetworking.send(player, new MaxLivesSyncPayload(newValue))
        );
    }
}