package net.mcreator.omnichef.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;

import net.mcreator.omnichef.network.OmnichefModVariables;

public class BuildFoodTooltipStatesProcedure {
	public static com.google.gson.JsonObject execute(LevelAccessor world, Entity entity, com.google.gson.JsonObject databaseObject) {
		if (entity == null || databaseObject == null)
			return new com.google.gson.JsonObject();
		com.google.gson.JsonObject states = new com.google.gson.JsonObject();
		com.google.gson.JsonObject groupObject = new com.google.gson.JsonObject();
		com.google.gson.JsonObject tiers = new com.google.gson.JsonObject();
		com.google.gson.JsonObject foodObject = new com.google.gson.JsonObject();
		com.google.gson.JsonObject databaseObj = new com.google.gson.JsonObject();
		com.google.gson.JsonObject technical = new com.google.gson.JsonObject();
		com.google.gson.JsonObject diagnostics = new com.google.gson.JsonObject();
		com.google.gson.JsonObject result = new com.google.gson.JsonObject();
		com.google.gson.JsonArray foodArray = new com.google.gson.JsonArray();
		com.google.gson.JsonArray availableInputs = new com.google.gson.JsonArray();
		com.google.gson.JsonArray discoveredItems = new com.google.gson.JsonArray();
		com.google.gson.JsonArray intermediates = new com.google.gson.JsonArray();
		com.google.gson.JsonArray keys = new com.google.gson.JsonArray();
		String groupName = "";
		String foodID = "";
		double restaurantIndex = 0;
		double foodStage = 0;
		double ingredientStage = 0;
		double groupIndex = 0;
		double tierIndex = 0;
		double foodIndex = 0;
		double intermediateIndex = 0;
		restaurantIndex = RestaurantIndexSearchByIDProcedure.execute(world, entity.getData(OmnichefModVariables.PLAYER_VARIABLES).Restaurant_ID);
		databaseObj = databaseObject;
		if (restaurantIndex < 0) {
			result.add("states", states);
			result.add("keys", keys);
			return result;
		}
		discoveredItems = GetDiscoveredItemsProcedure.execute(world, entity);
		availableInputs = GetAvailableRecipeInputsProcedure.execute(discoveredItems, databaseObject);
		ingredientStage = GetRestaurantNumberParameterProcedure.execute(restaurantIndex, "restaurants", OmnichefModVariables.MapVariables.get(world).RestaurantFood_File_Name, OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path,
				"ingredient_stage_tier");
		foodStage = GetRestaurantNumberParameterProcedure.execute(restaurantIndex, "restaurants", OmnichefModVariables.MapVariables.get(world).RestaurantFood_File_Name, OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path,
				"food_stage_tier");
		for (int _i1 = 0; _i1 < 2; _i1++) {
			if (groupIndex == 0) {
				groupName = "ingredients";
			} else {
				groupName = "foods";
			}
			groupObject = databaseObj.get(groupName).getAsJsonObject();
			tiers = groupObject.get("tiers").getAsJsonObject();
			tierIndex = 0;
			for (int _i2 = 0; _i2 < (int) foodArray.size(); _i2++) {
				foodArray = tiers.get(("" + (int) tierIndex)).getAsJsonArray();
				foodIndex = 0;
				for (int _i3 = 0; _i3 < (int) groupObject.get("tier_count").getAsDouble(); _i3++) {
					foodObject = foodArray.get((int) foodIndex).getAsJsonObject();
					foodID = foodObject.get("id").getAsString();
					states.addProperty(foodID, GetDiaryItemStateProcedure.execute(availableInputs, databaseObj, foodStage, ingredientStage, foodID));
					keys.add(foodID);
					foodIndex = foodIndex + 1;
				}
				tierIndex = tierIndex + 1;
			}
			groupIndex = groupIndex + 1;
		}
		technical = databaseObj.get("technical").getAsJsonObject();
		diagnostics = technical.get("diagnostics").getAsJsonObject();
		intermediates = diagnostics.get("preparation_intermediates").getAsJsonArray();
		for (int _i1 = 0; _i1 < (int) intermediates.size(); _i1++) {
			foodID = intermediates.get((int) intermediateIndex).getAsString();
			if (IsRecipeInputAvailableProcedure.execute(availableInputs, databaseObj, foodID)) {
				states.addProperty(foodID, 4);
			} else {
				states.addProperty(foodID, 5);
			}
			keys.add(foodID);
			intermediateIndex = intermediateIndex + 1;
		}
		result.add("states", states);
		result.add("keys", keys);
		return result;
	}
}