package italianchef123.spellbound.rendering;

import com.mojang.blaze3d.systems.RenderSystem;
import italianchef123.spellbound.Spells.ChainLightning;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.render.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

import java.util.HashMap;
import java.util.Map;

public class LightningBoltRenderer {
    public static void init() {
        WorldRenderEvents.END.register(context -> {
            Map<Map<Integer, Integer>, Integer> copyOfConductingEntityPairs;

            synchronized (ChainLightning.conductingEntityPairs) {
                copyOfConductingEntityPairs =
                    new HashMap<>(ChainLightning.conductingEntityPairs);
            }

            for (Map<Integer, Integer> entities : copyOfConductingEntityPairs.keySet()) {
                int entity1ID = 0;
                int entity2ID = 0;

                for (int entity1ID1 : entities.keySet()) {
                    entity1ID = entity1ID1;
                    entity2ID = entities.get(entity1ID);
                }

                Entity entity1 = context.world().getEntityById(entity1ID);
                Entity entity2 = context.world().getEntityById(entity2ID);

                if (!(entity1 == null) && !(entity2 == null)) {
                    Vec3d entity1CentrePos = entity1.getBoundingBox().getCenter();
                    Vec3d entity2CentrePos = entity2.getBoundingBox().getCenter();
                    drawLightningBolt(context, entity1CentrePos, entity2CentrePos);
                }
            }
        });
    }

    private static void drawRectangle(WorldRenderContext context, Vec3d c1, Vec3d c2, Vec3d c3, Vec3d c4, int red, int green, int blue, float alpha) {
        float normalisedRed = (float) red /255;
        float normalisedGreen = (float) green /255;
        float normalisedBlue = (float) blue /255;

        MatrixStack matrices = context.matrixStack();
        Vec3d camera = context.camera().getPos();

        double c1x = c1.x - camera.x;
        double c1y = c1.y - camera.y;
        double c1z = c1.z - camera.z;

        double c2x = c2.x - camera.x;
        double c2y = c2.y - camera.y;
        double c2z = c2.z - camera.z;

        double c3x = c3.x - camera.x;
        double c3y = c3.y - camera.y;
        double c3z = c3.z - camera.z;

        double c4x = c4.x - camera.x;
        double c4y = c4.y - camera.y;
        double c4z = c4.z - camera.z;

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShader(GameRenderer::getPositionColorProgram);

        BufferBuilder buffer = Tessellator.getInstance().getBuffer();

        buffer.begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_COLOR);

        Matrix4f matrix = matrices.peek().getPositionMatrix();

        buffer.vertex(matrix, (float)c1x, (float)c1y, (float)c1z)
            .color(normalisedRed, normalisedGreen, normalisedBlue, alpha)
            .next();

        buffer.vertex(matrix, (float)c2x, (float)c2y, (float)c2z)
            .color(normalisedRed, normalisedGreen, normalisedBlue, alpha)
            .next();

        buffer.vertex(matrix, (float)c3x, (float)c3y, (float)c3z)
            .color(normalisedRed, normalisedGreen, normalisedBlue, alpha)
            .next();

        buffer.vertex(matrix, (float)c4x, (float)c4y, (float)c4z)
            .color(normalisedRed, normalisedGreen, normalisedBlue, alpha)
            .next();

        BufferRenderer.drawWithGlobalProgram(buffer.end());

        buffer.begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_COLOR);

        matrix = matrices.peek().getPositionMatrix();

        buffer.vertex(matrix, (float)c4x, (float)c4y, (float)c4z)
            .color(normalisedRed, normalisedGreen, normalisedBlue, alpha)
            .next();

        buffer.vertex(matrix, (float)c3x, (float)c3y, (float)c3z)
            .color(normalisedRed, normalisedGreen, normalisedBlue, alpha)
            .next();

        buffer.vertex(matrix, (float)c2x, (float)c2y, (float)c2z)
            .color(normalisedRed, normalisedGreen, normalisedBlue, alpha)
            .next();

        buffer.vertex(matrix, (float)c1x, (float)c1y, (float)c1z)
            .color(normalisedRed, normalisedGreen, normalisedBlue, alpha)
            .next();

        BufferRenderer.drawWithGlobalProgram(buffer.end());
    }

    private static void drawCuboid(WorldRenderContext context, Vec3d start, Vec3d end, float scale, int red, int green, int blue, float alpha) {
        double xdifference = start.x - end.x;
        double ydifference = start.y - end.y;
        double zdifference = start.z - end.z;

        double perpendicularxdifference = -1 / xdifference;
        double perpendicularydifference = -1 / ydifference;
        double perpendicularzdifference = -1 / zdifference;

        double overallgradient = Math.sqrt(Math.pow(perpendicularxdifference, 2) + Math.pow(perpendicularydifference, 2) + Math.pow(perpendicularzdifference, 2));

        double normalisedperpendicularxdifference = perpendicularxdifference / overallgradient;
        double normalisedperpendicularydifference = perpendicularydifference / overallgradient;
        double normalisedperpendicularzdifference = perpendicularzdifference / overallgradient;

        Vec3d c = new Vec3d(start.x, start.y, start.z);
        Vec3d c1 = c.add(0, scale, scale);
        Vec3d c2 = c.add(0, scale, -scale);
        Vec3d c3 = c.add(0, -scale, scale);
        Vec3d c4 = c.add(0, -scale, -scale);
        c1 = c1.add(scale * normalisedperpendicularxdifference, scale * normalisedperpendicularydifference, scale * normalisedperpendicularzdifference);
        c2 = c2.add(scale * normalisedperpendicularxdifference, scale * normalisedperpendicularydifference, scale * normalisedperpendicularzdifference);

        Vec3d ec = new Vec3d(end.x, end.y, end.z);
        Vec3d c5 = ec.add(0, scale, scale);
        Vec3d c6 = ec.add(0, scale, -scale);
        Vec3d c7 = ec.add(0, -scale, scale);
        Vec3d c8 = ec.add(0, -scale, -scale);
        c5 = c5.subtract(scale * normalisedperpendicularxdifference, scale * normalisedperpendicularydifference, scale * normalisedperpendicularzdifference);
        c6 = c6.subtract(scale * normalisedperpendicularxdifference, scale * normalisedperpendicularydifference, scale * normalisedperpendicularzdifference);

        drawRectangle(context, c1, c2, c3, c4, red, green, blue, alpha);
        drawRectangle(context, c1, c2, c5, c6, red, green, blue, alpha);
        drawRectangle(context, c1, c3, c5, c7, red, green, blue, alpha);
        drawRectangle(context, c2, c4, c6, c8, red, green, blue, alpha);
        drawRectangle(context, c3, c4, c7, c8, red, green, blue, alpha);
        drawRectangle(context, c5, c6, c7, c8, red, green, blue, alpha);
    }

    private static void drawLightningBolt(WorldRenderContext context, Vec3d start, Vec3d end) {
        drawCuboid(context, start, end, 0.01f, 255, 255, 255, 1f);
    }
}
