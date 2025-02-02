package italianchef123.spellbound;

import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Drawable;
import net.minecraft.client.render.*;
import org.joml.Matrix4f;

public class TestRenderer {
    public void initialise() {
        System.out.println("Rendering HUD");
        HudRenderCallback.EVENT.register(((drawContext, tickDeltaManager) -> {
            render(drawContext);
        }));
    }

    public void render(DrawContext drawContext) {
        MinecraftClient client = MinecraftClient.getInstance();
        int width = client.getWindow().getScaledWidth();
        int height = client.getWindow().getScaledHeight();
        Matrix4f transformationMatrix = drawContext.getMatrices().peek().getPositionMatrix();
        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder buffer = tessellator.getBuffer();

        buffer.begin(VertexFormat.DrawMode.TRIANGLE_STRIP, VertexFormats.POSITION_COLOR);

        // left beam
        buffer.vertex(transformationMatrix, 5, height*((float) 94/96), 5).color(0xFF939393).next();
        buffer.vertex(transformationMatrix, 6, height*((float) 94/96), 5).color(0xFF939393).next();
        buffer.vertex(transformationMatrix, 5, height*((float) 4/6), 5).color(0xFF939393).next();
        buffer.vertex(transformationMatrix, 6, height*((float) 4/6), 5).color(0xFF939393).next();

        RenderSystem.setShader(GameRenderer::getPositionColorProgram);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

        tessellator.draw();
        //right beam
        buffer.begin(VertexFormat.DrawMode.TRIANGLE_STRIP, VertexFormats.POSITION_COLOR);

        buffer.vertex(transformationMatrix, 14, height*((float) 94/96), 5).color(0xFF939393).next();
        buffer.vertex(transformationMatrix, 15, height*((float) 94/96), 5).color(0xFF939393).next();
        buffer.vertex(transformationMatrix, 14, height*((float) 4/6), 5).color(0xFF939393).next();
        buffer.vertex(transformationMatrix, 15, height*((float) 4/6), 5).color(0xFF939393).next();

        RenderSystem.setShader(GameRenderer::getPositionColorProgram);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

        tessellator.draw();
        //bottom beam
        buffer.begin(VertexFormat.DrawMode.TRIANGLE_STRIP, VertexFormats.POSITION_COLOR);

        buffer.vertex(transformationMatrix, 5, height*((float) 94/96), 5).color(0xFF939393).next();
        buffer.vertex(transformationMatrix, 15, height*((float) 94/96), 5).color(0xFF939393).next();
        buffer.vertex(transformationMatrix, 5, height*((float) 187/192), 5).color(0xFF939393).next();
        buffer.vertex(transformationMatrix, 15, height*((float) 187/192), 5).color(0xFF939393).next();

        RenderSystem.setShader(GameRenderer::getPositionColorProgram);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

        tessellator.draw();
        //top beam
        buffer.begin(VertexFormat.DrawMode.TRIANGLE_STRIP, VertexFormats.POSITION_COLOR);

        buffer.vertex(transformationMatrix, 5, height*((float) 4/6), 5).color(0xFF939393).next();
        buffer.vertex(transformationMatrix, 15, height*((float) 4/6), 5).color(0xFF939393).next();
        buffer.vertex(transformationMatrix, 5, height*((float) 127/192), 5).color(0xFF939393).next();
        buffer.vertex(transformationMatrix, 15, height*((float) 127/192), 5).color(0xFF939393).next();

        RenderSystem.setShader(GameRenderer::getPositionColorProgram);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

        tessellator.draw();
    }
}
