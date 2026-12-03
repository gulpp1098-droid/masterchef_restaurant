package net.mcreator.omnichef.procedures;

public class GetDiscoveryProgressStateProcedure {
	public static String execute(com.google.gson.JsonArray discoveredItems, com.google.gson.JsonArray pendingCards, com.google.gson.JsonObject databaseObject, double stageTier, String groupName) {
		if (discoveredItems == null || pendingCards == null || databaseObject == null || groupName == null)
			return "";
		com.google.gson.JsonObject databaseObj = new com.google.gson.JsonObject();
		com.google.gson.JsonObject groupObject = new com.google.gson.JsonObject();
		com.google.gson.JsonObject tiersObject = new com.google.gson.JsonObject();
		com.google.gson.JsonObject itemObject = new com.google.gson.JsonObject();
		com.google.gson.JsonArray discoveredItemsArr = new com.google.gson.JsonArray();
		com.google.gson.JsonArray pendingCardsArr = new com.google.gson.JsonArray();
		com.google.gson.JsonArray tierArray = new com.google.gson.JsonArray();
		com.google.gson.JsonArray remainingItems = new com.google.gson.JsonArray();
		com.google.gson.JsonArray stageOptions = new com.google.gson.JsonArray();
		com.google.gson.JsonArray eligibleOptions = new com.google.gson.JsonArray();
		double tierCount = 0;
		double tierIndex = 0;
		double itemIndex = 0;
		double discoveredIndex = 0;
		String foodID = "";
		databaseObj = databaseObject;
		pendingCardsArr = pendingCards;
		discoveredItemsArr = discoveredItems;
		if (pendingCardsArr.size() > 0) {
			return "Selection available";
		}
		groupObject = databaseObj.get(groupName).getAsJsonObject();
		tiersObject = groupObject.get("tiers").getAsJsonObject();
		tierCount = groupObject.get("tier_count").getAsDouble();
		for (int _i1 = 0; _i1 < (int) tierCount; _i1++) {
			tierArray = tiersObject.get((new java.text.DecimalFormat("0").format(tierIndex))).getAsJsonArray();
			itemIndex = 0;
			for (int _i2 = 0; _i2 < (int) tierArray.size(); _i2++) {
				itemObject = tierArray.get((int) itemIndex).getAsJsonObject();
				remainingItems.add(itemObject.get("id").getAsString());
				if (tierIndex <= stageTier) {
					stageOptions.add(itemObject.get("id").getAsString());
				}
				itemIndex = itemIndex + 1;
			}
			tierIndex = tierIndex + 1;
		}
		for (int _i1 = 0; _i1 < (int) discoveredItemsArr.size(); _i1++) {
			foodID = discoveredItemsArr.get((int) discoveredIndex).getAsString();
			foodID = GetFoodDiscoveryIDProcedure.execute(databaseObj, foodID);
			remainingItems = RemoveFoodFromArrayProcedure.execute(remainingItems, foodID);
			stageOptions = RemoveFoodFromArrayProcedure.execute(stageOptions, foodID);
			discoveredIndex = discoveredIndex + 1;
		}
		if (remainingItems.size() == 0) {
			return "All discovered";
		}
		if (stageOptions.size() == 0) {
			return "Higher restaurant level required";
		}
		eligibleOptions = FilterCurrentlyUnlockableFoodOptionsProcedure.execute(stageOptions, discoveredItemsArr, databaseObj);
		if (eligibleOptions.size() == 0) {
			return "Required ingredients missing";
		}
		return "";
	}
}