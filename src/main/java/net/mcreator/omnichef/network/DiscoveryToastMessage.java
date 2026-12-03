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

import net.mcreator.omnichef.procedures.DiscoveryToastReceivedByClientProcedure;
import net.mcreator.omnichef.OmnichefMod;

@EventBusSubscriber
public record DiscoveryToastMessage(String extradata) implements CustomPacketPayload {
	public static final Type<DiscoveryToastMessage> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(OmnichefMod.MODID, "discovery_toast"));
	public static final StreamCodec<RegistryFriendlyByteBuf, DiscoveryToastMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, DiscoveryToastMessage message) -> {
		buffer.writeUtf(message.extradata);
	}, (RegistryFriendlyByteBuf buffer) -> new DiscoveryToastMessage(buffer.readUtf()));

	@Override
	public Type<DiscoveryToastMessage> type() {
		return TYPE;
	}

	public static void handleData(final DiscoveryToastMessage message, final IPayloadContext context) {
		if (context.flow() == PacketFlow.CLIENTBOUND) {
			context.enqueueWork(() -> {
				Player entity = context.player();
				Level world = entity.level();
				double x = entity.getX();
				double y = entity.getY();
				double z = entity.getZ();
				String inboundString = message.extradata;

				DiscoveryToastReceivedByClientProcedure.execute(world, inboundString);
			}).exceptionally(e -> {
				context.connection().disconnect(Component.literal(e.getMessage()));
				return null;
			});
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		OmnichefMod.addNetworkMessage(DiscoveryToastMessage.TYPE, DiscoveryToastMessage.STREAM_CODEC, DiscoveryToastMessage::handleData);
	}
}