package net.mcreator.omnichef.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

import net.mcreator.omnichef.procedures.WellFedOnEffectActiveTickProcedure;

public class WellFedMobEffect extends MobEffect {
	public WellFedMobEffect() {
		super(MobEffectCategory.BENEFICIAL, -256);
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return true;
	}

	@Override
	public boolean applyEffectTick(LivingEntity entity, int amplifier) {
		WellFedOnEffectActiveTickProcedure.execute(entity);
		return super.applyEffectTick(entity, amplifier);
	}
}