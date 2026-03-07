package italianchef123.spellbound.entities.client;

import italianchef123.spellbound.entities.custom.ArcaneBulwarkEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.client.util.math.MatrixStack;

public class ArcaneBulwarkModel<T extends ArcaneBulwarkEntity> extends SinglePartEntityModel<T> {
	private final ModelPart bb_main;

	public ArcaneBulwarkModel(ModelPart root) {
		this.bb_main = root.getChild("bb_main");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData bb_main = modelPartData.addChild("bb_main", ModelPartBuilder.create().uv(0, 0).cuboid(-8.0F, -36.0F, 0.0F, 16.0F, 36.0F, 0.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 24.0F, 0.0F));

		ModelPartData cube_r1 = bb_main.addChild("cube_r1", ModelPartBuilder.create().uv(0, 36).cuboid(-16.0F, -18.0F, 0.0F, 16.0F, 36.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(-8.0F, -18.0F, 0.0F, 0.0F, 0.5236F, 0.0F));

		ModelPartData cube_r2 = bb_main.addChild("cube_r2", ModelPartBuilder.create().uv(32, 0).cuboid(0.0F, -18.0F, 0.0F, 16.0F, 36.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(8.0F, -18.0F, 0.0F, 0.0F, -0.5236F, 0.0F));
		return TexturedModelData.of(modelData, 128, 128);
	}

	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		bb_main.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}

	@Override
	public ModelPart getPart() {
		return bb_main;
	}

	@Override
	public void setAngles(T entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {

	}
}