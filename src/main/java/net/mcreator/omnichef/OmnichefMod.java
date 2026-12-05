package net.mcreator.omnichef;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.neoforged.neoforge.network.handling.IPayloadHandler;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.fml.util.thread.SidedThreadGroups;
import net.neoforged.fml.common.Mod;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.IEventBus;

import net.minecraft.server.TickTask;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.FriendlyByteBuf;

import net.mcreator.omnichef.network.OmnichefModVariables;
import net.mcreator.omnichef.init.*;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.Queue;
import java.util.PriorityQueue;
import java.util.Map;
import java.util.HashMap;
import java.util.Comparator;

import it.unimi.dsi.fastutil.ints.IntObjectPair;
import it.unimi.dsi.fastutil.ints.IntObjectImmutablePair;

@Mod("omnichef")
public class OmnichefMod {
	public static final Logger LOGGER = LogManager.getLogger(OmnichefMod.class);
	public static final String MODID = "omnichef";

	public OmnichefMod(IEventBus modEventBus) {
		// Start of user code block mod constructor
		// End of user code block mod constructor
		NeoForge.EVENT_BUS.register(this);
		modEventBus.addListener(this::registerNetworking);
		OmnichefModSounds.REGISTRY.register(modEventBus);
		OmnichefModBlocks.REGISTRY.register(modEventBus);
		OmnichefModBlockEntities.REGISTRY.register(modEventBus);
		OmnichefModItems.REGISTRY.register(modEventBus);
		OmnichefModEntities.REGISTRY.register(modEventBus);
		OmnichefModTabs.REGISTRY.register(modEventBus);
		OmnichefModVariables.ATTACHMENT_TYPES.register(modEventBus);
		OmnichefModMenus.REGISTRY.register(modEventBus);
		OmnichefModParticleTypes.REGISTRY.register(modEventBus);
		// Start of user code block mod init
		// End of user code block mod init
	}

	// Start of user code block mod methods
	private static com.google.gson.JsonObject cachedFoodDatabase;
	private static java.nio.file.Path cachedFoodDatabasePath;
	private static java.nio.file.attribute.FileTime cachedFoodDatabaseModified;
	private static long cachedFoodDatabaseSize = -1;

	public static synchronized com.google.gson.JsonObject readFoodDatabaseCached(java.io.File file) {
		java.nio.file.Path path = file.toPath().toAbsolutePath().normalize();
		try {
			var attributes = java.nio.file.Files.readAttributes(path, java.nio.file.attribute.BasicFileAttributes.class);
			// Return the cached database when the file is unchanged.
			if (cachedFoodDatabase != null && path.equals(cachedFoodDatabasePath) && attributes.lastModifiedTime().equals(cachedFoodDatabaseModified) && attributes.size() == cachedFoodDatabaseSize) {
				return cachedFoodDatabase;
			}
			// Load and parse the database only when necessary.
			try (var reader = java.nio.file.Files.newBufferedReader(path, java.nio.charset.StandardCharsets.UTF_8)) {
				var database = com.google.gson.JsonParser.parseReader(reader).getAsJsonObject();
				cachedFoodDatabase = database;
				cachedFoodDatabasePath = path;
				cachedFoodDatabaseModified = attributes.lastModifiedTime();
				cachedFoodDatabaseSize = attributes.size();
				LOGGER.info("FoodDatabase cache loaded: {}", path);
				return cachedFoodDatabase;
			}
		} catch (java.io.IOException e) {
			clearFoodDatabaseCache();
			LOGGER.error("Failed to load FoodDatabase", e);
			return new com.google.gson.JsonObject();
		}
	}

	public static synchronized void clearFoodDatabaseCache() {
		cachedFoodDatabase = null;
		cachedFoodDatabasePath = null;
		cachedFoodDatabaseModified = null;
		cachedFoodDatabaseSize = -1;
	}

	@SubscribeEvent
	public void onFoodDatabaseServerStopped(net.neoforged.neoforge.event.server.ServerStoppedEvent event) {
		clearFoodDatabaseCache();
	}

	// End of user code block mod methods
	private static boolean networkingRegistered = false;
	private static final Map<CustomPacketPayload.Type<?>, NetworkMessage<?>> MESSAGES = new HashMap<>();

	private record NetworkMessage<T extends CustomPacketPayload>(StreamCodec<? extends FriendlyByteBuf, T> reader, IPayloadHandler<T> handler) {
	}

	public static <T extends CustomPacketPayload> void addNetworkMessage(CustomPacketPayload.Type<T> id, StreamCodec<? extends FriendlyByteBuf, T> reader, IPayloadHandler<T> handler) {
		if (networkingRegistered)
			throw new IllegalStateException("Cannot register new network messages after networking has been registered");
		MESSAGES.put(id, new NetworkMessage<>(reader, handler));
	}

	@SuppressWarnings({"rawtypes", "unchecked"})
	private void registerNetworking(final RegisterPayloadHandlersEvent event) {
		final PayloadRegistrar registrar = event.registrar(MODID);
		MESSAGES.forEach((id, networkMessage) -> registrar.playBidirectional(id, ((NetworkMessage) networkMessage).reader(), ((NetworkMessage) networkMessage).handler()));
		networkingRegistered = true;
	}

	private static final Queue<IntObjectPair<Runnable>> workToBeScheduled = new ConcurrentLinkedQueue<>();
	private static final PriorityQueue<TickTask> workQueue = new PriorityQueue<>(Comparator.comparingInt(TickTask::getTick));

	public static void queueServerWork(int delay, Runnable action) {
		if (Thread.currentThread().getThreadGroup() == SidedThreadGroups.SERVER)
			workToBeScheduled.add(new IntObjectImmutablePair<>(delay, action));
	}

	@SubscribeEvent
	public void tick(ServerTickEvent.Post event) {
		int currentTick = event.getServer().getTickCount();
		IntObjectPair<Runnable> work;
		while ((work = workToBeScheduled.poll()) != null) {
			workQueue.add(new TickTask(currentTick + work.leftInt(), work.right()));
		}
		while (!workQueue.isEmpty() && currentTick >= workQueue.peek().getTick()) {
			workQueue.poll().run();
		}
	}
}