package net.mcreator.omnichef.procedures;

public class GetDiaryRelatedRecipeIndexProcedure {
	public static double execute(com.google.gson.JsonObject foodData, String sourceID) {
		if (foodData == null || sourceID == null)
			return 0;
		com.google.gson.JsonArray recipes = new com.google.gson.JsonArray();
		com.google.gson.JsonArray ingredientSlots = new com.google.gson.JsonArray();
		com.google.gson.JsonArray alternatives = new com.google.gson.JsonArray();
		com.google.gson.JsonObject recipeData = new com.google.gson.JsonObject();
		com.google.gson.JsonObject foodDataObj = new com.google.gson.JsonObject();
		double recipeIndex = 0;
		double slotIndex = 0;
		double alternativeIndex = 0;
		if ((sourceID).equals("")) {
			return 0;
		}
		foodDataObj = foodData;
		if (foodDataObj.has("recipes")) {
			recipes = foodDataObj.get("recipes").getAsJsonArray();
			for (int _i1 = 0; _i1 < (int) recipes.size(); _i1++) {
				recipeData = recipes.get((int) recipeIndex).getAsJsonObject();
				ingredientSlots = GetRecipeIngredientSlotsProcedure.execute(recipeData);
				slotIndex = 0;
				for (int _i2 = 0; _i2 < (int) ingredientSlots.size(); _i2++) {
					alternatives = GetIngredientsAlternativesFromSlotProcedure.execute(ingredientSlots, slotIndex);
					alternativeIndex = 0;
					for (int _i3 = 0; _i3 < (int) alternatives.size(); _i3++) {
						if ((alternatives.get((int) alternativeIndex).getAsString()).equals(sourceID)) {
							return recipeIndex;
						}
						alternativeIndex = alternativeIndex + 1;
					}
					slotIndex = slotIndex + 1;
				}
				recipeIndex = recipeIndex + 1;
			}
		}
		return 0;
	}
}