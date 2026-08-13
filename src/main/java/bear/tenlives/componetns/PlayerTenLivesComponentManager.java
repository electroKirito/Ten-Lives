package bear.tenlives.componetns;

import bear.tenlives.TenLivesComponents;
import bear.tenlives.gamerules.TenLivesGamerules;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.world.World;
import org.ladysnake.cca.api.v3.component.sync.AutoSyncedComponent;

public class PlayerTenLivesComponentManager implements PlayerTenLivesComponent, AutoSyncedComponent {

    private int lives = 0;
    private final PlayerEntity player;

    public PlayerTenLivesComponentManager(PlayerEntity player) {
        this.player = player;
    }

    @Override
    public int getLives() {
        return lives;
    }

    @Override
    public void setLives(int lives) {
        this.lives = lives;
        TenLivesComponents.LIVES.sync(player);

    }

    @Override
    public void death(World world) {
        setLives(lives + 1);
    }

    @Override
    public boolean hasLives(World world) {
        int maxLives = world.isClient()
                ? TenLivesGamerules.clientMaxLivesValue
                : world.getGameRules().getInt(TenLivesGamerules.MAX_LIVES_GAME_RULE);

        return maxLives - lives > 0;
    }

    @Override
    public void readFromNbt(NbtCompound tag, RegistryWrapper.WrapperLookup registryLookup) {
        lives = tag.getInt("HardLives");
    }

    @Override
    public void writeToNbt(NbtCompound tag, RegistryWrapper.WrapperLookup registryLookup) {
        tag.putInt("HardLives", lives);
    }
}
