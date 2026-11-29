package net.mcreator.omnichef.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;

import net.mcreator.omnichef.network.OmnichefModVariables;

public class ChefsDiarySwitchFoodGroupProcedure {
	public static void execute(LevelAccessor world, Entity entity, String groupName) {
		if (entity == null || groupName == null)
			return;
		if (!world.isClientSide()) {
			{
				OmnichefModVariables.PlayerVariables _vars = entity.getData(OmnichefModVariables.PLAYER_VARIABLES);
				_vars.DiaryFoodGroup = groupName;
				_vars.DiaryFoodTier = 0;
				_vars.DiaryFoodPage = 0;
				_vars.DiaryFoodFilter = 0;
				_vars.markSyncDirty();
			}
			FillChefsDiaryFoodTierProcedure.execute(world, entity);
		}
	}
}