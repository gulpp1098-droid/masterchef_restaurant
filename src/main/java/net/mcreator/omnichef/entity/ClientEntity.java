package net.mcreator.omnichef.entity;

import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.common.NeoForgeMod;

import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.projectile.ThrownPotion;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.OpenDoorGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.*;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.registries.BuiltInRegistries;

import net.mcreator.omnichef.procedures.*;

import javax.annotation.Nullable;

public class ClientEntity extends PathfinderMob {
	public static final EntityDataAccessor<String> TEXTURE = SynchedEntityData.defineId(ClientEntity.class, EntityDataSerializers.STRING);
	public static final EntityDataAccessor<Integer> ANIM = SynchedEntityData.defineId(ClientEntity.class, EntityDataSerializers.INT);
	public static final EntityDataAccessor<Boolean> DATA_Sit = SynchedEntityData.defineId(ClientEntity.class, EntityDataSerializers.BOOLEAN);
	public static final EntityDataAccessor<Boolean> DATA_Walk = SynchedEntityData.defineId(ClientEntity.class, EntityDataSerializers.BOOLEAN);
	public static final EntityDataAccessor<Boolean> DATA_Idle = SynchedEntityData.defineId(ClientEntity.class, EntityDataSerializers.BOOLEAN);
	public static final EntityDataAccessor<Boolean> DATA_Eat = SynchedEntityData.defineId(ClientEntity.class, EntityDataSerializers.BOOLEAN);
	public static final EntityDataAccessor<Integer> DATA_PatienceBar = SynchedEntityData.defineId(ClientEntity.class, EntityDataSerializers.INT);
	public static final EntityDataAccessor<String> DATA_DisplayState = SynchedEntityData.defineId(ClientEntity.class, EntityDataSerializers.STRING);
	public static final EntityDataAccessor<String> DATA_BodyModel = SynchedEntityData.defineId(ClientEntity.class, EntityDataSerializers.STRING);
	public final AnimationState animationState0 = new AnimationState();
	public final AnimationState animationState1 = new AnimationState();
	public final AnimationState animationState2 = new AnimationState();
	public final AnimationState animationState3 = new AnimationState();

	public ClientEntity(EntityType<ClientEntity> type, Level world) {
		super(type, world);
		xpReward = 0;
		setNoAi(false);
		setPersistenceRequired();
	}

	@Override
	public void onSyncedDataUpdated(EntityDataAccessor<?> data) {
		if (ANIM.equals(data)) {
			switch (this.entityData.get(ANIM)) {
				case -1 :
					this.animationState0.stop();
					break;
				case -2 :
					this.animationState1.stop();
					break;
				case -3 :
					this.animationState2.stop();
					break;
				case -4 :
					this.animationState3.stop();
					break;
				case 0 :
					this.animationState0.start(this.tickCount);
					break;
				case 1 :
					this.animationState1.start(this.tickCount);
					break;
				case 2 :
					this.animationState2.start(this.tickCount);
					break;
				case 3 :
					this.animationState3.start(this.tickCount);
					break;
			}
		}
		super.onSyncedDataUpdated(data);
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder builder) {
		super.defineSynchedData(builder);
		builder.define(TEXTURE, "textureclient01");
		builder.define(ANIM, 0);
		builder.define(DATA_Sit, false);
		builder.define(DATA_Walk, false);
		builder.define(DATA_Idle, false);
		builder.define(DATA_Eat, false);
		builder.define(DATA_PatienceBar, -1);
		builder.define(DATA_DisplayState, "");
		builder.define(DATA_BodyModel, "base");
	}

	public void setTexture(String texture) {
		this.entityData.set(TEXTURE, texture);
	}

	public String getTexture() {
		return this.entityData.get(TEXTURE);
	}

	@Override
	protected void registerGoals() {
		super.registerGoals();
		this.getNavigation().getNodeEvaluator().setCanOpenDoors(true);
		this.goalSelector.addGoal(1, new OpenDoorGoal(this, false));
		this.goalSelector.addGoal(2, new RandomStrollGoal(this, 1) {
			@Override
			public boolean canUse() {
				double x = ClientEntity.this.getX();
				double y = ClientEntity.this.getY();
				double z = ClientEntity.this.getZ();
				Entity entity = ClientEntity.this;
				Level world = ClientEntity.this.level();
				return super.canUse() && ClientNoWanderProcedure.execute(entity);
			}

			@Override
			public boolean canContinueToUse() {
				double x = ClientEntity.this.getX();
				double y = ClientEntity.this.getY();
				double z = ClientEntity.this.getZ();
				Entity entity = ClientEntity.this;
				Level world = ClientEntity.this.level();
				return super.canContinueToUse() && ClientNoWanderProcedure.execute(entity);
			}
		});
		this.goalSelector.addGoal(3, new RandomLookAroundGoal(this) {
			@Override
			public boolean canUse() {
				double x = ClientEntity.this.getX();
				double y = ClientEntity.this.getY();
				double z = ClientEntity.this.getZ();
				Entity entity = ClientEntity.this;
				Level world = ClientEntity.this.level();
				return super.canUse() && ClientNoWanderProcedure.execute(entity);
			}

			@Override
			public boolean canContinueToUse() {
				double x = ClientEntity.this.getX();
				double y = ClientEntity.this.getY();
				double z = ClientEntity.this.getZ();
				Entity entity = ClientEntity.this;
				Level world = ClientEntity.this.level();
				return super.canContinueToUse() && ClientNoWanderProcedure.execute(entity);
			}
		});
		this.goalSelector.addGoal(4, new FloatGoal(this));
	}

	@Override
	public boolean removeWhenFarAway(double distanceToClosestPlayer) {
		return false;
	}

	@Override
	public SoundEvent getHurtSound(DamageSource ds) {
		return BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("entity.generic.hurt"));
	}

	@Override
	public SoundEvent getDeathSound() {
		return BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("entity.generic.death"));
	}

	@Override
	public boolean hurt(DamageSource damagesource, float amount) {
		if (damagesource.is(DamageTypes.IN_FIRE))
			return false;
		if (damagesource.getDirectEntity() instanceof AbstractArrow)
			return false;
		if (damagesource.getDirectEntity() instanceof Player)
			return false;
		if (damagesource.getDirectEntity() instanceof ThrownPotion || damagesource.getDirectEntity() instanceof AreaEffectCloud || damagesource.typeHolder().is(NeoForgeMod.POISON_DAMAGE))
			return false;
		if (damagesource.is(DamageTypes.FALL))
			return false;
		if (damagesource.is(DamageTypes.CACTUS))
			return false;
		if (damagesource.is(DamageTypes.DROWN))
			return false;
		if (damagesource.is(DamageTypes.LIGHTNING_BOLT))
			return false;
		if (damagesource.is(DamageTypes.EXPLOSION) || damagesource.is(DamageTypes.PLAYER_EXPLOSION))
			return false;
		if (damagesource.is(DamageTypes.TRIDENT))
			return false;
		if (damagesource.is(DamageTypes.FALLING_ANVIL))
			return false;
		if (damagesource.is(DamageTypes.DRAGON_BREATH))
			return false;
		if (damagesource.is(DamageTypes.WITHER) || damagesource.is(DamageTypes.WITHER_SKULL))
			return false;
		return super.hurt(damagesource, amount);
	}

	@Override
	public boolean ignoreExplosion(Explosion explosion) {
		return true;
	}

	@Override
	public SpawnGroupData finalizeSpawn(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData livingdata) {
		SpawnGroupData retval = super.finalizeSpawn(world, difficulty, reason, livingdata);
		ClientOnInitialEntitySpawnProcedure.execute(this);
		return retval;
	}

	@Override
	public void addAdditionalSaveData(CompoundTag compound) {
		super.addAdditionalSaveData(compound);
		compound.putString("Texture", this.getTexture());
		compound.putBoolean("DataSit", this.entityData.get(DATA_Sit));
		compound.putBoolean("DataWalk", this.entityData.get(DATA_Walk));
		compound.putBoolean("DataIdle", this.entityData.get(DATA_Idle));
		compound.putBoolean("DataEat", this.entityData.get(DATA_Eat));
		compound.putInt("DataPatienceBar", this.entityData.get(DATA_PatienceBar));
		compound.putString("DataDisplayState", this.entityData.get(DATA_DisplayState));
		compound.putString("DataBodyModel", this.entityData.get(DATA_BodyModel));
	}

	@Override
	public void readAdditionalSaveData(CompoundTag compound) {
		super.readAdditionalSaveData(compound);
		if (compound.contains("Texture"))
			this.setTexture(compound.getString("Texture"));
		if (compound.contains("DataSit"))
			this.entityData.set(DATA_Sit, compound.getBoolean("DataSit"));
		if (compound.contains("DataWalk"))
			this.entityData.set(DATA_Walk, compound.getBoolean("DataWalk"));
		if (compound.contains("DataIdle"))
			this.entityData.set(DATA_Idle, compound.getBoolean("DataIdle"));
		if (compound.contains("DataEat"))
			this.entityData.set(DATA_Eat, compound.getBoolean("DataEat"));
		if (compound.contains("DataPatienceBar"))
			this.entityData.set(DATA_PatienceBar, compound.getInt("DataPatienceBar"));
		if (compound.contains("DataDisplayState"))
			this.entityData.set(DATA_DisplayState, compound.getString("DataDisplayState"));
		if (compound.contains("DataBodyModel"))
			this.entityData.set(DATA_BodyModel, compound.getString("DataBodyModel"));
	}

	@Override
	public InteractionResult mobInteract(Player sourceentity, InteractionHand hand) {
		ItemStack itemstack = sourceentity.getItemInHand(hand);
		InteractionResult retval = InteractionResult.sidedSuccess(this.level().isClientSide());
		super.mobInteract(sourceentity, hand);
		double x = this.getX();
		double y = this.getY();
		double z = this.getZ();
		Entity entity = this;
		Level world = this.level();

		ClientOrderWaitStateProcedure.execute(world, x, y, z, entity, sourceentity);
		return retval;
	}

	@Override
	public void tick() {
		super.tick();
		if (this.level().isClientSide()) {
			this.animationState0.animateWhen(ClientAnimationWalkProcedure.execute(this), this.tickCount);
			this.animationState1.animateWhen(ClientAnimationSitProcedure.execute(this), this.tickCount);
			this.animationState2.animateWhen(ClientAnimationIdleProcedure.execute(this), this.tickCount);
			this.animationState3.animateWhen(ClientAnimationEatProcedure.execute(this), this.tickCount);
		}
	}

	@Override
	public void baseTick() {
		super.baseTick();
		ClientOnEntityTickUpdateProcedure.execute(this.level(), this.getX(), this.getY(), this.getZ(), this);
	}

	public static void init(RegisterSpawnPlacementsEvent event) {
	}

	public static AttributeSupplier.Builder createAttributes() {
		AttributeSupplier.Builder builder = Mob.createMobAttributes();
		builder = builder.add(Attributes.MOVEMENT_SPEED, 0.3);
		builder = builder.add(Attributes.MAX_HEALTH, 10);
		builder = builder.add(Attributes.ARMOR, 0);
		builder = builder.add(Attributes.ATTACK_DAMAGE, 0);
		builder = builder.add(Attributes.FOLLOW_RANGE, 64);
		builder = builder.add(Attributes.STEP_HEIGHT, 0.6);
		return builder;
	}
}