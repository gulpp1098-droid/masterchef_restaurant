package net.mcreator.omnichef.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;
import net.minecraft.ChatFormatting;

import net.mcreator.omnichef.network.OmnichefModVariables;

public class RestaurantLevelUpCheckProcedure {
	public static double execute(LevelAccessor world, double IDrestaurant) {
		String owner = "";
		double restaurantID = 0;
		double restaurantLevel = 0;
		double reputation = 0;
		double requiredReputation = 0;
		double requiredDown = 0;
		double RestaurantIndex = 0;
		Entity ownerentity = null;
		restaurantID = IDrestaurant;
		RestaurantIndex = RestaurantIndexSearchByIDProcedure.execute(world, restaurantID);
		restaurantLevel = GetRestaurantNumberParameterProcedure.execute(RestaurantIndex, "restaurants", OmnichefModVariables.MapVariables.get(world).Restaurant_File_Name, OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path, "level");
		reputation = GetRestaurantNumberParameterProcedure.execute(RestaurantIndex, "restaurants", OmnichefModVariables.MapVariables.get(world).Restaurant_File_Name, OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path, "reputation");
		if (restaurantLevel < 100) {
			requiredReputation = GetRequiredReputationForLevelProcedure.execute(world, restaurantLevel + 1);
			if (reputation >= requiredReputation && (restaurantLevel + 1) % 10 != 0) {
				ModifyRestaurantNumberParameterProcedure.execute(restaurantLevel + 1, RestaurantIndex, "restaurants", OmnichefModVariables.MapVariables.get(world).Restaurant_File_Name,
						OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path, "level");
				AdvanceRecipeDiscoveryStageProcedure.execute(world, restaurantID);
				owner = GetRestaurantStringParameterProcedure.execute(RestaurantIndex, "restaurants", OmnichefModVariables.MapVariables.get(world).Restaurant_File_Name, OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path, "owner");
				ownerentity = world instanceof net.minecraft.server.level.ServerLevel serverLevel ? serverLevel.getServer().getPlayerList().getPlayer(java.util.UUID.fromString(owner)) : null;
				if (ownerentity != null) {
					if (ownerentity instanceof Player _player3 && !_player3.level().isClientSide())
						_player3.displayClientMessage(Component.literal(("Your restaurant reached Level " + (int) (restaurantLevel + 1) + "!")).withStyle(ChatFormatting.GREEN), false);
					GeneratePendingCardsProcedure.execute(world, restaurantID);
					RefreshDiscoveryProgressStateProcedure.execute(world, ownerentity);
					CreateOverlayDataTransferProcedure.execute(world, ownerentity);
					CreateGUIDataTransferProcedure.execute(world, ownerentity);
					SendFoodTooltipStatesToPlayerProcedure.execute(world, ownerentity, ReadFoodDatabaseProcedure.execute(world));
				}
				return restaurantLevel + 1;
			}
		}
		if (restaurantLevel > 0 && !(restaurantLevel % 10 == 0)) {
			requiredReputation = GetRequiredReputationForLevelProcedure.execute(world, restaurantLevel);
			requiredDown = requiredReputation * 0.8;
			if (reputation < requiredDown) {
				ModifyRestaurantNumberParameterProcedure.execute(restaurantLevel - 1, RestaurantIndex, "restaurants", OmnichefModVariables.MapVariables.get(world).Restaurant_File_Name,
						OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path, "level");
				owner = GetRestaurantStringParameterProcedure.execute(RestaurantIndex, "restaurants", OmnichefModVariables.MapVariables.get(world).Restaurant_File_Name, OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path, "owner");
				ownerentity = world instanceof net.minecraft.server.level.ServerLevel serverLevel ? serverLevel.getServer().getPlayerList().getPlayer(java.util.UUID.fromString(owner)) : null;
				if (ownerentity != null) {
					if (ownerentity instanceof Player _player7 && !_player7.level().isClientSide())
						_player7.displayClientMessage(Component.literal(("Your restaurant dropped to Level " + (int) (restaurantLevel - 1) + ".")).withStyle(ChatFormatting.RED), false);
					CreateOverlayDataTransferProcedure.execute(world, ownerentity);
					CreateGUIDataTransferProcedure.execute(world, ownerentity);
				}
				return restaurantLevel - 1;
			}
		}
		return restaurantLevel;
	}
}