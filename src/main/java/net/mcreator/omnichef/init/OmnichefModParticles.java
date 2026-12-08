/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.omnichef.init;

import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mcreator.omnichef.client.particle.*;

@EventBusSubscriber(Dist.CLIENT)
public class OmnichefModParticles {
	@SubscribeEvent
	public static void registerParticles(RegisterParticleProvidersEvent event) {
		event.registerSpriteSet(OmnichefModParticleTypes.SELECT_AREA.get(), SelectAreaParticle::provider);
		event.registerSpriteSet(OmnichefModParticleTypes.PERFECT_PARTICLE.get(), PerfectParticleParticle::provider);
		event.registerSpriteSet(OmnichefModParticleTypes.SATISFIED_PARTICLE.get(), SatisfiedParticleParticle::provider);
		event.registerSpriteSet(OmnichefModParticleTypes.UNSATISFIED_PARTICLE.get(), UnsatisfiedParticleParticle::provider);
		event.registerSpriteSet(OmnichefModParticleTypes.AQUATIC_PARTICLE.get(), AquaticParticleParticle::provider);
		event.registerSpriteSet(OmnichefModParticleTypes.CAFFEINATED_PARTICLE.get(), CaffeinatedParticleParticle::provider);
		event.registerSpriteSet(OmnichefModParticleTypes.COMFORTED_PARTICLE.get(), ComfortedParticleParticle::provider);
		event.registerSpriteSet(OmnichefModParticleTypes.DRUNK_PARTICLE.get(), DrunkParticleParticle::provider);
		event.registerSpriteSet(OmnichefModParticleTypes.FOCUSED_PARTICLE.get(), FocusedParticleParticle::provider);
		event.registerSpriteSet(OmnichefModParticleTypes.HEARTY_PARTICLE.get(), HeartyParticleParticle::provider);
		event.registerSpriteSet(OmnichefModParticleTypes.IRON_STOMACH_PARTICLE.get(), IronStomachParticleParticle::provider);
		event.registerSpriteSet(OmnichefModParticleTypes.LIGHTFOOTED_PARTICLE.get(), LightfootedParticleParticle::provider);
		event.registerSpriteSet(OmnichefModParticleTypes.SUGAR_RUSH_PARTICLE.get(), SugarRushParticleParticle::provider);
		event.registerSpriteSet(OmnichefModParticleTypes.WARMTH_PARTICLE.get(), WarmthParticleParticle::provider);
		event.registerSpriteSet(OmnichefModParticleTypes.WELL_FED_PARTICLE.get(), WellFedParticleParticle::provider);
	}
}