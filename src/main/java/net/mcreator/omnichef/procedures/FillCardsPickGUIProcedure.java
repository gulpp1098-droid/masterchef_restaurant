package net.mcreator.omnichef.procedures;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.component.DataComponents;

import net.mcreator.omnichef.network.OmnichefModVariables;
import net.mcreator.omnichef.init.OmnichefModMenus;

public class FillCardsPickGUIProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		String Food1 = "";
		String Food2 = "";
		String Food3 = "";
		String cardsKey = "";
		Entity player = null;
		double restaurantID = 0;
		double tierCount = 0;
		double recipeTier = 0;
		double restaurantIndex = 0;
		double foodStage = 0;
		com.google.gson.JsonArray pendingCards = new com.google.gson.JsonArray();
		com.google.gson.JsonArray discoveredItems = new com.google.gson.JsonArray();
		com.google.gson.JsonArray availableInputs = new com.google.gson.JsonArray();
		ItemStack card1 = ItemStack.EMPTY;
		ItemStack card2 = ItemStack.EMPTY;
		ItemStack card3 = ItemStack.EMPTY;
		com.google.gson.JsonObject databaseObject = new com.google.gson.JsonObject();
		com.google.gson.JsonObject cardsStats = new com.google.gson.JsonObject();
		player = entity;
		restaurantID = player.getData(OmnichefModVariables.PLAYER_VARIABLES).Restaurant_ID;
		if (player instanceof Player _player && _player.containerMenu instanceof OmnichefModMenus.MenuAccessor _menu) {
			ItemStack _displayStack0 = new ItemStack(Blocks.AIR).copy();
			_menu.sendMenuStateUpdate(_player, 3, Integer.toString(0), _displayStack0, true);
			ItemStack _displayStack1 = new ItemStack(Blocks.AIR).copy();
			_menu.sendMenuStateUpdate(_player, 3, Integer.toString(1), _displayStack1, true);
			ItemStack _displayStack2 = new ItemStack(Blocks.AIR).copy();
			_menu.sendMenuStateUpdate(_player, 3, Integer.toString(2), _displayStack2, true);
		}
		if ((entity.getData(OmnichefModVariables.PLAYER_VARIABLES).FoodUnlockGroup).equals("FOOD")) {
			cardsKey = "pending_food_cards";
		} else {
			cardsKey = "pending_ingredient_cards";
		}
		pendingCards = GetRestaurantArrayParameterProcedure.execute(RestaurantIndexSearchByIDProcedure.execute(world, restaurantID), "restaurants", cardsKey, OmnichefModVariables.MapVariables.get(world).RestaurantFood_File_Name,
				OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path);
		tierCount = GetFoodListTierCountProcedure.execute(world);
		if ((entity.getData(OmnichefModVariables.PLAYER_VARIABLES).FoodUnlockGroup).equals("INGREDIENT")) {
			databaseObject = ReadFoodDatabaseProcedure.execute(world);
			discoveredItems = GetDiscoveredItemsProcedure.execute(world, entity);
			availableInputs = GetAvailableRecipeInputsProcedure.execute(discoveredItems, databaseObject);
			restaurantIndex = RestaurantIndexSearchByIDProcedure.execute(world, restaurantID);
			foodStage = GetRestaurantNumberParameterProcedure.execute(restaurantIndex, "restaurants", OmnichefModVariables.MapVariables.get(world).RestaurantFood_File_Name, OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path,
					"food_stage_tier");
		}
		if (pendingCards.size() > 0) {
			Food1 = pendingCards.get((int) 0).getAsString();
			card1 = new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.parse((Food1).toLowerCase(java.util.Locale.ENGLISH)))).copy();
			recipeTier = GetFoodTierFromIDProcedure.execute(world, Food1);
			{
				final String _tagName = "RecipeTier";
				final double _tagValue = GetFoodTierFromIDProcedure.execute(world, Food1);
				CustomData.update(DataComponents.CUSTOM_DATA, card1, tag -> tag.putDouble(_tagName, _tagValue));
			}
			{
				final String _tagName = "RecipeCardTextureIndex";
				final double _tagValue = Math.round((recipeTier * 9) / Math.max(1, tierCount - 1));
				CustomData.update(DataComponents.CUSTOM_DATA, card1, tag -> tag.putDouble(_tagName, _tagValue));
			}
			if ((entity.getData(OmnichefModVariables.PLAYER_VARIABLES).FoodUnlockGroup).equals("INGREDIENT")) {
				cardsStats = GetIngredientCardStatsProcedure.execute(availableInputs, discoveredItems, databaseObject, foodStage, "Food1");
				{
					final String _tagName = "RelatedCount";
					final double _tagValue = cardsStats.get("related").getAsDouble();
					CustomData.update(DataComponents.CUSTOM_DATA, card1, tag -> tag.putDouble(_tagName, _tagValue));
				}
				{
					final String _tagName = "nlocksCount";
					final double _tagValue = cardsStats.get("unlocks").getAsDouble();
					CustomData.update(DataComponents.CUSTOM_DATA, card1, tag -> tag.putDouble(_tagName, _tagValue));
				}
			}
			if (player instanceof Player _player && _player.containerMenu instanceof OmnichefModMenus.MenuAccessor _menu) {
				ItemStack _displayStack12 = card1.copy();
				_menu.sendMenuStateUpdate(_player, 3, Integer.toString(0), _displayStack12, true);
			}
		}
		if (pendingCards.size() > 1) {
			Food2 = pendingCards.get((int) 1).getAsString();
			card2 = new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.parse((Food2).toLowerCase(java.util.Locale.ENGLISH)))).copy();
			recipeTier = GetFoodTierFromIDProcedure.execute(world, Food2);
			{
				final String _tagName = "RecipeTier";
				final double _tagValue = GetFoodTierFromIDProcedure.execute(world, Food2);
				CustomData.update(DataComponents.CUSTOM_DATA, card2, tag -> tag.putDouble(_tagName, _tagValue));
			}
			{
				final String _tagName = "RecipeCardTextureIndex";
				final double _tagValue = Math.round((recipeTier * 9) / Math.max(1, tierCount - 1));
				CustomData.update(DataComponents.CUSTOM_DATA, card2, tag -> tag.putDouble(_tagName, _tagValue));
			}
			if ((entity.getData(OmnichefModVariables.PLAYER_VARIABLES).FoodUnlockGroup).equals("INGREDIENT")) {
				cardsStats = GetIngredientCardStatsProcedure.execute(availableInputs, discoveredItems, databaseObject, foodStage, "Food2");
				{
					final String _tagName = "RelatedCount";
					final double _tagValue = cardsStats.get("related").getAsDouble();
					CustomData.update(DataComponents.CUSTOM_DATA, card2, tag -> tag.putDouble(_tagName, _tagValue));
				}
				{
					final String _tagName = "nlocksCount";
					final double _tagValue = cardsStats.get("unlocks").getAsDouble();
					CustomData.update(DataComponents.CUSTOM_DATA, card2, tag -> tag.putDouble(_tagName, _tagValue));
				}
			}
			if (player instanceof Player _player && _player.containerMenu instanceof OmnichefModMenus.MenuAccessor _menu) {
				ItemStack _displayStack22 = card2.copy();
				_menu.sendMenuStateUpdate(_player, 3, Integer.toString(1), _displayStack22, true);
			}
		}
		if (pendingCards.size() > 2) {
			Food3 = pendingCards.get((int) 2).getAsString();
			card3 = new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.parse((Food3).toLowerCase(java.util.Locale.ENGLISH)))).copy();
			recipeTier = GetFoodTierFromIDProcedure.execute(world, Food3);
			{
				final String _tagName = "RecipeTier";
				final double _tagValue = GetFoodTierFromIDProcedure.execute(world, Food3);
				CustomData.update(DataComponents.CUSTOM_DATA, card3, tag -> tag.putDouble(_tagName, _tagValue));
			}
			{
				final String _tagName = "RecipeCardTextureIndex";
				final double _tagValue = Math.round((recipeTier * 9) / Math.max(1, tierCount - 1));
				CustomData.update(DataComponents.CUSTOM_DATA, card3, tag -> tag.putDouble(_tagName, _tagValue));
			}
			if ((entity.getData(OmnichefModVariables.PLAYER_VARIABLES).FoodUnlockGroup).equals("INGREDIENT")) {
				cardsStats = GetIngredientCardStatsProcedure.execute(availableInputs, discoveredItems, databaseObject, foodStage, "Food3");
				{
					final String _tagName = "RelatedCount";
					final double _tagValue = cardsStats.get("related").getAsDouble();
					CustomData.update(DataComponents.CUSTOM_DATA, card3, tag -> tag.putDouble(_tagName, _tagValue));
				}
				{
					final String _tagName = "nlocksCount";
					final double _tagValue = cardsStats.get("unlocks").getAsDouble();
					CustomData.update(DataComponents.CUSTOM_DATA, card3, tag -> tag.putDouble(_tagName, _tagValue));
				}
			}
			if (player instanceof Player _player && _player.containerMenu instanceof OmnichefModMenus.MenuAccessor _menu) {
				ItemStack _displayStack32 = card3.copy();
				_menu.sendMenuStateUpdate(_player, 3, Integer.toString(2), _displayStack32, true);
			}
		}
	}
}