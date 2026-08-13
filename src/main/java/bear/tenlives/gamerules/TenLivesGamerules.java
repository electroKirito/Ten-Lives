package bear.tenlives.gamerules;

import bear.tenlives.gamerules.networking.MaxLivesSyncPayload;
import net.fabricmc.fabric.api.gamerule.v1.GameRuleFactory;
import net.fabricmc.fabric.api.gamerule.v1.GameRuleRegistry;
import net.minecraft.world.GameRules;

public class TenLivesGamerules {

    public static int clientMaxLivesValue = 10;

    public static final GameRules.Key<GameRules.IntRule> MAX_LIVES_GAME_RULE =
            GameRuleRegistry.register("maxLives", GameRules.Category.MISC,
                    GameRuleFactory.createIntRule(10, 1, 999, (server, rule) -> {
                        MaxLivesSyncPayload.sendToAll(server, rule.get());
                    })
            );

    public static void init() {
        // EMPTY
    }

}
