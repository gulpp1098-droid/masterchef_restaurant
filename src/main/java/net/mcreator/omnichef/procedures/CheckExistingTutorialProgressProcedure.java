package net.mcreator.omnichef.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;

import net.mcreator.omnichef.network.OmnichefModVariables;

public class CheckExistingTutorialProgressProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		double index = 0;
		com.google.gson.JsonArray array = new com.google.gson.JsonArray();
		if (!world.isClientSide()) {
			if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialActive) {
				if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 2) {
					if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).Restaurant_ID > 0) {
						if (RestaurantIndexSearchByIDProcedure.execute(world, entity.getData(OmnichefModVariables.PLAYER_VARIABLES).Restaurant_ID) >= 0) {
							CompleteTutorialStepProcedure.execute(entity, 2);
							CheckExistingTutorialProgressProcedure.execute(world, entity);
						}
					}
				} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 3) {
					if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).Restaurant_ID > 0) {
						index = RestaurantIndexSearchByIDProcedure.execute(world, entity.getData(OmnichefModVariables.PLAYER_VARIABLES).Restaurant_ID);
						if (index >= 0) {
							array = GetRestaurantArrayParameterProcedure.execute(index, "restaurants", OmnichefModVariables.MapVariables.get(world).Restaurant_File_Name, OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path, "locations");
							if (array.size() > 0) {
								CompleteTutorialStepProcedure.execute(entity, 3);
								CheckExistingTutorialProgressProcedure.execute(world, entity);
							}
						}
					}
				} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 4) {
					if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).Restaurant_ID > 0) {
						index = RestaurantIndexSearchByIDProcedure.execute(world, entity.getData(OmnichefModVariables.PLAYER_VARIABLES).Restaurant_ID);
						if (index >= 0) {
							if (!(GetRestaurantStringParameterProcedure.execute(index, "restaurants", OmnichefModVariables.MapVariables.get(world).Restaurant_File_Name, OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path, "reception"))
									.equals("")) {
								CompleteTutorialStepProcedure.execute(entity, 4);
								CheckExistingTutorialProgressProcedure.execute(world, entity);
							}
						}
					}
				} else if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 5) {
					if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).Restaurant_ID > 0) {
						index = RestaurantIndexSearchByIDProcedure.execute(world, entity.getData(OmnichefModVariables.PLAYER_VARIABLES).Restaurant_ID);
						if (index >= 0) {
							if (ScanningRestaurantAreasProcedure.execute(world, entity, "ChairsMax") > 0) {
								CompleteTutorialStepProcedure.execute(entity, 5);
								CheckExistingTutorialProgressProcedure.execute(world, entity);
							}
						}
					}
				}
			}
		}
	}
}