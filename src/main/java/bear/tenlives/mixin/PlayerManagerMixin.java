package bear.tenlives.mixin;

import bear.tenlives.TenLivesComponents;
import bear.tenlives.componetns.PlayerTenLivesComponent;
import net.minecraft.entity.Entity;
import net.minecraft.server.PlayerManager;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.world.GameMode;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerManager.class)
public class PlayerManagerMixin {

    @Inject(
            method = "respawnPlayer",
            at = @At("HEAD")
    )
    private void onRespawn(ServerPlayerEntity player, boolean alive, Entity.RemovalReason removalReason, CallbackInfoReturnable<ServerPlayerEntity> cir) {
        PlayerTenLivesComponent component = TenLivesComponents.LIVES.get(player);
        if (component.hasLives(player.getWorld())) return;
        player.changeGameMode(GameMode.SPECTATOR);
    }

}
