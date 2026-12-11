package net.mcreator.omnichef.client.renderer;

import net.minecraft.world.level.Level;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.Minecraft;

import net.mcreator.omnichef.procedures.ClientShowHatCapProcedure;
import net.mcreator.omnichef.procedures.ClientShowCowboyHatProcedure;
import net.mcreator.omnichef.entity.ClientEntity;
import net.mcreator.omnichef.client.model.animations.ModelClientBaseAnimation;
import net.mcreator.omnichef.client.model.animations.ClientNewAnimation;
import net.mcreator.omnichef.client.model.ModelClientHatCap;
import net.mcreator.omnichef.client.model.ModelClientCowboyHat;
import net.mcreator.omnichef.client.model.ModelClientBase;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

public class ClientRenderer extends MobRenderer<ClientEntity, ModelClientBase<ClientEntity>> {
	private final ResourceLocation entityTexture = ResourceLocation.parse("omnichef:textures/entities/textureclient01.png");

	public ClientRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(ModelClientBase.LAYER_LOCATION)), 0.5f);
		this.addLayer(new RenderLayer<ClientEntity, ModelClientBase<ClientEntity>>(this) {
			final ResourceLocation LAYER_TEXTURE = ResourceLocation.parse("omnichef:textures/entities/texturehatcowboy.png");
			final EntityModel LAYER_MODEL = new ModelClientCowboyHat(Minecraft.getInstance().getEntityModels().bakeLayer(ModelClientCowboyHat.LAYER_LOCATION));

			@Override
			public void render(PoseStack poseStack, MultiBufferSource bufferSource, int light, ClientEntity entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
				Level world = entity.level();
				double x = entity.getX();
				double y = entity.getY();
				double z = entity.getZ();
				if (ClientShowCowboyHatProcedure.execute(entity)) {
					VertexConsumer vertexConsumer = bufferSource.getBuffer(RenderType.entityCutoutNoCull(LAYER_TEXTURE));
					this.getParentModel().copyPropertiesTo(LAYER_MODEL);
					LAYER_MODEL.prepareMobModel(entity, limbSwing, limbSwingAmount, partialTicks);
					LAYER_MODEL.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
					LAYER_MODEL.renderToBuffer(poseStack, vertexConsumer, light, LivingEntityRenderer.getOverlayCoords(entity, 0));
				}
			}
		});
		this.addLayer(new RenderLayer<ClientEntity, ModelClientBase<ClientEntity>>(this) {
			final ResourceLocation LAYER_TEXTURE = ResourceLocation.parse("omnichef:textures/entities/texturehatcap.png");
			final EntityModel LAYER_MODEL = new ModelClientHatCap(Minecraft.getInstance().getEntityModels().bakeLayer(ModelClientHatCap.LAYER_LOCATION));

			@Override
			public void render(PoseStack poseStack, MultiBufferSource bufferSource, int light, ClientEntity entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
				Level world = entity.level();
				double x = entity.getX();
				double y = entity.getY();
				double z = entity.getZ();
				if (ClientShowHatCapProcedure.execute(entity)) {
					VertexConsumer vertexConsumer = bufferSource.getBuffer(RenderType.entityCutoutNoCull(LAYER_TEXTURE));
					this.getParentModel().copyPropertiesTo(LAYER_MODEL);
					LAYER_MODEL.prepareMobModel(entity, limbSwing, limbSwingAmount, partialTicks);
					LAYER_MODEL.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
					LAYER_MODEL.renderToBuffer(poseStack, vertexConsumer, light, LivingEntityRenderer.getOverlayCoords(entity, 0));
				}
			}
		});
	}

	@Override
	public ResourceLocation getTextureLocation(ClientEntity entity) {
		if (entity.getTexture() != "textureclient01")
			return ResourceLocation.parse("omnichef:textures/entities/" + entity.getTexture() + ".png");
		return entityTexture;
	}

	private static final class AnimatedModel extends ModelClientBase<ClientEntity> {
		private final ModelPart root;
		private final HierarchicalModel animator = new HierarchicalModel<ClientEntity>() {
			@Override
			public ModelPart root() {
				return root;
			}

			@Override
			public void setupAnim(ClientEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
				this.root().getAllParts().forEach(ModelPart::resetPose);
				this.animate(entity.animationState0, ClientNewAnimation.Walk, ageInTicks, 1f);
				this.animate(entity.animationState1, ClientNewAnimation.Sit, ageInTicks, 1.5f);
				this.animate(entity.animationState2, ClientNewAnimation.Idle, ageInTicks, 1f);
				this.animate(entity.animationState3, ModelClientBaseAnimation.Eat, ageInTicks, 1f);
			}
		};

		public AnimatedModel(ModelPart root) {
			super(root);
			this.root = root;
		}

		@Override
		public void setupAnim(ClientEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
			animator.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
			super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		}
	}
}