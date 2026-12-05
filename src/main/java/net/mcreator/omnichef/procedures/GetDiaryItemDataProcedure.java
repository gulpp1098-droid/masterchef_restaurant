package net.mcreator.omnichef.procedures;

public class GetDiaryItemDataProcedure {
	public static com.google.gson.JsonObject execute(com.google.gson.JsonObject databaseObject, String foodID) {
		if (databaseObject == null || foodID == null)
			return new com.google.gson.JsonObject();
		com.google.gson.JsonObject foodObject = new com.google.gson.JsonObject();
		com.google.gson.JsonObject technical = new com.google.gson.JsonObject();
		com.google.gson.JsonObject recipeNodes = new com.google.gson.JsonObject();
		com.google.gson.JsonObject node = new com.google.gson.JsonObject();
		com.google.gson.JsonObject databaseObj = new com.google.gson.JsonObject();
		com.google.gson.JsonArray recipes = new com.google.gson.JsonArray();
		databaseObj = databaseObject;
		foodObject = GetFoodDataFromIDProcedure.execute(databaseObj, foodID);
		if (foodObject.has("id")) {
			if (!(foodObject.get("id").getAsString()).equals(foodID)) {
				foodObject = foodObject.deepCopy();
				technical = databaseObj.get("technical").getAsJsonObject();
				recipeNodes = technical.get("recipe_nodes").getAsJsonObject();
				node = recipeNodes.get(foodID).getAsJsonObject();
				recipes = node.get("recipes").getAsJsonArray();
				foodObject.add("recipes", recipes);
				foodObject.addProperty("id", foodID);
			}
			return foodObject;
		}
		technical = databaseObj.get("technical").getAsJsonObject();
		recipeNodes = technical.get("recipe_nodes").getAsJsonObject();
		if (recipeNodes.has(foodID)) {
			node = recipeNodes.get(foodID).getAsJsonObject();
			if ((node.get("kind").getAsString()).equals("INTERMEDIATE")) {
				foodObject = node.deepCopy();
				foodObject.addProperty("id", foodID);
				foodObject.addProperty("role", "INTERMEDIATE");
				foodObject.addProperty("can_serve", false);
				return foodObject;
			}
		}
		return foodObject;
	}
}