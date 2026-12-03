package net.mcreator.omnichef.procedures;

import net.neoforged.neoforge.network.PacketDistributor;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.core.Direction;

import net.mcreator.omnichef.network.OmnichefModVariables;
import net.mcreator.omnichef.network.LevelUpAnimationMessage;

import java.util.UUID;

public class CriticGroupWaitStateProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		boolean AllReady = false;
		Entity client = null;
		Entity owner = null;
		Direction chairDirection = Direction.NORTH;
		double restaurantIndex = 0;
		String satisfactionLevel = "";
		client = entity;
		satisfactionLevel = GetClientSatisfactionLevelProcedure.execute(client);
		restaurantIndex = RestaurantIndexSearchByIDProcedure.execute(world, client.getPersistentData().getDouble("RestaurantID"));
		owner = world instanceof ServerLevel _level1
				? getEntityFromUUID(_level1,
						GetRestaurantStringParameterProcedure.execute(restaurantIndex, "restaurants", OmnichefModVariables.MapVariables.get(world).Restaurant_File_Name, OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path, "owner"))
				: null;
		if (!entity.getPersistentData().getBoolean("critic_result_processed")) {
			entity.getPersistentData().putBoolean("critic_result_processed", true);
			if ((satisfactionLevel).equals("perfect")) {
				if (owner instanceof Player _player && !_player.level().isClientSide())
					_player.displayClientMessage(Component.literal("The critic enjoyed their visit! Your restaurant earned a new star!"), false);
				if (owner instanceof ServerPlayer player5)
					PacketDistributor.sendToPlayer(player5, new LevelUpAnimationMessage(""));
				ModifyRestaurantNumberParameterProcedure.execute(
						GetRestaurantNumberParameterProcedure.execute(restaurantIndex, "restaurants", OmnichefModVariables.MapVariables.get(world).Restaurant_File_Name, OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path, "level") + 1,
						restaurantIndex, "restaurants", OmnichefModVariables.MapVariables.get(world).Restaurant_File_Name, OmnichefModVariables.MapVariables.get(world).Restaurant_Info_Path, "level");
				AdvanceRecipeDiscoveryStageProcedure.execute(world, client.getPersistentData().getDouble("RestaurantID"));
				if (owner != null) {
					GeneratePendingCardsProcedure.execute(world, client.getPersistentData().getDouble("RestaurantID"));
					RefreshDiscoveryProgressStateProcedure.execute(world, owner);
					CreateOverlayDataTransferProcedure.execute(world, owner);
				}
			} else {
				if (owner instanceof Player _player && !_player.level().isClientSide())
					_player.displayClientMessage(Component.literal("The critic is leaving unsatisfied. Better luck next time!"), false);
			}
		}
		ClientBeginLeavingProcedure.execute(world, entity);
	}

	private static Entity getEntityFromUUID(ServerLevel level, String uuid) {
		try {
			return level.getEntity(UUID.fromString(uuid));
		} catch (IllegalArgumentException e) {
			return null;
		}
	}
}