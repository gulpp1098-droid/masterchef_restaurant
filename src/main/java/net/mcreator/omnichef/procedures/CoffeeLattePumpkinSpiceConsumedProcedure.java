package net.mcreator.omnichef.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;

import net.mcreator.omnichef.init.OmnichefModMobEffects;

public class CoffeeLattePumpkinSpiceConsumedProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(new MobEffectInstance(OmnichefModMobEffects.CAFFEINATED, 1800, 1, false, true));
	}
}