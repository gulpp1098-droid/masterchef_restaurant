package net.mcreator.omnichef.procedures;

public class GetRecipeDisplaySlotsProcedure {
	public static com.google.gson.JsonArray execute(com.google.gson.JsonObject recipeData) {
		if (recipeData == null)
			return new com.google.gson.JsonArray();
		com.google.gson.JsonObject recipeObject = new com.google.gson.JsonObject();
		com.google.gson.JsonArray emptyArray = new com.google.gson.JsonArray();
		recipeObject = recipeData;
		if (recipeObject.has("displaySlots")) {
			return recipeObject.get("displaySlots").getAsJsonArray();
		}
		return emptyArray;
	}
}