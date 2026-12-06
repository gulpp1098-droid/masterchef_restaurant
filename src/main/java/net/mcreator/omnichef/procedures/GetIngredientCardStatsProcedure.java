package net.mcreator.omnichef.procedures;

public class GetIngredientCardStatsProcedure {
	public static com.google.gson.JsonObject execute(com.google.gson.JsonArray availableInputs, com.google.gson.JsonArray discoveredItems, com.google.gson.JsonObject databaseObject, double foodStage, String selectedID) {
		if (availableInputs == null || discoveredItems == null || databaseObject == null || selectedID == null)
			return new com.google.gson.JsonObject();
		com.google.gson.JsonObject result = new com.google.gson.JsonObject();
		com.google.gson.JsonArray discoveredItemsArr = new com.google.gson.JsonArray();
		com.google.gson.JsonArray dependentItems = new com.google.gson.JsonArray();
		com.google.gson.JsonArray simulatedDiscovered = new com.google.gson.JsonArray();
		String candidateID = "";
		double relatedCount = 0;
		double unlocksCount = 0;
		double index = 0;
		dependentItems = GetDiaryDependentItemsProcedure.execute(databaseObject, selectedID);
		discoveredItemsArr = discoveredItems;
		simulatedDiscovered = discoveredItemsArr.deepCopy();
		simulatedDiscovered.add(GetFoodDiscoveryIDProcedure.execute(databaseObject, selectedID));
		simulatedDiscovered = GetAvailableRecipeInputsProcedure.execute(simulatedDiscovered, databaseObject);
		for (int _i1 = 0; _i1 < (int) dependentItems.size(); _i1++) {
			candidateID = dependentItems.get((int) index).getAsString();
			if ((GetFoodRoleByIDProcedure.execute(databaseObject, candidateID)).equals("FOOD")) {
				relatedCount = relatedCount + 1;
				if (GetDiaryItemStateProcedure.execute(availableInputs, databaseObject, foodStage, -1, candidateID) == 2) {
					if (GetDiaryItemStateProcedure.execute(simulatedDiscovered, databaseObject, foodStage, -1, candidateID) == 1) {
						unlocksCount = unlocksCount + 1;
					}
				}
				index = index + 1;
			}
		}
		result.addProperty("related", relatedCount);
		result.addProperty("unlocks", unlocksCount);
		return result;
	}
}