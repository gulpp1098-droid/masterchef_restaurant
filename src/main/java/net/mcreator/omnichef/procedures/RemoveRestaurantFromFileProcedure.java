package net.mcreator.omnichef.procedures;

import net.minecraft.world.level.LevelAccessor;

import net.mcreator.omnichef.network.OmnichefModVariables;

import java.io.IOException;
import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;

public class RemoveRestaurantFromFileProcedure {
	public static boolean execute(LevelAccessor world, double restaurantID) {
		File ListOfRestaurants = new File("");
		boolean restaurantsSaved = false;
		boolean foodSaved = false;
		boolean clientsSaved = false;
		com.google.gson.JsonArray restaurantsArray = new com.google.gson.JsonArray();
		com.google.gson.JsonArray foodArray = new com.google.gson.JsonArray();
		com.google.gson.JsonArray clientsArray = new com.google.gson.JsonArray();
		com.google.gson.JsonObject restaurantData = new com.google.gson.JsonObject();
		com.google.gson.JsonObject foodData = new com.google.gson.JsonObject();
		com.google.gson.JsonObject clientData = new com.google.gson.JsonObject();
		com.google.gson.JsonObject foodBackup = new com.google.gson.JsonObject();
		com.google.gson.JsonObject restaurantsBackup = new com.google.gson.JsonObject();
		com.google.gson.JsonObject clientsBackup = new com.google.gson.JsonObject();
		double restaurantIndex = 0;
		double foodIndex = 0;
		double clientsIndex = 0;
		restaurantData = ReadRestaurantsDatabaseProcedure.execute(world);
		ListOfRestaurants = new File(OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path, File.separator + OmnichefModVariables.MapVariables.get(world).RestaurantFood_File_Name);
		{
			try {
				BufferedReader bufferedReader = new BufferedReader(new FileReader(ListOfRestaurants));
				StringBuilder jsonstringbuilder = new StringBuilder();
				String line;
				while ((line = bufferedReader.readLine()) != null) {
					jsonstringbuilder.append(line);
				}
				bufferedReader.close();
				foodData = new com.google.gson.Gson().fromJson(jsonstringbuilder.toString(), com.google.gson.JsonObject.class);
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		clientData = ReadClientsDatabaseProcedure.execute(world);
		restaurantsArray = restaurantData.get("restaurants").getAsJsonArray();
		foodArray = foodData.get("restaurants").getAsJsonArray();
		clientsArray = clientData.get("restaurants").getAsJsonArray();
		restaurantIndex = FindRestaurantIndexInArrayProcedure.execute(restaurantsArray, restaurantID);
		foodIndex = FindRestaurantIndexInArrayProcedure.execute(foodArray, restaurantID);
		clientsIndex = FindRestaurantIndexInArrayProcedure.execute(clientsArray, restaurantID);
		if (restaurantIndex < 0) {
			return false;
		}
		restaurantsBackup = ReadRestaurantsDatabaseProcedure.execute(world);
		{
			try {
				BufferedReader bufferedReader = new BufferedReader(new FileReader(ListOfRestaurants));
				StringBuilder jsonstringbuilder = new StringBuilder();
				String line;
				while ((line = bufferedReader.readLine()) != null) {
					jsonstringbuilder.append(line);
				}
				bufferedReader.close();
				foodBackup = new com.google.gson.Gson().fromJson(jsonstringbuilder.toString(), com.google.gson.JsonObject.class);
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		clientsBackup = ReadClientsDatabaseProcedure.execute(world);
		restaurantsArray.remove(((int) restaurantIndex));
		restaurantData.add("restaurants", restaurantsArray);
		if (foodIndex >= 0) {
			foodArray.remove(((int) foodIndex));
			foodData.add("restaurants", foodArray);
		}
		if (clientsIndex >= 0) {
			clientsArray.remove(((int) clientsIndex));
			clientData.add("restaurants", clientsArray);
		}
		clientsSaved = SaveJsonAtomicallyProcedure.execute(clientData, OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path, OmnichefModVariables.MapVariables.get(world).ClientsDatabase_File_Name);
		if (!clientsSaved) {
			return false;
		}
		foodSaved = SaveJsonAtomicallyProcedure.execute(foodData, OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path, OmnichefModVariables.MapVariables.get(world).RestaurantFood_File_Name);
		if (!foodSaved) {
			SaveJsonAtomicallyProcedure.execute(clientsBackup, OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path, OmnichefModVariables.MapVariables.get(world).ClientsDatabase_File_Name);
			return false;
		}
		restaurantsSaved = SaveJsonAtomicallyProcedure.execute(restaurantData, OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path, OmnichefModVariables.MapVariables.get(world).Restaurant_File_Name);
		if (!restaurantsSaved) {
			SaveJsonAtomicallyProcedure.execute(clientsBackup, OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path, OmnichefModVariables.MapVariables.get(world).ClientsDatabase_File_Name);
			SaveJsonAtomicallyProcedure.execute(foodBackup, OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path, OmnichefModVariables.MapVariables.get(world).RestaurantFood_File_Name);
			return false;
		}
		return true;
	}
}