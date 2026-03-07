package italianchef123.spellbound.entities.client;

import italianchef123.spellbound.Spellbound;
import italianchef123.spellbound.entities.custom.ArcaneBulwarkEntity;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;

public class ArcaneBulwarkRenderer extends MobEntityRenderer<ArcaneBulwarkEntity, ArcaneBulwarkModel<ArcaneBulwarkEntity>> {
    private static final Identifier TEXTURE = new Identifier(Spellbound.MOD_ID, "textures/entity/arcane_bulwark.png");

    public ArcaneBulwarkRenderer(EntityRendererFactory.Context context) {
        super(context, new ArcaneBulwarkModel<>(context.getPart(ModModelLayers.ARCANE_BULWARK)), 0.0f);
    }

    @Override
    public Identifier getTexture(ArcaneBulwarkEntity entity) {
        return TEXTURE;
    }

    @Override
    protected @Nullable RenderLayer getRenderLayer(ArcaneBulwarkEntity entity, boolean showBody, boolean translucent, boolean showOutline) {
        return RenderLayer.getEntityTranslucent(TEXTURE);
    }

    @Override
    public void render(ArcaneBulwarkEntity entity, float yaw, float tickDelta, MatrixStack matrices,
                       VertexConsumerProvider vertexConsumers, int light) {

        matrices.push();

        matrices.translate(0.0, 1.5, 0.0);

        matrices.multiply(new Quaternionf().rotateX((float) Math.toRadians(180)));

        matrices.multiply(new Quaternionf().rotateY((float) Math.toRadians(entity.getYaw())));

        VertexConsumer vertexConsumer = vertexConsumers.getBuffer(RenderLayer.getEntityTranslucent(TEXTURE));

        this.model.render(matrices, vertexConsumer, light, OverlayTexture.DEFAULT_UV,
            1f, 1f, 1f, 0.5f);

        matrices.pop();
    }
}
