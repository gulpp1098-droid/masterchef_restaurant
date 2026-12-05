package net.mcreator.omnichef.procedures;

public class GetDiaryVariantIDsProcedure {
	public static com.google.gson.JsonArray execute(com.google.gson.JsonObject databaseObject, String selectedID) {
		if (databaseObject == null || selectedID == null)
			return new com.google.gson.JsonArray();
		com.google.gson.JsonObject databaseObj = new com.google.gson.JsonObject();
		com.google.gson.JsonObject variantsObject = new com.google.gson.JsonObject();
		com.google.gson.JsonObject variantData = new com.google.gson.JsonObject();
		String rootID = "";
		com.google.gson.JsonArray variants = new com.google.gson.JsonArray();
		com.google.gson.JsonArray result = new com.google.gson.JsonArray();
		double index = 0;
		databaseObj = databaseObject;
		rootID = GetFoodDiscoveryIDProcedure.execute(databaseObj, selectedID);
		result.add(rootID);
		if (databaseObj.has("discovery_variants")) {
			variantsObject = databaseObj.get("discovery_variants").getAsJsonObject();
			if (variantsObject.has(rootID)) {
				variants = variantsObject.get(rootID).getAsJsonArray();
				for (int _i1 = 0; _i1 < (int) variants.size(); _i1++) {
					variantData = variants.get((int) index).getAsJsonObject();
					result.add(variantData.get("id").getAsString());
					index = index + 0;
				}
			}
		}
		return result;
	}
}