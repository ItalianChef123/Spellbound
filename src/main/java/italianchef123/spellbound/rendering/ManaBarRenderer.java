package italianchef123.spellbound.rendering;

import com.mojang.blaze3d.vertex.VertexFormat;
import italianchef123.spellbound.Items.Wand;
import italianchef123.spellbound.Server.ManaManager;
import italianchef123.spellbound.Spellbound;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.*;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;

public class ManaBarRenderer {

    public void initialise() {
        System.out.println("Rendering HUD");
    }

    public static void render(DrawContext drawContext, RenderTickCounter tickCounter) {
        Identifier texture = Identifier.of(Spellbound.MOD_ID, "mana_bar_flipped.png");
        MinecraftClient client = MinecraftClient.getInstance();
        int width = client.getWindow().getScaledWidth();
        int height = client.getWindow().getScaledHeight();

        float mana = ManaManager.getMana(client.player);
        float maxMana = 100.0f;
        float manaFraction = (maxMana - mana) / maxMana;
        float manaBarHeight = manaFraction * 54;

        Matrix4f transformationMatrix = drawContext.getMatrices().peek().getPositionMatrix();
        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder buffer = tessellator.begin(VertexFormat.DrawMode.TRIANGLE_STRIP, VertexFormats.POSITION_COLOR);

        assert client.player != null;
        if (client.player.getMainHandStack().getItem() instanceof Wand || ManaManager.getMana(client.player) < 100) {
            /*
            buffer.vertex(transformationMatrix, width - 14, height - 5, 0).color(0xFF2834B0);
            buffer.vertex(transformationMatrix, width - 3, height - 5, 0).color(0xFF2834B0);
            buffer.vertex(transformationMatrix, width - 14, height - 59 + manaBarHeight, 0).color(0xFF4287F5);
            buffer.vertex(transformationMatrix, width - 3, height - 59 + manaBarHeight, 0).color(0xFF4287F5);


            RenderSystem.setShader
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

            BufferRenderer.drawWithGlobalProgram(buffer.end());
            */

            drawContext.fillGradient(width - 3, height - 5 , width - 14, (int) (height - 59 + manaBarHeight), 0xFF2834B0, 0xFF4287F5);

            drawContext.drawTexture(RenderLayer::getGuiTextured, texture, width - 17, height - 64, 0, 0, 17, 64, 17, 64);

        }
    }
}
