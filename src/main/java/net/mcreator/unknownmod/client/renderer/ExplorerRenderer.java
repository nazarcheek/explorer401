package net.mcreator.unknownmod.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.HumanoidModel;

import net.mcreator.unknownmod.entity.ExplorerEntity;

public class ExplorerRenderer extends HumanoidMobRenderer<ExplorerEntity, HumanoidModel<ExplorerEntity>> {
	public ExplorerRenderer(EntityRendererProvider.Context context) {
		super(context, new HumanoidModel<ExplorerEntity>(context.bakeLayer(ModelLayers.PLAYER)), 0.5f);
		this.addLayer(new HumanoidArmorLayer(this, new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER_INNER_ARMOR)), new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER_OUTER_ARMOR)), context.getModelManager()));
	}

	@Override
	public ResourceLocation getTextureLocation(ExplorerEntity entity) {
		return new ResourceLocation("unknown_mod:textures/entities/texture.png");
	}
}