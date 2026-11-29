package net.mcreator.omnichef.network;

import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.chat.Component;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.core.SectionPos;

import net.mcreator.omnichef.OmnichefMod;

@EventBusSubscriber
public record ChefsDiaryFoodGUIButtonMessage(int buttonID, int x, int y, int z) implements CustomPacketPayload {
	public static final Type<ChefsDiaryFoodGUIButtonMessage> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(OmnichefMod.MODID, "chefs_diary_food_gui_buttons"));
	public static final StreamCodec<RegistryFriendlyByteBuf, ChefsDiaryFoodGUIButtonMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, ChefsDiaryFoodGUIButtonMessage message) -> {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}, (RegistryFriendlyByteBuf buffer) -> new ChefsDiaryFoodGUIButtonMessage(buffer.readInt(), buffer.readInt(), buffer.readInt(), buffer.readInt()));

	@Override
	public Type<ChefsDiaryFoodGUIButtonMessage> type() {
		return TYPE;
	}

	public static void handleData(final ChefsDiaryFoodGUIButtonMessage message, final IPayloadContext context) {
		if (context.flow() == PacketFlow.SERVERBOUND) {
			context.enqueueWork(() -> handleButtonAction(context.player(), message.buttonID, message.x, message.y, message.z)).exceptionally(e -> {
				context.connection().disconnect(Component.literal(e.getMessage()));
				return null;
			});
		}
	}

	public static void handleButtonAction(Player entity, int buttonID, int x, int y, int z) {
		Level world = entity.level();
		// security measure to prevent arbitrary chunk generation
		if (!world.getChunkSource().hasChunk(SectionPos.blockToSectionCoord(x), SectionPos.blockToSectionCoord(z)))
			return;

		guiTools$enhancedImageButton : {
			if (buttonID == 0) {
				net.mcreator.omnichef.procedures.ChefsDiaryGUIOpenProcedure.execute(world, x, y, z, entity);
			}
			if (buttonID == 1) {
				net.mcreator.omnichef.procedures.ChefsDiaryFoodProcedure.execute(world, x, y, z, entity);
			}
			if (buttonID == 2) {
				net.mcreator.omnichef.procedures.ChefsDiaryClientsProcedure.execute(world, x, y, z, entity);
			}
			if (buttonID == 3) {
				net.mcreator.omnichef.procedures.ChefsDiaryApplienceProcedure.execute(world, x, y, z, entity);
			}
			if (buttonID == 4) {
				net.mcreator.omnichef.procedures.ChefsDiaryStatsProcedure.execute(world, x, y, z, entity);
			}
			if (buttonID == 5) {
				net.mcreator.omnichef.procedures.ChefsDiaryShowIngredientsProcedure.execute(world, x, y, z, entity);
			}
			if (buttonID == 6) {
				net.mcreator.omnichef.procedures.ChefsDiaryShowFoodsProcedure.execute(world, x, y, z, entity);
			}
		}
		guiTools$advancedButtons : {
			if (buttonID == 7) {
				net.mcreator.omnichef.procedures.ChefsDiarySelectTierProcedure.execute(world, entity, 0.0);
			}
			if (buttonID == 8) {
				net.mcreator.omnichef.procedures.ChefsDiarySelectTierProcedure.execute(world, entity, 1.0);
			}
			if (buttonID == 9) {
				net.mcreator.omnichef.procedures.ChefsDiarySelectTierProcedure.execute(world, entity, 2.0);
			}
			if (buttonID == 10) {
				net.mcreator.omnichef.procedures.ChefsDiarySelectTierProcedure.execute(world, entity, 3.0);
			}
			if (buttonID == 11) {
				net.mcreator.omnichef.procedures.ChefsDiarySelectTierProcedure.execute(world, entity, 4.0);
			}
			if (buttonID == 12) {
				net.mcreator.omnichef.procedures.ChefsDiarySelectTierProcedure.execute(world, entity, 5.0);
			}
			if (buttonID == 13) {
				net.mcreator.omnichef.procedures.ChefsDiarySelectTierProcedure.execute(world, entity, 6.0);
			}
			if (buttonID == 14) {
				net.mcreator.omnichef.procedures.ChefsDiarySelectTierProcedure.execute(world, entity, 7.0);
			}
			if (buttonID == 15) {
				net.mcreator.omnichef.procedures.ChefsDiarySelectTierProcedure.execute(world, entity, 8.0);
			}
			if (buttonID == 16) {
				net.mcreator.omnichef.procedures.ChefsDiarySelectTierProcedure.execute(world, entity, 9.0);
			}
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		OmnichefMod.addNetworkMessage(ChefsDiaryFoodGUIButtonMessage.TYPE, ChefsDiaryFoodGUIButtonMessage.STREAM_CODEC, ChefsDiaryFoodGUIButtonMessage::handleData);
	}
}