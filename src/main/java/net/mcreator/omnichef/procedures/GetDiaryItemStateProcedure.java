package net.mcreator.omnichef.procedures;

public class GetDiaryItemStateProcedure {
	public static double execute(com.google.gson.JsonArray availableInputs, com.google.gson.JsonObject databaeObject, double foodStage, double ingredientStage, String foodID) {
		if (availableInputs == null || databaeObject == null || foodID == null)
			return 0;
		com.google.gson.JsonObject foodObject = new com.google.gson.JsonObject();
		String discoveryID = "";
		double stageTier = 0;
		double index = 0;
		com.google.gson.JsonArray availableInputsArray = new com.google.gson.JsonArray();
		discoveryID = GetFoodDiscoveryIDProcedure.execute(databaeObject, foodID);
		foodObject = GetFoodDataFromIDProcedure.execute(databaeObject, discoveryID);
		availableInputsArray = availableInputs;
		for (int _i1 = 0; _i1 < (int) availableInputsArray.size(); _i1++) {
			if ((availableInputsArray.get((int) index).getAsString()).equals(discoveryID)) {
				return 3;
			}
			index = index + 1;
		}
		if ((foodObject.get("role").getAsString()).equals("INGREDIENT")) {
			stageTier = ingredientStage;
		} else {
			stageTier = foodStage;
		}
		if (foodObject.get("tier").getAsDouble() > stageTier) {
			return 2;
		}
		if (IsFoodRecipeCurrentlyUnlockableProcedure.execute(availableInputsArray, databaeObject, discoveryID)) {
			return 1;
		}
		return 2;
	}
}