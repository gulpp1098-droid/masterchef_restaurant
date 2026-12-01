package net.mcreator.omnichef.procedures;

import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;

public class GenerateMenuGroupProcedure {
	public static com.google.gson.JsonArray execute(com.google.gson.JsonArray unlockedItems, com.google.gson.JsonObject databaseObject, double restaurantLevel, String groupName) {
		if (unlockedItems == null || databaseObject == null || groupName == null)
			return new com.google.gson.JsonArray();
		com.google.gson.JsonObject databaseObj = new com.google.gson.JsonObject();
		com.google.gson.JsonObject groupObject = new com.google.gson.JsonObject();
		com.google.gson.JsonObject tierObject = new com.google.gson.JsonObject();
		com.google.gson.JsonObject availableTiers = new com.google.gson.JsonObject();
		com.google.gson.JsonArray unlockedItem = new com.google.gson.JsonArray();
		com.google.gson.JsonArray tierArray = new com.google.gson.JsonArray();
		com.google.gson.JsonArray menuArray = new com.google.gson.JsonArray();
		double tierCount = 0;
		double tierIndex = 0;
		double highestTier = 0;
		double menuSize = 0;
		double totalWeight = 0;
		double runningWeight = 0;
		double weight = 0;
		double randomWeight = 0;
		double selectedTier = 0;
		double randomFoodIndex = 0;
		String foodID = "";
		databaseObj = databaseObject;
		unlockedItem = unlockedItems;
		groupObject = databaseObj.get(groupName).getAsJsonObject();
		tierObject = groupObject.get("tiers").getAsJsonObject();
		tierCount = groupObject.get("tier_count").getAsDouble();
		menuSize = GetMenuGroupLimitProcedure.execute(restaurantLevel, groupName);
		highestTier = -1;
		for (int _i1 = 0; _i1 < (int) tierCount; _i1++) {
			tierArray = databaseObj.get((new java.text.DecimalFormat("0").format(tierIndex))).getAsJsonArray();
			tierArray = FilterAvailableFoodsFromTierArrayProcedure.execute(unlockedItem, tierArray);
			availableTiers.add((new java.text.DecimalFormat("0").format(tierIndex)), tierArray);
			if (tierArray.size() > 0) {
				highestTier = tierIndex;
			}
			tierIndex = tierIndex + 1;
		}
		while (menuArray.size() < menuSize) {
			totalWeight = 0;
			tierIndex = 0;
			for (int _i1 = 0; _i1 < (int) tierCount; _i1++) {
				tierArray = availableTiers.get((new java.text.DecimalFormat("0").format(tierIndex))).getAsJsonArray();
				if (tierArray.size() > 0) {
					weight = Math.round(Math.pow(95 * 0.6, highestTier - tierIndex) + 5);
					totalWeight = totalWeight + weight;
				}
				tierIndex = tierIndex + 1;
			}
			if (totalWeight <= 0) {
				break;
			}
			randomWeight = Mth.nextInt(RandomSource.create(), 1, (int) totalWeight);
			runningWeight = 0;
			selectedTier = -1;
			tierIndex = 0;
			for (int _i1 = 0; _i1 < (int) tierCount; _i1++) {
				tierArray = availableTiers.get((new java.text.DecimalFormat("0").format(tierIndex))).getAsJsonArray();
				if (tierArray.size() > 0) {
					weight = Math.round(Math.pow(95 * 0.6, highestTier - tierIndex) + 5);
					runningWeight = runningWeight + weight;
					if (randomWeight <= runningWeight) {
						selectedTier = tierIndex;
						break;
					}
				}
				tierIndex = tierIndex + 1;
			}
			if (selectedTier < 0) {
				break;
			}
			tierArray = availableTiers.get((new java.text.DecimalFormat("0").format(selectedTier))).getAsJsonArray();
			randomFoodIndex = Mth.nextInt(RandomSource.create(), 0, (int) (tierArray.size() - 1));
			foodID = tierArray.get((int) randomFoodIndex).getAsString();
			menuArray.add(foodID);
			tierArray = RemoveFoodFromArrayProcedure.execute(tierArray, foodID);
			availableTiers.add((new java.text.DecimalFormat("0").format(selectedTier)), tierArray);
		}
		return menuArray;
	}
}