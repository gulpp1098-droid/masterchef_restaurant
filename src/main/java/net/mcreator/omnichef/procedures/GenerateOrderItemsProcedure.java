package net.mcreator.omnichef.procedures;

import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;

public class GenerateOrderItemsProcedure {
	public static com.google.gson.JsonArray execute(com.google.gson.JsonArray menuArray, com.google.gson.JsonObject databaseObject, double orderSize) {
		if (menuArray == null || databaseObject == null)
			return new com.google.gson.JsonArray();
		com.google.gson.JsonArray menuArr = new com.google.gson.JsonArray();
		com.google.gson.JsonArray foodPool = new com.google.gson.JsonArray();
		com.google.gson.JsonArray sidePool = new com.google.gson.JsonArray();
		com.google.gson.JsonArray orderArray = new com.google.gson.JsonArray();
		String foodID = "";
		String role = "";
		double randomIndex = 0;
		double foodCount = 0;
		double sideCount = 0;
		double actualOrderSize = 0;
		double index = 0;
		com.google.gson.JsonObject databaseObj = new com.google.gson.JsonObject();
		databaseObj = databaseObject;
		menuArr = menuArray;
		for (int _i1 = 0; _i1 < (int) menuArr.size(); _i1++) {
			foodID = menuArr.get((int) index).getAsString();
			role = GetFoodRoleByIDProcedure.execute(databaseObj, foodID);
			if ((role).equals("FOOD")) {
				foodPool.add(foodID);
			} else if ((role).equals("INGREDIENT")) {
				sidePool.add(foodID);
			}
			index = index + 1;
		}
		actualOrderSize = Math.min(orderSize, foodPool.size() + sidePool.size());
		foodCount = GetOrderFoodCountProcedure.execute(foodPool.size(), sidePool.size(), actualOrderSize);
		sideCount = actualOrderSize - foodCount;
		for (int _i1 = 0; _i1 < (int) foodCount; _i1++) {
			randomIndex = Mth.nextInt(RandomSource.create(), 0, (int) (foodPool.size() - 1));
			foodID = foodPool.get((int) randomIndex).getAsString();
			orderArray.add(foodID);
			foodPool.remove(((int) randomIndex));
		}
		for (int _i1 = 0; _i1 < (int) sideCount; _i1++) {
			randomIndex = Mth.nextInt(RandomSource.create(), 0, (int) (sidePool.size() - 1));
			foodID = sidePool.get((int) randomIndex).getAsString();
			orderArray.add(foodID);
			sidePool.remove(((int) randomIndex));
		}
		return orderArray;
	}
}