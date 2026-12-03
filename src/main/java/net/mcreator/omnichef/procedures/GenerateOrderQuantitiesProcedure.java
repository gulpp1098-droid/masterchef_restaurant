package net.mcreator.omnichef.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;

public class GenerateOrderQuantitiesProcedure {
	public static com.google.gson.JsonArray execute(com.google.gson.JsonArray orderArray, com.google.gson.JsonObject databaseObject, boolean isCritic) {
		if (orderArray == null || databaseObject == null)
			return new com.google.gson.JsonArray();
		com.google.gson.JsonObject databaseObj = new com.google.gson.JsonObject();
		com.google.gson.JsonObject quantities = new com.google.gson.JsonObject();
		com.google.gson.JsonObject quantityLimits = new com.google.gson.JsonObject();
		com.google.gson.JsonObject foodWeights = new com.google.gson.JsonObject();
		com.google.gson.JsonArray quantityArray = new com.google.gson.JsonArray();
		com.google.gson.JsonArray orderArr = new com.google.gson.JsonArray();
		String foodID = "";
		double index = 0;
		double score = 0;
		double maxQuantity = 0;
		double extraPortions = 0;
		double totalWeight = 0;
		double runningWeight = 0;
		double weight = 0;
		double randomWeight = 0;
		double quantity = 0;
		orderArr = orderArray;
		databaseObj = databaseObject;
		for (int _i1 = 0; _i1 < (int) orderArr.size(); _i1++) {
			foodID = orderArr.get((int) index).getAsString();
			score = GetFoodScoreByIDProcedure.execute(databaseObj, foodID);
			maxQuantity = Math.min(8, new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.parse((foodID).toLowerCase(java.util.Locale.ENGLISH)))).getMaxStackSize());
			quantities.addProperty(foodID, 1);
			quantityLimits.addProperty(foodID, maxQuantity);
			foodWeights.addProperty(foodID, (1 / Math.sqrt(Math.max(1, score))));
			index = index + 1;
		}
		if (isCritic) {
			extraPortions = Math.max(Mth.nextInt(RandomSource.create(), 0, 7), Mth.nextInt(RandomSource.create(), 0, 7));
		} else {
			extraPortions = Math.min(Mth.nextInt(RandomSource.create(), 0, 7), Mth.nextInt(RandomSource.create(), 0, 7));
		}
		for (int _i1 = 0; _i1 < (int) extraPortions; _i1++) {
			totalWeight = 0;
			index = 0;
			for (int _i2 = 0; _i2 < (int) orderArr.size(); _i2++) {
				foodID = orderArr.get((int) index).getAsString();
				quantity = quantities.get(foodID).getAsDouble();
				if (quantity < quantityLimits.get(foodID).getAsDouble()) {
					weight = foodWeights.get(foodID).getAsDouble() / quantity;
					totalWeight = totalWeight + weight;
				}
				index = index + 1;
			}
			if (totalWeight <= 0) {
				break;
			}
			randomWeight = Math.random() * totalWeight;
			runningWeight = 0;
			index = 0;
			for (int _i2 = 0; _i2 < (int) orderArr.size(); _i2++) {
				foodID = orderArr.get((int) index).getAsString();
				quantity = quantities.get(foodID).getAsDouble();
				if (quantity < quantityLimits.get(foodID).getAsDouble()) {
					weight = foodWeights.get(foodID).getAsDouble() / quantity;
					runningWeight = runningWeight + weight;
					if (randomWeight < runningWeight) {
						quantities.addProperty(foodID, (quantity + 1));
						break;
					}
				}
				index = index + 1;
			}
		}
		index = 0;
		for (int _i1 = 0; _i1 < (int) orderArr.size(); _i1++) {
			foodID = orderArr.get((int) index).getAsString();
			quantity = quantities.get(foodID).getAsDouble();
			quantityArray.add(quantity);
			index = index + 1;
		}
		return quantityArray;
	}
}