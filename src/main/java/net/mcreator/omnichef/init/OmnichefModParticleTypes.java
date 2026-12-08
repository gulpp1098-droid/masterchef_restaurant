/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.omnichef.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.core.registries.Registries;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.particles.ParticleType;

import net.mcreator.omnichef.OmnichefMod;

public class OmnichefModParticleTypes {
	public static final DeferredRegister<ParticleType<?>> REGISTRY = DeferredRegister.create(Registries.PARTICLE_TYPE, OmnichefMod.MODID);
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> SELECT_AREA = REGISTRY.register("select_area", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> PERFECT_PARTICLE = REGISTRY.register("perfect_particle", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> SATISFIED_PARTICLE = REGISTRY.register("satisfied_particle", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> UNSATISFIED_PARTICLE = REGISTRY.register("unsatisfied_particle", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> AQUATIC_PARTICLE = REGISTRY.register("aquatic_particle", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> CAFFEINATED_PARTICLE = REGISTRY.register("caffeinated_particle", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> COMFORTED_PARTICLE = REGISTRY.register("comforted_particle", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> DRUNK_PARTICLE = REGISTRY.register("drunk_particle", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> FOCUSED_PARTICLE = REGISTRY.register("focused_particle", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> HEARTY_PARTICLE = REGISTRY.register("hearty_particle", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> IRON_STOMACH_PARTICLE = REGISTRY.register("iron_stomach_particle", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> LIGHTFOOTED_PARTICLE = REGISTRY.register("lightfooted_particle", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> SUGAR_RUSH_PARTICLE = REGISTRY.register("sugar_rush_particle", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> WARMTH_PARTICLE = REGISTRY.register("warmth_particle", () -> new SimpleParticleType(false));
	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> WELL_FED_PARTICLE = REGISTRY.register("well_fed_particle", () -> new SimpleParticleType(false));
}