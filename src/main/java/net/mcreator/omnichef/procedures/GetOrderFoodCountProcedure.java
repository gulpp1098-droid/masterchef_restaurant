package net.mcreator.omnichef.procedures;

import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;

public class GetOrderFoodCountProcedure {
	public static double execute(double availableFoods, double availableSides, double orderSize) {
		double foodCount = 0;
		if (orderSize == 1) {
			if (Mth.nextInt(RandomSource.create(), 1, 100) <= 60) {
				foodCount = 1;
			} else {
				foodCount = 0;
			}
		} else if (orderSize == 2) {
			foodCount = 1;
		} else if (orderSize == 3) {
			foodCount = Mth.nextInt(RandomSource.create(), 1, 2);
		} else if (orderSize == 4) {
			foodCount = Mth.nextInt(RandomSource.create(), 2, 3);
		} else if (orderSize == 5) {
			foodCount = Mth.nextInt(RandomSource.create(), 3, 4);
		} else if (orderSize == 6) {
			foodCount = Mth.nextInt(RandomSource.create(), 3, 4);
		}
		foodCount = Math.min(foodCount, availableFoods);
		foodCount = Math.max(foodCount, orderSize - availableSides);
		return foodCount;
	}
}