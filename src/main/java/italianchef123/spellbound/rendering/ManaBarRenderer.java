package italianchef123.spellbound.rendering;

import com.mojang.blaze3d.systems.RenderSystem;
import italianchef123.spellbound.Items.Wand;
import italianchef123.spellbound.Server.ManaManager;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.*;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;

public class ManaBarRenderer {

    public void initialise() {
        System.out.println("Rendering HUD");
        // ClientTickEvents.END_CLIENT_TICK.register(minecraftClient -> manaBarRenderer.setMana((float) ( manaBarRenderer.getMana() + 0.05)));
        HudRenderCallback.EVENT.register((drawContext, tickDeltaManager)-> render(drawContext));

    }

    public void render(DrawContext drawContext) {
        Identifier texture = new Identifier("spellbound", "mana_bar_flipped.png");
        MinecraftClient client = MinecraftClient.getInstance();
        int width = client.getWindow().getScaledWidth();
        int height = client.getWindow().getScaledHeight();

        float mana = ManaManager.getMana(client.player);
        float maxMana = 100.0f;
        float manaFraction = (maxMana - mana) / maxMana;
        float manaBarHeight = manaFraction * 54;

        Matrix4f transformationMatrix = drawContext.getMatrices().peek().getPositionMatrix();
        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder buffer = tessellator.getBuffer();

        assert client.player != null;
        if (client.player.getMainHandStack().getItem() instanceof Wand || ManaManager.getMana(client.player) < 100) {
            buffer.begin(VertexFormat.DrawMode.TRIANGLE_STRIP, VertexFormats.POSITION_COLOR);

            buffer.vertex(transformationMatrix, width - 14, height - 5, 0).color(0xFF2834B0).next();
            buffer.vertex(transformationMatrix, width - 3, height - 5, 0).color(0xFF2834B0).next();
            buffer.vertex(transformationMatrix, width - 14, height - 59 + manaBarHeight, 0).color(0xFF4287F5).next();
            buffer.vertex(transformationMatrix, width - 3, height - 59 + manaBarHeight, 0).color(0xFF4287F5).next();

            RenderSystem.setShader(GameRenderer::getPositionColorProgram);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

            tessellator.draw();

            drawContext.drawTexture(texture, width - 17, height - 64, 0, 0, 17, 64, 17, 64);
        }
    }
}
