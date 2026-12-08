package net.mcreator.omnichef.procedures;

import net.minecraft.world.entity.Entity;

public class WarmthOnEffectActiveTickProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		entity.setTicksFrozen(0);
	}
}