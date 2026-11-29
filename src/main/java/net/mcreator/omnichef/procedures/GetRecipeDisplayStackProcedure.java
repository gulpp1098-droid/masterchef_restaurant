package net.mcreator.omnichef.procedures;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;

public class GetRecipeDisplayStackProcedure {
	public static ItemStack execute(LevelAccessor world, com.google.gson.JsonObject displayData) {
		if (displayData == null)
			return ItemStack.EMPTY;
		com.google.gson.JsonObject displayObject = new com.google.gson.JsonObject();
		ItemStack displayStack = ItemStack.EMPTY;
		displayStack = new ItemStack(Blocks.AIR).copy();
		if (!world.isClientSide()) {
			displayObject = displayData;
			try {
				var stackData = new com.google.gson.JsonObject();
				stackData.add("id", displayObject.get("id"));
				stackData.addProperty("count", displayObject.has("count") ? displayObject.get("count").getAsInt() : 1);
				if (displayObject.has("components")) {
					stackData.add("components", displayObject.get("components"));
				}
				displayStack = net.minecraft.world.item.ItemStack.CODEC.parse(net.minecraft.resources.RegistryOps.create(com.mojang.serialization.JsonOps.INSTANCE, world.registryAccess()), stackData).result()
						.orElse(net.minecraft.world.item.ItemStack.EMPTY);
			} catch (RuntimeException ignored) {
				displayStack = net.minecraft.world.item.ItemStack.EMPTY;
			}
		}
		return displayStack;
	}
}