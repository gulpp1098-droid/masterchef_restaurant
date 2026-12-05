package net.mcreator.omnichef.procedures;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;

import net.mcreator.omnichef.network.OmnichefModVariables;
import net.mcreator.omnichef.init.OmnichefModMenus;

public class FillChefsDiaryItemDetailProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		com.google.gson.JsonObject databaseObject = new com.google.gson.JsonObject();
		com.google.gson.JsonObject foodObject = new com.google.gson.JsonObject();
		com.google.gson.JsonObject recipeObject = new com.google.gson.JsonObject();
		com.google.gson.JsonObject displaySlot = new com.google.gson.JsonObject();
		com.google.gson.JsonObject alternativeData = new com.google.gson.JsonObject();
		com.google.gson.JsonObject selectedDisplayData = new com.google.gson.JsonObject();
		com.google.gson.JsonObject componentsObject = new com.google.gson.JsonObject();
		com.google.gson.JsonObject potionObject = new com.google.gson.JsonObject();
		String foodID = "";
		String role = "";
		String unlockedKey = "";
		String candidateID = "";
		String slotKind = "";
		String stationsText = "";
		String stationID = "";
		ItemStack displayStack = ItemStack.EMPTY;
		double tier = 0;
		double restaurantIndex = 0;
		double index = 0;
		double slotIndex = 0;
		double alternativeIndex = 0;
		double stationIndex = 0;
		double ingredientStage = 0;
		double foodStage = 0;
		double itemState = 0;
		double bestPriority = 0;
		double candidatePriority = 0;
		com.google.gson.JsonArray unlockedArray = new com.google.gson.JsonArray();
		com.google.gson.JsonArray recipes = new com.google.gson.JsonArray();
		com.google.gson.JsonArray ingredientSlots = new com.google.gson.JsonArray();
		com.google.gson.JsonArray alternatives = new com.google.gson.JsonArray();
		com.google.gson.JsonArray availableInputs = new com.google.gson.JsonArray();
		com.google.gson.JsonArray discoveredItems = new com.google.gson.JsonArray();
		com.google.gson.JsonArray displaySlots = new com.google.gson.JsonArray();
		com.google.gson.JsonArray stations = new com.google.gson.JsonArray();
		boolean isUnlocked = false;
		boolean slotAvailable = false;
		boolean isWaterBottle = false;
		boolean candidateAvailable = false;
		if (!world.isClientSide()) {
			foodID = entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiarySelectedItem;
			databaseObject = ReadFoodDatabaseProcedure.execute(world);
			foodObject = GetDiaryItemDataProcedure.execute(databaseObject, foodID);
			if (foodObject.has("id")) {
				displayStack = new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.parse((foodID).toLowerCase(java.util.Locale.ENGLISH)))).copy();
				role = foodObject.get("role").getAsString();
				if ((role).equals("INTERMEDIATE")) {
					if (entity instanceof Player _guiToolsLabelPlayer4 && _guiToolsLabelPlayer4.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu4) {
						_guiToolsLabelMenu4.sendMenuStateUpdate(_guiToolsLabelPlayer4, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_text_label_copy", ""), java.util.Objects.toString("Intermediate", ""), true);
					}
				} else {
					tier = foodObject.get("tier").getAsDouble();
					if (entity instanceof Player _guiToolsLabelPlayer7 && _guiToolsLabelPlayer7.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu7) {
						_guiToolsLabelMenu7.sendMenuStateUpdate(_guiToolsLabelPlayer7, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_text_label_copy", ""), java.util.Objects.toString(("Tier " + (int) tier + " - " + role), ""),
								true);
					}
				}
				if (entity instanceof Player _player && _player.containerMenu instanceof OmnichefModMenus.MenuAccessor _menu) {
					ItemStack _displayStack8 = displayStack.copy();
					_menu.sendMenuStateUpdate(_player, 3, Integer.toString(0), _displayStack8, true);
				}
				if (entity instanceof Player _guiToolsLabelPlayer11 && _guiToolsLabelPlayer11.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu11) {
					_guiToolsLabelMenu11.sendMenuStateUpdate(_guiToolsLabelPlayer11, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_text_label", ""), java.util.Objects
							.toString(((displayStack.getDisplayName().getString()).substring((int) (displayStack.getDisplayName().getString()).indexOf("[") + "[".length(), (int) (displayStack.getDisplayName().getString()).indexOf("]"))), ""), true);
				}
				restaurantIndex = RestaurantIndexSearchByIDProcedure.execute(world, entity.getData(OmnichefModVariables.PLAYER_VARIABLES).Restaurant_ID);
				discoveredItems = GetDiscoveredItemsProcedure.execute(world, entity);
				availableInputs = GetAvailableRecipeInputsProcedure.execute(discoveredItems, databaseObject);
				ingredientStage = -1;
				foodStage = -1;
				if (restaurantIndex >= 0) {
					ingredientStage = GetRestaurantNumberParameterProcedure.execute(restaurantIndex, "restaurants", OmnichefModVariables.MapVariables.get(world).RestaurantFood_File_Name,
							OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path, "ingredient_stage_tier");
					foodStage = GetRestaurantNumberParameterProcedure.execute(restaurantIndex, "restaurants", OmnichefModVariables.MapVariables.get(world).RestaurantFood_File_Name, OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path,
							"food_stage_tier");
				}
				if ((role).equals("INTERMEDIATE")) {
					if (IsRecipeInputAvailableProcedure.execute(availableInputs, databaseObject, foodID)) {
						if (entity instanceof Player _guiToolsLabelPlayer12 && _guiToolsLabelPlayer12.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu12) {
							_guiToolsLabelMenu12.sendMenuStateUpdate(_guiToolsLabelPlayer12, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_text_label_copy_copy", ""), java.util.Objects.toString("\u00A72Available", ""), true);
						}
					} else {
						if (entity instanceof Player _guiToolsLabelPlayer13 && _guiToolsLabelPlayer13.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu13) {
							_guiToolsLabelMenu13.sendMenuStateUpdate(_guiToolsLabelPlayer13, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_text_label_copy_copy", ""),
									java.util.Objects.toString("\u00A74Missing ingredients", ""), true);
						}
					}
				} else {
					itemState = GetDiaryItemStateProcedure.execute(availableInputs, databaseObject, foodStage, ingredientStage, foodID);
					if (itemState == 3) {
						if (entity instanceof Player _guiToolsLabelPlayer14 && _guiToolsLabelPlayer14.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu14) {
							_guiToolsLabelMenu14.sendMenuStateUpdate(_guiToolsLabelPlayer14, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_text_label_copy_copy", ""), java.util.Objects.toString("\u00A72Discovered", ""), true);
						}
					} else if (itemState == 1) {
						if (entity instanceof Player _guiToolsLabelPlayer15 && _guiToolsLabelPlayer15.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu15) {
							_guiToolsLabelMenu15.sendMenuStateUpdate(_guiToolsLabelPlayer15, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_text_label_copy_copy", ""), java.util.Objects.toString("\u00A76Unlockable", ""), true);
						}
					} else {
						if (entity instanceof Player _guiToolsLabelPlayer16 && _guiToolsLabelPlayer16.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu16) {
							_guiToolsLabelMenu16.sendMenuStateUpdate(_guiToolsLabelPlayer16, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_text_label_copy_copy", ""), java.util.Objects.toString("\u00A74Locked", ""), true);
						}
					}
				}
				if (foodObject.get("can_serve").getAsBoolean()) {
					if (entity instanceof Player _guiToolsLabelPlayer18 && _guiToolsLabelPlayer18.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu18) {
						_guiToolsLabelMenu18.sendMenuStateUpdate(_guiToolsLabelPlayer18, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_text_label_copy_copy_copy_copy", ""), java.util.Objects.toString("Can be served", ""),
								true);
					}
				} else {
					if (entity instanceof Player _guiToolsLabelPlayer19 && _guiToolsLabelPlayer19.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu19) {
						_guiToolsLabelMenu19.sendMenuStateUpdate(_guiToolsLabelPlayer19, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_text_label_copy_copy_copy_copy", ""),
								java.util.Objects.toString("Cooking ingredient only", ""), true);
					}
				}
				recipes = foodObject.get("recipes").getAsJsonArray();
				slotIndex = 1;
				for (int _i1 = 0; _i1 < 9; _i1++) {
					if (entity instanceof Player _player && _player.containerMenu instanceof OmnichefModMenus.MenuAccessor _menu) {
						ItemStack _displayStack21 = new ItemStack(Blocks.AIR).copy();
						_menu.sendMenuStateUpdate(_player, 3, Integer.toString((int) slotIndex), _displayStack21, true);
						ItemStack _displayStack22 = new ItemStack(Blocks.AIR).copy();
						_menu.sendMenuStateUpdate(_player, 3, Integer.toString((int) (slotIndex + 14)), _displayStack22, true);
					}
					slotIndex = slotIndex + 1;
				}
				if (entity instanceof Player _guiToolsLabelPlayer23 && _guiToolsLabelPlayer23.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu23) {
					String _guiToolsTextId23 = java.util.Objects.toString("recipe_stations", "");
					String _guiToolsTextValue23 = java.util.Objects.toString("Requires: -", "");
					_guiToolsLabelMenu23.sendMenuStateUpdate(_guiToolsLabelPlayer23, 0, "gui_tools:sized:" + _guiToolsTextId23, _guiToolsTextValue23, true);
					_guiToolsLabelMenu23.sendMenuStateUpdate(_guiToolsLabelPlayer23, 0, "gui_tools:multiline:" + _guiToolsTextId23, _guiToolsTextValue23, true);
				}
				if (recipes.size() > 0) {
					recipeObject = GetFoodRecipeFromDataProcedure.execute(foodObject, entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryRecipeIndex);
					if (recipeObject.has("displayStations")) {
						stations = recipeObject.get("displayStations").getAsJsonArray();
						stationsText = "Requires: ";
						stationIndex = 0;
						for (int _i1 = 0; _i1 < (int) stations.size(); _i1++) {
							if (stationIndex > 0) {
								stationsText = stationsText + ", ";
							}
							stationID = stations.get((int) stationIndex).getAsString();
							stationsText = stationsText + ""
									+ (new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.parse((stationID).toLowerCase(java.util.Locale.ENGLISH)))).getDisplayName().getString()).substring(
											(int) (new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.parse((stationID).toLowerCase(java.util.Locale.ENGLISH)))).getDisplayName().getString()).indexOf("[") + "[".length(),
											(int) (new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.parse((stationID).toLowerCase(java.util.Locale.ENGLISH)))).getDisplayName().getString()).indexOf("]"));
							stationIndex = stationIndex + 1;
						}
						if (entity instanceof Player _guiToolsLabelPlayer32 && _guiToolsLabelPlayer32.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu32) {
							String _guiToolsTextId32 = java.util.Objects.toString("recipe_stations", "");
							String _guiToolsTextValue32 = java.util.Objects.toString(stationsText, "");
							_guiToolsLabelMenu32.sendMenuStateUpdate(_guiToolsLabelPlayer32, 0, "gui_tools:sized:" + _guiToolsTextId32, _guiToolsTextValue32, true);
							_guiToolsLabelMenu32.sendMenuStateUpdate(_guiToolsLabelPlayer32, 0, "gui_tools:multiline:" + _guiToolsTextId32, _guiToolsTextValue32, true);
						}
					}
					displaySlots = GetRecipeDisplaySlotsProcedure.execute(recipeObject);
					slotIndex = 0;
					for (int _i1 = 0; _i1 < (int) Math.min(displaySlots.size(), 9); _i1++) {
						displaySlot = displaySlots.get((int) slotIndex).getAsJsonObject();
						slotKind = displaySlot.get("kind").getAsString();
						alternatives = displaySlot.get("alternatives").getAsJsonArray();
						if (alternatives.size() > 0) {
							selectedDisplayData = alternatives.get((int) 0).getAsJsonObject();
							slotAvailable = false;
							alternativeIndex = 0;
							bestPriority = -1;
							for (int _i2 = 0; _i2 < (int) alternatives.size(); _i2++) {
								alternativeData = alternatives.get((int) alternativeIndex).getAsJsonObject();
								candidateID = alternativeData.get("id").getAsString();
								isWaterBottle = false;
								if ((candidateID).equals("minecraft:potion")) {
									if (alternativeData.has("components")) {
										componentsObject = alternativeData.get("components").getAsJsonObject();
										if (componentsObject.has("minecraft:potion_contents")) {
											potionObject = componentsObject.get("minecraft:potion_contents").getAsJsonObject();
											if (potionObject.has("potion")) {
												if ((potionObject.get("potion").getAsString()).equals("minecraft:water")) {
													isWaterBottle = true;
												}
											}
										}
									}
								}
								candidateAvailable = (slotKind).equals("equipment") || (slotKind).equals("container") || isWaterBottle || IsRecipeInputAvailableProcedure.execute(availableInputs, databaseObject, candidateID);
								candidatePriority = 0;
								if (candidateAvailable) {
									candidatePriority = candidatePriority + 1;
								}
								if (!(entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryRelatedSourceID).equals("")) {
									if ((GetFoodDiscoveryIDProcedure.execute(databaseObject, candidateID)).equals(GetFoodDiscoveryIDProcedure.execute(databaseObject, entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryRelatedSourceID))) {
										candidatePriority = candidatePriority + 2;
									}
									if ((entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryRelatedSourceID).equals(candidateID)) {
										candidatePriority = candidatePriority + 4;
									}
								}
								if (candidatePriority > bestPriority) {
									bestPriority = candidatePriority;
									selectedDisplayData = alternativeData;
									slotAvailable = candidateAvailable;
								}
								alternativeIndex = alternativeIndex + 1;
							}
							if (slotAvailable) {
								if (entity instanceof Player _player && _player.containerMenu instanceof OmnichefModMenus.MenuAccessor _menu) {
									ItemStack _displayStack48 = GetRecipeDisplayStackProcedure.execute(world, selectedDisplayData).copy();
									_menu.sendMenuStateUpdate(_player, 3, Integer.toString((int) (slotIndex + 15)), _displayStack48, true);
								}
							} else {
								if (entity instanceof Player _player && _player.containerMenu instanceof OmnichefModMenus.MenuAccessor _menu) {
									ItemStack _displayStack49 = GetRecipeDisplayStackProcedure.execute(world, selectedDisplayData).copy();
									_menu.sendMenuStateUpdate(_player, 3, Integer.toString((int) (slotIndex + 1)), _displayStack49, true);
								}
							}
						}
						slotIndex = slotIndex + 1;
					}
					if (entity instanceof Player _guiToolsLabelPlayer53 && _guiToolsLabelPlayer53.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu53) {
						_guiToolsLabelMenu53.sendMenuStateUpdate(_guiToolsLabelPlayer53, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_text_label_copy_2", ""),
								java.util.Objects.toString(("Recipe: " + (int) (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryRecipeIndex + 1) + " / " + (int) recipes.size()), ""), true);
					}
				} else {
					if (entity instanceof Player _guiToolsLabelPlayer54 && _guiToolsLabelPlayer54.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu54) {
						_guiToolsLabelMenu54.sendMenuStateUpdate(_guiToolsLabelPlayer54, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_text_label_copy_2", ""), java.util.Objects.toString("No recipe required", ""), true);
					}
				}
				FillChefsDiaryDependentsProcedure.execute(world, entity, databaseObject);
			}
		}
	}
}