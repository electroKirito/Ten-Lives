package bear.tenlives.client;

import bear.tenlives.client.hudRenderers.Heart;
import bear.tenlives.gamerules.TenLivesGamerules;
import bear.tenlives.gamerules.networking.MaxLivesSyncPayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;

public class TenLivesClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ClientPlayNetworking.registerGlobalReceiver(MaxLivesSyncPayload.ID, (payload, context) -> {
			context.client().execute(() -> TenLivesGamerules.clientMaxLivesValue = payload.value());
		});
		HudRenderCallback.EVENT.register(new Heart());
	}
}