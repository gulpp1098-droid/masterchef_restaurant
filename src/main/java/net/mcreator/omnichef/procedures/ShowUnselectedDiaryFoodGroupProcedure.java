package net.mcreator.omnichef.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.omnichef.network.OmnichefModVariables;

public class ShowUnselectedDiaryFoodGroupProcedure {
	public static boolean execute(Entity entity, String groupName) {
		if (entity == null || groupName == null)
			return false;
		return !(entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryFoodGroup).equals(groupName);
	}
}