package bear.tenlives;

import bear.tenlives.componetns.PlayerTenLivesComponent;
import bear.tenlives.componetns.PlayerTenLivesComponentManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import org.ladysnake.cca.api.v3.component.ComponentKey;
import org.ladysnake.cca.api.v3.component.ComponentRegistryV3;
import org.ladysnake.cca.api.v3.entity.EntityComponentFactoryRegistry;
import org.ladysnake.cca.api.v3.entity.EntityComponentInitializer;
import org.ladysnake.cca.api.v3.entity.RespawnCopyStrategy;

public class TenLivesComponents implements EntityComponentInitializer {
    public static final ComponentKey<PlayerTenLivesComponent> LIVES =
            ComponentRegistryV3.INSTANCE.getOrCreate(
                    Identifier.of(TenLives.MOD_ID, "lives"),
                    PlayerTenLivesComponent.class
            );

    @Override
    public void registerEntityComponentFactories(EntityComponentFactoryRegistry registry) {
        registry.registerForPlayers(
                LIVES,
                player -> new PlayerTenLivesComponentManager(player),
                RespawnCopyStrategy.ALWAYS_COPY
        );
    }
}
