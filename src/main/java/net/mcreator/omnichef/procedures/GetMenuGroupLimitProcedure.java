package net.mcreator.omnichef.procedures;

public class GetMenuGroupLimitProcedure {
	public static double execute(double restaurantLevel, String groupName) {
		if (groupName == null)
			return 0;
		if ((groupName).equals("foods")) {
			if (restaurantLevel < 10) {
				return 3;
			} else if (restaurantLevel < 30) {
				return 5;
			} else if (restaurantLevel < 50) {
				return 7;
			} else if (restaurantLevel < 70) {
				return 9;
			} else if (restaurantLevel < 90) {
				return 11;
			}
			return 12;
		} else if ((groupName).equals("ingredients")) {
			if (restaurantLevel < 10) {
				return 3;
			} else if (restaurantLevel < 30) {
				return 4;
			} else if (restaurantLevel < 50) {
				return 5;
			} else if (restaurantLevel < 70) {
				return 6;
			} else if (restaurantLevel < 90) {
				return 7;
			}
			return 8;
		}
		return 0;
	}
}