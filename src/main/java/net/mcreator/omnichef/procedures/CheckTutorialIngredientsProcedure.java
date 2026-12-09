package net.mcreator.omnichef.procedures;

import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;

import net.mcreator.omnichef.network.OmnichefModVariables;

import javax.annotation.Nullable;

@EventBusSubscriber
public class CheckTutorialIngredientsProcedure {
	@SubscribeEvent
	public static void onPlayerTick(PlayerTickEvent.Post event) {
		execute(event, event.getEntity().level(), event.getEntity());
	}

	public static void execute(LevelAccessor world, Entity entity) {
		execute(null, world, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		com.google.gson.JsonArray array = new com.google.gson.JsonArray();
		boolean hasItems = false;
		double index = 0;
		if (!world.isClientSide()) {
			if (world.dayTime() % 20 == 0) {
				if (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialStep == 7 && entity.getData(OmnichefModVariables.PLAYER_VARIABLES).TutorialActive) {
					if (RestaurantIndexSearchByIDProcedure.execute(world, entity.getData(OmnichefModVariables.PLAYER_VARIABLES).Restaurant_ID) >= 7) {
						array = GetRestaurantArrayParameterProcedure.execute(RestaurantIndexSearchByIDProcedure.execute(world, entity.getData(OmnichefModVariables.PLAYER_VARIABLES).Restaurant_ID), "restaurants", "next_menu",
								OmnichefModVariables.MapVariables.get(world).Restaurant_File_Name, OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path);
						if (array.size() > 0) {
							hasItems = true;
							for (int _i1 = 0; _i1 < (int) array.size(); _i1++) {
								if (!hasEntityInInventory(entity, new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.parse((array.get((int) index).getAsString()).toLowerCase(java.util.Locale.ENGLISH)))))) {
									hasItems = false;
									index = index + 1;
								}
							}
							if (hasItems) {
								CompleteTutorialStepProcedure.execute(entity, 7);
							}
						}
					}
				}
			}
		}
	}

	private static boolean hasEntityInInventory(Entity entity, ItemStack itemstack) {
		if (entity instanceof Player player)
			return player.getInventory().contains(stack -> !stack.isEmpty() && ItemStack.isSameItem(stack, itemstack));
		return false;
	}
}