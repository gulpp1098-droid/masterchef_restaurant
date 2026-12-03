package net.mcreator.omnichef.procedures;

import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;

public class GetRandomOrderItemIndexProcedure {
	public static double execute(com.google.gson.JsonArray itemPool, com.google.gson.JsonObject databaseObject, boolean isCritic) {
		if (itemPool == null || databaseObject == null)
			return 0;
		com.google.gson.JsonObject databaseObj = new com.google.gson.JsonObject();
		com.google.gson.JsonArray itemPoolArr = new com.google.gson.JsonArray();
		double firstIndex = 0;
		double secondIndex = 0;
		double firstTier = 0;
		double secondTier = 0;
		databaseObj = databaseObject;
		itemPoolArr = itemPool;
		if (itemPoolArr.size() == 0) {
			return -1;
		}
		firstIndex = Mth.nextInt(RandomSource.create(), 0, (int) (itemPoolArr.size() - 1));
		if (isCritic) {
			secondIndex = Mth.nextInt(RandomSource.create(), 0, (int) (itemPoolArr.size() - 1));
			firstTier = GetFoodTierByIDProcedure.execute(databaseObj, itemPoolArr.get((int) firstIndex).getAsString());
			secondTier = GetFoodTierByIDProcedure.execute(databaseObj, itemPoolArr.get((int) secondIndex).getAsString());
			if (secondIndex > firstIndex) {
				return secondIndex;
			}
		}
		return firstIndex;
	}
}