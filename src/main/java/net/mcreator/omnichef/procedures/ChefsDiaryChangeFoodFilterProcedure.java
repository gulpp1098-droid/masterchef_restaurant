package net.mcreator.omnichef.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;

import net.mcreator.omnichef.network.OmnichefModVariables;

public class ChefsDiaryChangeFoodFilterProcedure {
	public static void execute(LevelAccessor world, Entity entity, double filterID) {
		if (entity == null)
			return;
		if (!world.isClientSide()) {
			{
				OmnichefModVariables.PlayerVariables _vars = entity.getData(OmnichefModVariables.PLAYER_VARIABLES);
				_vars.DiaryFoodFilter = filterID;
				_vars.DiaryFoodPage = 0;
				_vars.markSyncDirty();
			}
			FillChefsDiaryFoodTierProcedure.execute(world, entity);
		}
	}
}