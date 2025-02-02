package italianchef123.spellbound;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;

public class TestRenderer {
    public void initialise() {
        System.out.println("Rendering HUD");
        HudRenderCallback.EVENT.register(((drawContext, tickDeltaManager) -> render(drawContext)));
    }

    public void render(DrawContext drawContext) {
        Identifier texture = new Identifier("spellbound", "mana_bar.png");
        MinecraftClient client = MinecraftClient.getInstance();
        int height = client.getWindow().getScaledHeight();

        drawContext.drawTexture(texture, 0, height - 64, 0, 0, 17, 64, 17, 64);
    }
}
