package net.mcreator.omnichef.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;

import net.mcreator.omnichef.network.OmnichefModVariables;

public class GetFilteredDiaryFoodDataProcedure {
	public static com.google.gson.JsonArray execute(LevelAccessor world, Entity entity, double tier, String groupName) {
		if (entity == null || groupName == null)
			return new com.google.gson.JsonArray();
		com.google.gson.JsonObject databaseObject = new com.google.gson.JsonObject();
		com.google.gson.JsonObject foodObject = new com.google.gson.JsonObject();
		com.google.gson.JsonArray foodArray = new com.google.gson.JsonArray();
		com.google.gson.JsonArray filteredArray = new com.google.gson.JsonArray();
		com.google.gson.JsonArray discoveredItems = new com.google.gson.JsonArray();
		com.google.gson.JsonArray availableInputs = new com.google.gson.JsonArray();
		String foodID = "";
		double restaurantIndex = 0;
		double ingredientStage = 0;
		double foodStage = 0;
		double itemState = 0;
		double index = 0;
		foodArray = GetFoodDataFromGroupTierProcedure.execute(world, tier, groupName);
		if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryFoodFilter == 0) {
			return foodArray;
		}
		databaseObject = ReadFoodDatabaseProcedure.execute(world);
		discoveredItems = GetDiscoveredItemsProcedure.execute(world, entity);
		availableInputs = GetAvailableRecipeInputsProcedure.execute(discoveredItems, databaseObject);
		restaurantIndex = RestaurantIndexSearchByIDProcedure.execute(world, entity.getData(OmnichefModVariables.PLAYER_VARIABLES).Restaurant_ID);
		ingredientStage = -1;
		foodStage = -1;
		if (restaurantIndex >= 0) {
			ingredientStage = GetRestaurantNumberParameterProcedure.execute(restaurantIndex, "restaurants", OmnichefModVariables.MapVariables.get(world).RestaurantFood_File_Name, OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path,
					"ingredient_stage_tier");
			foodStage = GetRestaurantNumberParameterProcedure.execute(restaurantIndex, "restaurants", OmnichefModVariables.MapVariables.get(world).RestaurantFood_File_Name, OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path,
					"food_stage_tier");
		}
		for (int _i1 = 0; _i1 < (int) foodArray.size(); _i1++) {
			foodObject = foodArray.get((int) index).getAsJsonObject();
			foodID = foodObject.get("id").getAsString();
			itemState = GetDiaryItemStateProcedure.execute(availableInputs, databaseObject, foodStage, ingredientStage, foodID);
			if (itemState == entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryFoodFilter) {
				filteredArray.add(foodObject);
			}
			index = index + 1;
		}
		return filteredArray;
	}
}