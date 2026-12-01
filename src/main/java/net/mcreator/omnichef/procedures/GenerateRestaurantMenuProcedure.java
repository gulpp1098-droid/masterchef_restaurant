package net.mcreator.omnichef.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.Tier;

import net.mcreator.omnichef.network.OmnichefModVariables;

import java.io.IOException;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

public class GenerateRestaurantMenuProcedure {
	public static void execute(LevelAccessor world, double restaurantIndexDependency, double restaurantLevelDependency) {
		File ListOfFood = new File("");
		File Menufile = new File("");
		com.google.gson.JsonArray Tier = new com.google.gson.JsonArray();
		com.google.gson.JsonArray menusArray = new com.google.gson.JsonArray();
		com.google.gson.JsonArray menuArray = new com.google.gson.JsonArray();
		com.google.gson.JsonArray UnlockedFood = new com.google.gson.JsonArray();
		com.google.gson.JsonArray ingredientUnlocks = new com.google.gson.JsonArray();
		com.google.gson.JsonArray foodUnlocks = new com.google.gson.JsonArray();
		com.google.gson.JsonArray foodMenu = new com.google.gson.JsonArray();
		com.google.gson.JsonArray sideMenu = new com.google.gson.JsonArray();
		com.google.gson.JsonObject Meal = new com.google.gson.JsonObject();
		com.google.gson.JsonObject FoodDatabase = new com.google.gson.JsonObject();
		com.google.gson.JsonObject menusObject = new com.google.gson.JsonObject();
		com.google.gson.JsonObject RestaurantObject = new com.google.gson.JsonObject();
		com.google.gson.JsonObject availableTiers = new com.google.gson.JsonObject();
		com.google.gson.JsonObject unlockData = new com.google.gson.JsonObject();
		String MealID = "";
		String MealDuplicate = "";
		String unlockID = "";
		boolean isDuplicate = false;
		boolean saveSuccessful = false;
		boolean discoveryAlreadyAdded = false;
		double MaxRestaurantLevel = 0;
		double CurrentRestaurantLevel = 0;
		double TierCount = 0;
		double CurrentTier = 0;
		double minTier = 0;
		double tierWindow = 0;
		double totalWeight = 0;
		double distance = 0;
		double loopTier = 0;
		double randomWeight = 0;
		double runningWeight = 0;
		double weight = 0;
		double selectedTier = 0;
		double TierSize = 0;
		double LevelProgress = 0;
		double minMenuPercent = 0;
		double maxMenuPercent = 0;
		double menuPercent = 0;
		double MenuSize = 0;
		double indexDuplicate = 0;
		double amountOfTiers = 0;
		double restaurantIndex = 0;
		double randomFoodIndex = 0;
		double unlockIndex = 0;
		double discoveryIndex = 0;
		double menuIndex = 0;
		restaurantIndex = RestaurantIndexSearchByIDProcedure.execute(world, restaurantIndexDependency);
		FoodDatabase = ReadFoodDatabaseProcedure.execute(world);
		ingredientUnlocks = GetRestaurantArrayParameterProcedure.execute(restaurantIndex, "restaurants", "unlocked_ingredients", OmnichefModVariables.MapVariables.get(world).RestaurantFood_File_Name,
				OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path);
		foodUnlocks = GetRestaurantArrayParameterProcedure.execute(restaurantIndex, "restaurants", "unlocked_foods", OmnichefModVariables.MapVariables.get(world).RestaurantFood_File_Name,
				OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path);
		unlockIndex = 0;
		for (int _i1 = 0; _i1 < (int) ingredientUnlocks.size(); _i1++) {
			unlockID = GetFoodDiscoveryIDProcedure.execute(FoodDatabase, ingredientUnlocks.get((int) unlockIndex).getAsString());
			unlockData = GetFoodDataFromIDProcedure.execute(FoodDatabase, unlockID);
			if (unlockData.has("can_serve") && unlockData.get("can_serve").getAsBoolean()) {
				discoveryAlreadyAdded = false;
				discoveryIndex = 0;
				for (int _i2 = 0; _i2 < (int) UnlockedFood.size(); _i2++) {
					if ((UnlockedFood.get((int) discoveryIndex).getAsString()).equals(unlockID)) {
						discoveryAlreadyAdded = true;
					}
					discoveryIndex = discoveryIndex + 1;
				}
				if (!discoveryAlreadyAdded) {
					UnlockedFood.add(unlockID);
				}
			}
			unlockIndex = unlockIndex + 1;
		}
		unlockIndex = 0;
		for (int _i1 = 0; _i1 < (int) foodUnlocks.size(); _i1++) {
			unlockID = GetFoodDiscoveryIDProcedure.execute(FoodDatabase, foodUnlocks.get((int) unlockIndex).getAsString());
			unlockData = GetFoodDataFromIDProcedure.execute(FoodDatabase, unlockID);
			if (unlockData.has("can_serve") && unlockData.get("can_serve").getAsBoolean()) {
				discoveryAlreadyAdded = false;
				discoveryIndex = 0;
				for (int _i2 = 0; _i2 < (int) UnlockedFood.size(); _i2++) {
					if ((UnlockedFood.get((int) discoveryIndex).getAsString()).equals(unlockID)) {
						discoveryAlreadyAdded = true;
					}
					discoveryIndex = discoveryIndex + 1;
				}
				if (!discoveryAlreadyAdded) {
					UnlockedFood.add(unlockID);
				}
			}
			unlockIndex = unlockIndex + 1;
		}
		foodMenu = GenerateMenuGroupProcedure.execute(UnlockedFood, FoodDatabase, restaurantLevelDependency, "foods");
		sideMenu = GenerateMenuGroupProcedure.execute(UnlockedFood, FoodDatabase, restaurantLevelDependency, "ingredients");
		menuArray = foodMenu;
		for (int _i1 = 0; _i1 < (int) sideMenu.size(); _i1++) {
			menuArray.add(sideMenu.get((int) menuIndex).getAsString());
			menuIndex = menuIndex + 1;
		}
		Menufile = new File(OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path, File.separator + OmnichefModVariables.MapVariables.get(world).Restaurant_File_Name);
		{
			try {
				BufferedReader bufferedReader = new BufferedReader(new FileReader(Menufile));
				StringBuilder jsonstringbuilder = new StringBuilder();
				String line;
				while ((line = bufferedReader.readLine()) != null) {
					jsonstringbuilder.append(line);
				}
				bufferedReader.close();
				menusObject = new com.google.gson.Gson().fromJson(jsonstringbuilder.toString(), com.google.gson.JsonObject.class);
				menusArray = menusObject.get("restaurants").getAsJsonArray();
				RestaurantObject = menusArray.get((int) restaurantIndex).getAsJsonObject();
				RestaurantObject.add("next_menu", menuArray);
				saveSuccessful = SaveJsonAtomicallyProcedure.execute(menusObject, OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path, OmnichefModVariables.MapVariables.get(world).Restaurant_File_Name);
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
}