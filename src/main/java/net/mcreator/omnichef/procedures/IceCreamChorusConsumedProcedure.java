package net.mcreator.omnichef.procedures;

import net.minecraft.world.entity.Entity;

public class IceCreamChorusConsumedProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		IceCreamConsumedProcedure.execute(entity);
		ChorusFoodConsumedProcedure.execute(entity);
	}
}