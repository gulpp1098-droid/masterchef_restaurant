package net.mcreator.omnichef.procedures;

import net.minecraft.world.entity.Entity;

public class WellFedOnEffectActiveTickProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		Entity entityPlayer = null;
		entityPlayer = entity;
		if (entity instanceof net.minecraft.world.entity.player.Player player && !player.level().isClientSide() && !player.isCreative() && !player.isSpectator()) {
			var effect = player.getEffect(net.mcreator.omnichef.init.OmnichefModMobEffects.WELL_FED);
			if (effect != null) {
				var foodData = player.getFoodData();
				var data = player.getPersistentData();
				float current = foodData.getExhaustionLevel();
				if (data.contains("WellFedLastTick") && data.getInt("WellFedLastTick") == player.tickCount - 1) {
					float previous = data.getFloat("WellFedLastExhaustion");
					float increase = current - previous;
					if (increase > 0) {
						float reduction = Math.min(0.5F, 0.25F * (effect.getAmplifier() + 1));
						current = Math.max(0, current - increase * reduction);
						foodData.setExhaustion(current);
					}
				}
				data.putFloat("WellFedLastExhaustion", current);
				data.putInt("WellFedLastTick", player.tickCount);
			}
		}
	}
}