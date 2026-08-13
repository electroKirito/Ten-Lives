package bear.tenlives;

import bear.tenlives.gamerules.TenLivesGamerules;
import bear.tenlives.gamerules.networking.MaxLivesSyncPayload;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.util.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TenLives implements ModInitializer {
	public static final String MOD_ID = "tenlives";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		TenLivesGamerules.init();
		PayloadTypeRegistry.playC2S().register(MaxLivesSyncPayload.ID, MaxLivesSyncPayload.CODEC);
		PayloadTypeRegistry.playS2C().register(MaxLivesSyncPayload.ID, MaxLivesSyncPayload.CODEC);


		ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
			int currentRuleValue = server.getGameRules().getInt(TenLivesGamerules.MAX_LIVES_GAME_RULE);
			ServerPlayNetworking.send(handler.getPlayer(), new MaxLivesSyncPayload(currentRuleValue));
		});
	}

	public static Identifier id(String path) {
		return Identifier.of(MOD_ID, path);
	}
}
