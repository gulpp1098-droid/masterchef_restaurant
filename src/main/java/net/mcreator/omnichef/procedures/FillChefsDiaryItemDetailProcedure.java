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
		double variantIndex = 0;
		double currentVariantIndex = 0;
		com.google.gson.JsonArray unlockedArray = new com.google.gson.JsonArray();
		com.google.gson.JsonArray recipes = new com.google.gson.JsonArray();
		com.google.gson.JsonArray ingredientSlots = new com.google.gson.JsonArray();
		com.google.gson.JsonArray alternatives = new com.google.gson.JsonArray();
		com.google.gson.JsonArray availableInputs = new com.google.gson.JsonArray();
		com.google.gson.JsonArray discoveredItems = new com.google.gson.JsonArray();
		com.google.gson.JsonArray displaySlots = new com.google.gson.JsonArray();
		com.google.gson.JsonArray stations = new com.google.gson.JsonArray();
		com.google.gson.JsonArray variants = new com.google.gson.JsonArray();
		boolean isUnlocked = false;
		boolean slotAvailable = false;
		boolean isWaterBottle = false;
		boolean candidateAvailable = false;
		if (!world.isClientSide()) {
			foodID = entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiarySelectedItem;
			databaseObject = ReadFoodDatabaseProcedure.execute(world);
			variants = GetDiaryVariantIDsProcedure.execute(databaseObject, foodID);
			for (int _i1 = 0; _i1 < (int) variants.size(); _i1++) {
				if ((variants.get((int) variantIndex).getAsString()).equals(foodID)) {
					currentVariantIndex = variantIndex;
				}
				variantIndex = variantIndex + 1;
			}
			if (variants.size() > 1) {
				if (entity instanceof Player _guiToolsLabelPlayer5 && _guiToolsLabelPlayer5.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu5) {
					String _guiToolsTextId5 = java.util.Objects.toString("label_variant_page", "");
					String _guiToolsTextValue5 = java.util.Objects.toString((new java.text.DecimalFormat("0").format(currentVariantIndex + 1) + " / " + new java.text.DecimalFormat("0").format(variants.size())), "");
					_guiToolsLabelMenu5.sendMenuStateUpdate(_guiToolsLabelPlayer5, 0, "gui_tools:sized:" + _guiToolsTextId5, _guiToolsTextValue5, true);
					_guiToolsLabelMenu5.sendMenuStateUpdate(_guiToolsLabelPlayer5, 0, "gui_tools:multiline:" + _guiToolsTextId5, _guiToolsTextValue5, true);
				}
			} else {
				if (entity instanceof Player _guiToolsLabelPlayer6 && _guiToolsLabelPlayer6.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu6) {
					String _guiToolsTextId6 = java.util.Objects.toString("label_variant_page", "");
					String _guiToolsTextValue6 = java.util.Objects.toString("1 / 1", "");
					_guiToolsLabelMenu6.sendMenuStateUpdate(_guiToolsLabelPlayer6, 0, "gui_tools:sized:" + _guiToolsTextId6, _guiToolsTextValue6, true);
					_guiToolsLabelMenu6.sendMenuStateUpdate(_guiToolsLabelPlayer6, 0, "gui_tools:multiline:" + _guiToolsTextId6, _guiToolsTextValue6, true);
				}
			}
			foodObject = GetDiaryItemDataProcedure.execute(databaseObject, foodID);
			if (foodObject.has("id")) {
				displayStack = new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.parse((foodID).toLowerCase(java.util.Locale.ENGLISH)))).copy();
				role = foodObject.get("role").getAsString();
				if ((role).equals("INTERMEDIATE")) {
					if (entity instanceof Player _guiToolsLabelPlayer10 && _guiToolsLabelPlayer10.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu10) {
						_guiToolsLabelMenu10.sendMenuStateUpdate(_guiToolsLabelPlayer10, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_text_label_copy", ""), java.util.Objects.toString("Intermediate", ""), true);
					}
				} else {
					tier = foodObject.get("tier").getAsDouble();
					if (entity instanceof Player _guiToolsLabelPlayer13 && _guiToolsLabelPlayer13.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu13) {
						_guiToolsLabelMenu13.sendMenuStateUpdate(_guiToolsLabelPlayer13, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_text_label_copy", ""),
								java.util.Objects.toString(("Tier " + (int) tier + " - " + role), ""), true);
					}
				}
				if (entity instanceof Player _player && _player.containerMenu instanceof OmnichefModMenus.MenuAccessor _menu) {
					ItemStack _displayStack14 = displayStack.copy();
					_menu.sendMenuStateUpdate(_player, 3, Integer.toString(0), _displayStack14, true);
				}
				if (entity instanceof Player _guiToolsLabelPlayer17 && _guiToolsLabelPlayer17.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu17) {
					_guiToolsLabelMenu17.sendMenuStateUpdate(_guiToolsLabelPlayer17, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_text_label", ""), java.util.Objects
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
						if (entity instanceof Player _guiToolsLabelPlayer18 && _guiToolsLabelPlayer18.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu18) {
							_guiToolsLabelMenu18.sendMenuStateUpdate(_guiToolsLabelPlayer18, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_text_label_copy_copy", ""), java.util.Objects.toString("\u00A72Available", ""), true);
						}
					} else {
						if (entity instanceof Player _guiToolsLabelPlayer19 && _guiToolsLabelPlayer19.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu19) {
							_guiToolsLabelMenu19.sendMenuStateUpdate(_guiToolsLabelPlayer19, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_text_label_copy_copy", ""),
									java.util.Objects.toString("\u00A74Missing ingredients", ""), true);
						}
					}
				} else {
					itemState = GetDiaryItemStateProcedure.execute(availableInputs, databaseObject, foodStage, ingredientStage, foodID);
					if (itemState == 3) {
						if (entity instanceof Player _guiToolsLabelPlayer20 && _guiToolsLabelPlayer20.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu20) {
							_guiToolsLabelMenu20.sendMenuStateUpdate(_guiToolsLabelPlayer20, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_text_label_copy_copy", ""), java.util.Objects.toString("\u00A72Discovered", ""), true);
						}
					} else if (itemState == 1) {
						if (entity instanceof Player _guiToolsLabelPlayer21 && _guiToolsLabelPlayer21.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu21) {
							_guiToolsLabelMenu21.sendMenuStateUpdate(_guiToolsLabelPlayer21, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_text_label_copy_copy", ""), java.util.Objects.toString("\u00A76Unlockable", ""), true);
						}
					} else {
						if (entity instanceof Player _guiToolsLabelPlayer22 && _guiToolsLabelPlayer22.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu22) {
							_guiToolsLabelMenu22.sendMenuStateUpdate(_guiToolsLabelPlayer22, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_text_label_copy_copy", ""), java.util.Objects.toString("\u00A74Locked", ""), true);
						}
					}
				}
				if (foodObject.get("can_serve").getAsBoolean()) {
					if (entity instanceof Player _guiToolsLabelPlayer24 && _guiToolsLabelPlayer24.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu24) {
						_guiToolsLabelMenu24.sendMenuStateUpdate(_guiToolsLabelPlayer24, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_text_label_copy_copy_copy_copy", ""), java.util.Objects.toString("Can be served", ""),
								true);
					}
				} else {
					if (entity instanceof Player _guiToolsLabelPlayer25 && _guiToolsLabelPlayer25.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu25) {
						_guiToolsLabelMenu25.sendMenuStateUpdate(_guiToolsLabelPlayer25, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_text_label_copy_copy_copy_copy", ""),
								java.util.Objects.toString("Cooking ingredient only", ""), true);
					}
				}
				recipes = foodObject.get("recipes").getAsJsonArray();
				slotIndex = 1;
				for (int _i1 = 0; _i1 < 9; _i1++) {
					if (entity instanceof Player _player && _player.containerMenu instanceof OmnichefModMenus.MenuAccessor _menu) {
						ItemStack _displayStack27 = new ItemStack(Blocks.AIR).copy();
						_menu.sendMenuStateUpdate(_player, 3, Integer.toString((int) slotIndex), _displayStack27, true);
						ItemStack _displayStack28 = new ItemStack(Blocks.AIR).copy();
						_menu.sendMenuStateUpdate(_player, 3, Integer.toString((int) (slotIndex + 14)), _displayStack28, true);
					}
					slotIndex = slotIndex + 1;
				}
				if (entity instanceof Player _guiToolsLabelPlayer29 && _guiToolsLabelPlayer29.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu29) {
					String _guiToolsTextId29 = java.util.Objects.toString("recipe_stations", "");
					String _guiToolsTextValue29 = java.util.Objects.toString("Requires: -", "");
					_guiToolsLabelMenu29.sendMenuStateUpdate(_guiToolsLabelPlayer29, 0, "gui_tools:sized:" + _guiToolsTextId29, _guiToolsTextValue29, true);
					_guiToolsLabelMenu29.sendMenuStateUpdate(_guiToolsLabelPlayer29, 0, "gui_tools:multiline:" + _guiToolsTextId29, _guiToolsTextValue29, true);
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
						if (entity instanceof Player _guiToolsLabelPlayer38 && _guiToolsLabelPlayer38.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu38) {
							String _guiToolsTextId38 = java.util.Objects.toString("recipe_stations", "");
							String _guiToolsTextValue38 = java.util.Objects.toString(stationsText, "");
							_guiToolsLabelMenu38.sendMenuStateUpdate(_guiToolsLabelPlayer38, 0, "gui_tools:sized:" + _guiToolsTextId38, _guiToolsTextValue38, true);
							_guiToolsLabelMenu38.sendMenuStateUpdate(_guiToolsLabelPlayer38, 0, "gui_tools:multiline:" + _guiToolsTextId38, _guiToolsTextValue38, true);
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
									ItemStack _displayStack54 = GetRecipeDisplayStackProcedure.execute(world, selectedDisplayData).copy();
									_menu.sendMenuStateUpdate(_player, 3, Integer.toString((int) (slotIndex + 15)), _displayStack54, true);
								}
							} else {
								if (entity instanceof Player _player && _player.containerMenu instanceof OmnichefModMenus.MenuAccessor _menu) {
									ItemStack _displayStack55 = GetRecipeDisplayStackProcedure.execute(world, selectedDisplayData).copy();
									_menu.sendMenuStateUpdate(_player, 3, Integer.toString((int) (slotIndex + 1)), _displayStack55, true);
								}
							}
						}
						slotIndex = slotIndex + 1;
					}
					if (entity instanceof Player _guiToolsLabelPlayer59 && _guiToolsLabelPlayer59.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu59) {
						_guiToolsLabelMenu59.sendMenuStateUpdate(_guiToolsLabelPlayer59, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_text_label_copy_2", ""),
								java.util.Objects.toString(("Recipe: " + (int) (entity.getData(OmnichefModVariables.PLAYER_VARIABLES).DiaryRecipeIndex + 1) + " / " + (int) recipes.size()), ""), true);
					}
				} else {
					if (entity instanceof Player _guiToolsLabelPlayer60 && _guiToolsLabelPlayer60.containerMenu instanceof OmnichefModMenus.MenuAccessor _guiToolsLabelMenu60) {
						_guiToolsLabelMenu60.sendMenuStateUpdate(_guiToolsLabelPlayer60, 0, "gui_tools:sized:" + java.util.Objects.toString("sized_text_label_text_label_copy_2", ""), java.util.Objects.toString("No recipe required", ""), true);
					}
				}
				FillChefsDiaryDependentsProcedure.execute(world, entity, databaseObject);
			}
		}
	}
}