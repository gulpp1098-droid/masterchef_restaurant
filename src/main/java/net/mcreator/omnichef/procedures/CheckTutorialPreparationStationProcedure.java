package net.mcreator.omnichef.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;

import net.mcreator.omnichef.network.OmnichefModVariables;

public class CheckTutorialPreparationStationProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (!world.isClientSide()) {
			CompleteTutorialStepProcedure.execute(entity, 8);
			if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).Restaurant_ID > 0) {
				OmnichefModVariables.MapVariables.get(world).RestaurantID = RestaurantIndexSearchByIDProcedure.execute(world, entity.getData(OmnichefModVariables.PLAYER_VARIABLES).Restaurant_ID);
				OmnichefModVariables.MapVariables.get(world).markSyncDirty();
				if (OmnichefModVariables.MapVariables.get(world).RestaurantID >= 0) {
					if (GetRestaurantLogicParameterProcedure.execute(RestaurantIndexSearchByIDProcedure.execute(world, entity.getData(OmnichefModVariables.PLAYER_VARIABLES).Restaurant_ID), "restaurants",
							OmnichefModVariables.MapVariables.get(world).Restaurant_File_Name, OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path, "open")) {
						CompleteTutorialStepProcedure.execute(entity, 9);
					}
				}
			}
		}
	}
}