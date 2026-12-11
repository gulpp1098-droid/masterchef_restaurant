package net.mcreator.omnichef.init;

import org.joml.Vector3f;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.entity.Entity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.animation.KeyframeAnimations;
import net.minecraft.client.Minecraft;

import net.mcreator.omnichef.procedures.ClientAnimationWalkProcedure;
import net.mcreator.omnichef.procedures.ClientAnimationSitProcedure;
import net.mcreator.omnichef.procedures.ClientAnimationIdleProcedure;
import net.mcreator.omnichef.procedures.ClientAnimationEatProcedure;
import net.mcreator.omnichef.client.model.animations.ModelClientBaseAnimation;
import net.mcreator.omnichef.client.model.animations.ClientNewAnimation;
import net.mcreator.omnichef.client.model.ModelClientNormal;

import java.util.WeakHashMap;
import java.util.NoSuchElementException;
import java.util.Map;
import java.util.HashMap;

@EventBusSubscriber(Dist.CLIENT)
public class OmnichefModAnimatedModels {
	public static EntityModel MODEL_CLIENT_NORMAL;
	private static final Vector3f ANIMATION_VECTOR_CACHE = new Vector3f();

	@SubscribeEvent
	public static void initModels(EntityRenderersEvent.AddLayers event) {
		MODEL_CLIENT_NORMAL = createModelClientNormal();
	}

	private static EntityModel createModelClientNormal() {
		ModelPart root = Minecraft.getInstance().getEntityModels().bakeLayer(ModelClientNormal.LAYER_LOCATION);
		class AnimatableModelClientNormal extends ModelClientNormal implements Animatable {
			AnimatableModelClientNormal() {
				super(root);
			}

			private final HierarchicalModel<Entity> animator = new HierarchicalModel<Entity>() {
				private final Map<Entity, Map<Integer, Long>> animationStartTimes = new WeakHashMap<>();

				@Override
				public ModelPart root() {
					return root;
				}

				@Override
				public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
					this.root().getAllParts().forEach(ModelPart::resetPose);
					long time = (long) (ageInTicks * 50.0F);
					Map<Integer, Long> entityStartTimes = animationStartTimes.computeIfAbsent(entity, e -> new HashMap<>());
					if (ClientAnimationIdleProcedure.execute(entity)) {
						long startTime0 = entityStartTimes.computeIfAbsent(0, k -> time);
						KeyframeAnimations.animate(this, ClientNewAnimation.Idle, time - startTime0, 1f, ANIMATION_VECTOR_CACHE);
					} else {
						entityStartTimes.remove(0);
					}
					if (ClientAnimationSitProcedure.execute(entity)) {
						long startTime1 = entityStartTimes.computeIfAbsent(1, k -> time);
						KeyframeAnimations.animate(this, ClientNewAnimation.Sit, time - startTime1, 1.5f, ANIMATION_VECTOR_CACHE);
					} else {
						entityStartTimes.remove(1);
					}
					if (ClientAnimationWalkProcedure.execute(entity)) {
						long startTime2 = entityStartTimes.computeIfAbsent(2, k -> time);
						KeyframeAnimations.animate(this, ClientNewAnimation.Walk, time - startTime2, 1f, ANIMATION_VECTOR_CACHE);
					} else {
						entityStartTimes.remove(2);
					}
					if (ClientAnimationEatProcedure.execute(entity)) {
						long startTime3 = entityStartTimes.computeIfAbsent(3, k -> time);
						KeyframeAnimations.animate(this, ModelClientBaseAnimation.Eat, time - startTime3, 1f, ANIMATION_VECTOR_CACHE);
					} else {
						entityStartTimes.remove(3);
					}
				}
			};

			@Override
			public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
				animator.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
				super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
			}

			@Override
			public ModelPart getRoot() {
				return root;
			}
		}
		return new AnimatableModelClientNormal();
	}

	public static interface Animatable {
		ModelPart getRoot();

		default void applyPlayerRotations(PlayerModel playerModel) {
			ModelPart root = getRoot();
			Map<String, ModelPart> playerParts = Map.of("head", playerModel.head, "body", playerModel.body, "right_arm", playerModel.rightArm, "left_arm", playerModel.leftArm, "right_leg", playerModel.rightLeg, "left_leg", playerModel.leftLeg);
			playerParts.forEach((name, playerPart) -> {
				try {
					ModelPart myPart = root.getChild(name);
					myPart.copyFrom(playerPart);
				} catch (NoSuchElementException ignored) {
					// this model simply doesn't have a part by that name
				}
			});
		}
	}
}