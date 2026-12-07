package net.mcreator.omnichef.potion;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.resources.ResourceLocation;

import net.mcreator.omnichef.procedures.WellFedOnEffectActiveTickProcedure;
import net.mcreator.omnichef.OmnichefMod;

public class WellFedMobEffect extends MobEffect {
	public WellFedMobEffect() {
		super(MobEffectCategory.BENEFICIAL, -256);
		this.addAttributeModifier(Attributes.ARMOR, ResourceLocation.fromNamespaceAndPath(OmnichefMod.MODID, "effect.well_fed_0"), 0, AttributeModifier.Operation.ADD_VALUE);
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return true;
	}

	@Override
	public boolean applyEffectTick(LivingEntity entity, int amplifier) {
		WellFedOnEffectActiveTickProcedure.execute();
		return super.applyEffectTick(entity, amplifier);
	}
}