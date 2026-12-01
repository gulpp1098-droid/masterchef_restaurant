package net.mcreator.omnichef.procedures;

import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.Entity;
import net.minecraft.commands.CommandSourceStack;

import net.mcreator.omnichef.network.OmnichefModVariables;

import java.lang.reflect.Array;

import java.io.File;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.arguments.DoubleArgumentType;

public class DebugRemoveRestaurantProcedure {
	public static void execute(LevelAccessor world, CommandContext<CommandSourceStack> arguments) {
		File ListOfRestaurants = new File("");
		boolean found = false;
		boolean saveSuccessful = false;
		com.google.gson.JsonArray Array = new com.google.gson.JsonArray();
		com.google.gson.JsonObject Object = new com.google.gson.JsonObject();
		com.google.gson.JsonObject RestaurantObject = new com.google.gson.JsonObject();
		com.google.gson.JsonObject RestaurantFound = new com.google.gson.JsonObject();
		double Array_ID = 0;
		double Restaurant_ID = 0;
		double index = 0;
		double foundIndex = 0;
		Entity owner = null;
		if (!world.isClientSide()) {
			if (Level.OVERWORLD == (world instanceof Level _lvl ? _lvl.dimension() : (world instanceof WorldGenLevel _wgl ? _wgl.getLevel().dimension() : Level.OVERWORLD))) {
				if (OmnichefModVariables.MapVariables.get(world).ModDataReady) {
					RemoveRestaurantFromFileProcedure.execute(world, DoubleArgumentType.getDouble(arguments, "Restaurant_ID"));
				}
			}
		}
	}
}