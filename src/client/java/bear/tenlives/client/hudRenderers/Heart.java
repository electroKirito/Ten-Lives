package bear.tenlives.client.hudRenderers;

import bear.tenlives.TenLives;
import bear.tenlives.TenLivesComponents;
import bear.tenlives.componetns.PlayerTenLivesComponent;
import bear.tenlives.gamerules.TenLivesGamerules;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.util.Identifier;

public class Heart implements HudRenderCallback {

    private static final Identifier HARDCORE_HEART = Identifier.of(TenLives.MOD_ID,"hud/hardcore_full_lives");

    @Override
    public void onHudRender(DrawContext drawContext, RenderTickCounter tickCounter) {
        int screenWidth = drawContext.getScaledWindowWidth();
        int screenHeight = drawContext.getScaledWindowHeight();

        int heartWidth = 19;
        int heartHeight = 19;

        int x = (screenWidth / 2) - (heartWidth / 2);
        int y = screenHeight - 54;

        drawContext.drawGuiTexture(HARDCORE_HEART, x, y, heartWidth, heartHeight);

        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.world == null) return;
        PlayerTenLivesComponent component = TenLivesComponents.LIVES.get(client.player);
        String text = String.valueOf(TenLivesGamerules.clientMaxLivesValue - component.getLives());
        var textRenderer = client.textRenderer;

        int textWidth = textRenderer.getWidth(text);
        int textHeight = 8;

        int textX = x + (heartWidth / 2) - (textWidth / 2) + 1;
        int textY = y + (heartHeight / 2) - (textHeight / 2);
        int color = 0xFFFFFFFF;

        drawContext.drawText(textRenderer, text, textX, textY, color, false);
    }
}
