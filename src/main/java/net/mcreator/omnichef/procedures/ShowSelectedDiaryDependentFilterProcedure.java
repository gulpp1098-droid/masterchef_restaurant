package net.mcreator.omnichef.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.omnichef.network.OmnichefModVariables;

public class ShowSelectedDiaryDependentFilterProcedure {
	public static boolean execute(Entity entity, double filterID) {
		if (entity == null)
			return false;
		return entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryDependentFilter == filterID;
	}
}