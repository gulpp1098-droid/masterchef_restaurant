package net.mcreator.omnichef.potion;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.particles.ParticleOptions;

import net.mcreator.omnichef.init.OmnichefModParticleTypes;

public class WarmthMobEffect extends MobEffect {
	public WarmthMobEffect() {
		super(MobEffectCategory.BENEFICIAL, -1);
	}

	@Override
	public ParticleOptions createParticleOptions(MobEffectInstance mobEffectInstance) {
		return (SimpleParticleType) (OmnichefModParticleTypes.WARMTH_PARTICLE.get());
	}
}