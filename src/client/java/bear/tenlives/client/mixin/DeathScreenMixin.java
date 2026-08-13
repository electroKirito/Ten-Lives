package bear.tenlives.client.mixin;

import bear.tenlives.TenLivesComponents;
import bear.tenlives.componetns.PlayerTenLivesComponent;
import bear.tenlives.gamerules.TenLivesGamerules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.DeathScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DeathScreen.class)
public class DeathScreenMixin {

    @Shadow
    @Final
    @Mutable
    private boolean isHardcore; // Меняем поле hardcore

    @Inject(method = "init", at = @At("HEAD"))
    private void modifyHardcoreBeforeWidgets(CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.player;

        if (player == null) this.isHardcore = true;

        PlayerTenLivesComponent component = TenLivesComponents.LIVES.get(player);
        boolean isStillCanPlayer = component.hasLives(player.getWorld());
        isHardcore = !isStillCanPlayer;
    }
}
