package bear.tenlives.componetns;

import net.minecraft.world.World;
import org.ladysnake.cca.api.v3.component.Component;

public interface PlayerTenLivesComponent extends Component {
    int getLives();
    void setLives(int lives);
    void death(World world);
    boolean hasLives(World world);
}
