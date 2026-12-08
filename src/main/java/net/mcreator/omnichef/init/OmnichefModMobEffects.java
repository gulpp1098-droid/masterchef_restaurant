/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.omnichef.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.core.registries.Registries;

import net.mcreator.omnichef.potion.*;
import net.mcreator.omnichef.OmnichefMod;

public class OmnichefModMobEffects {
	public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(Registries.MOB_EFFECT, OmnichefMod.MODID);
	public static final DeferredHolder<MobEffect, MobEffect> CAFFEINATED = REGISTRY.register("caffeinated", CaffeinatedMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> DRUNK = REGISTRY.register("drunk", DrunkMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> SUGAR_RUSH = REGISTRY.register("sugar_rush", SugarRushMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> WELL_FED = REGISTRY.register("well_fed", WellFedMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> COMFORTED = REGISTRY.register("comforted", ComfortedMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> IRON_STOMACH = REGISTRY.register("iron_stomach", IronStomachMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> FOCUSED = REGISTRY.register("focused", FocusedMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> HEARTY = REGISTRY.register("hearty", HeartyMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> LIGHTFOOTED = REGISTRY.register("lightfooted", LightfootedMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> AQUATIC = REGISTRY.register("aquatic", AquaticMobEffect::new);
	public static final DeferredHolder<MobEffect, MobEffect> WARMTH = REGISTRY.register("warmth", WarmthMobEffect::new);
}