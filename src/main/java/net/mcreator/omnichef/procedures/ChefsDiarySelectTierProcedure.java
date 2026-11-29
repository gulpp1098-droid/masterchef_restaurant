package net.mcreator.omnichef.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;

import net.mcreator.omnichef.network.OmnichefModVariables;

public class ChefsDiarySelectTierProcedure {
	public static void execute(LevelAccessor world, Entity entity, double tierID) {
		if (entity == null)
			return;
		String groupName = "";
		com.google.gson.JsonArray array = new com.google.gson.JsonArray();
		if (!world.isClientSide()) {
			groupName = entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryFoodGroup;
			array = GetFoodDataFromGroupTierProcedure.execute(world, tierID, groupName);
			if (array.size() > 0) {
				{
					OmnichefModVariables.PlayerVariables _vars = entity.getData(OmnichefModVariables.PLAYER_VARIABLES);
					_vars.DiaryFoodTier = tierID;
					_vars.DiaryFoodPage = 0;
					_vars.markSyncDirty();
				}
				FillChefsDiaryFoodTierProcedure.execute(world, entity);
			}
		}
	}
}