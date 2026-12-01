package net.mcreator.omnichef.procedures;

public class FindRestaurantIndexInArrayProcedure {
	public static double execute(com.google.gson.JsonArray restaurantArray, double restaurantID) {
		if (restaurantArray == null)
			return 0;
		double index = 0;
		com.google.gson.JsonObject restaurantObject = new com.google.gson.JsonObject();
		com.google.gson.JsonArray restaurantArr = new com.google.gson.JsonArray();
		restaurantArr = restaurantArray;
		for (int _i1 = 0; _i1 < (int) restaurantArr.size(); _i1++) {
			restaurantObject = restaurantArr.get((int) index).getAsJsonObject();
			if (restaurantObject.get("ID").getAsDouble() == restaurantID) {
				return index;
			}
			index = index + 1;
		}
		return -1;
	}
}