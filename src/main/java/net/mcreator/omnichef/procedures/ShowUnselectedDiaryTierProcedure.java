package net.mcreator.omnichef.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.omnichef.network.OmnichefModVariables;

public class ShowUnselectedDiaryTierProcedure {
	public static boolean execute(Entity entity, double tierID) {
		if (entity == null)
			return false;
		return ShowDiaryTierProcedure.execute(entity, tierID) && !(entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryFoodTier == tierID);
	}
}