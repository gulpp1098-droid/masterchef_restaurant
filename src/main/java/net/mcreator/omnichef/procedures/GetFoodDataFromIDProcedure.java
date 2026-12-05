package net.mcreator.omnichef.procedures;

public class GetFoodDataFromIDProcedure {
	public static com.google.gson.JsonObject execute(com.google.gson.JsonObject databaseObject, String foodID) {
		if (databaseObject == null || foodID == null)
			return new com.google.gson.JsonObject();
		com.google.gson.JsonObject tiersObject = new com.google.gson.JsonObject();
		com.google.gson.JsonObject currentFood = new com.google.gson.JsonObject();
		com.google.gson.JsonObject emptyResult = new com.google.gson.JsonObject();
		com.google.gson.JsonObject database = new com.google.gson.JsonObject();
		com.google.gson.JsonObject groupObject = new com.google.gson.JsonObject();
		com.google.gson.JsonArray tierArray = new com.google.gson.JsonArray();
		double tierCount = 0;
		double tierIndex = 0;
		double foodIndex = 0;
		String tierKey = "";
		String discoveryID = "";
		database = databaseObject;
		discoveryID = GetFoodDiscoveryIDProcedure.execute(database, foodID);
		currentFood = net.mcreator.omnichef.OmnichefMod.getIndexedFoodData(database, discoveryID);
		return currentFood;
	}
}