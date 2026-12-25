package com.yuumizoomi.yuumiattach;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import java.util.UUID;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animatable.manager.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.state.AnimationTest;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.animation.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

public class YuumiBookEntity extends Mob implements GeoEntity {
    private static final EntityDataAccessor<Integer> TARGET_ID = SynchedEntityData.defineId(YuumiBookEntity.class,
            EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> RIDER_ID = SynchedEntityData.defineId(YuumiBookEntity.class,
            EntityDataSerializers.INT);

    private Entity targetEntity;
    private UUID targetUuid;
    private Entity riderEntity;
    private UUID riderUuid;

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public YuumiBookEntity(EntityType<? extends Mob> entityType, Level level) {
        super(entityType, level);
        this.setNoGravity(true);
        this.noPhysics = true;
        this.setInvulnerable(true);
        this.setSilent(true);
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<YuumiBookEntity>("walk_controller", 5, this::animController));
    }

    protected PlayState animController(AnimationTest<YuumiBookEntity> event) {
        if (this.getRiderId() != -1) {
            return event.setAndContinue(RawAnimation.begin().thenLoop("animation.book.walk"));
        }
        return PlayState.STOP;
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public boolean isPickable() {
        return false;
    }

    @Override
    public void push(Entity entity) {
    }

    @Override
    protected void doPush(Entity entity) {
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(TARGET_ID, -1);
        builder.define(RIDER_ID, -1);
    }

    public void setTarget(Entity target) {
        this.targetEntity = target;
        this.targetUuid = target.getUUID();
        this.entityData.set(TARGET_ID, target.getId());
    }

    public void setRider(Entity rider) {
        this.riderEntity = rider;
        this.riderUuid = rider.getUUID();
        this.entityData.set(RIDER_ID, rider.getId());
    }

    public int getTargetId() {
        return this.entityData.get(TARGET_ID);
    }

    public int getRiderId() {
        return this.entityData.get(RIDER_ID);
    }

    private static final double BLOCKS_TO_RIGHT = 0.70;
    private static final double BLOCKS_BEHIND = 0.75;
    private static final double BLOCKS_ABOVE = -2.5;

    @Override
    public void tick() {
        super.tick();

        Entity host = null;
        Entity rider = null;

        if (this.level().isClientSide()) {
            int targetId = this.getTargetId();
            if (targetId != -1)
                host = this.level().getEntity(targetId);

            int riderId = this.getRiderId();
            if (riderId != -1)
                rider = this.level().getEntity(riderId);
        } else {
            if (targetEntity == null && targetUuid != null && this.level() instanceof ServerLevel serverLevel) {
                targetEntity = serverLevel.getEntity(targetUuid);
            }
            host = targetEntity;

            if (riderEntity == null && riderUuid != null && this.level() instanceof ServerLevel serverLevel) {
                riderEntity = serverLevel.getEntity(riderUuid);
            }
            rider = riderEntity;
        }

        if (host != null) {
            float yawRad = host.getYRot() * ((float) Math.PI / 180F);
            double offsetX = BLOCKS_TO_RIGHT * Math.sin(yawRad) - BLOCKS_BEHIND * Math.cos(yawRad);
            double offsetZ = -BLOCKS_TO_RIGHT * Math.cos(yawRad) - BLOCKS_BEHIND * Math.sin(yawRad);

            if (this.level().isClientSide()) {
                this.setPos(host.getX() + offsetX, host.getY() + BLOCKS_ABOVE, host.getZ() + offsetZ);
            } else {
                this.teleportTo(host.getX() + offsetX, host.getY() + BLOCKS_ABOVE, host.getZ() + offsetZ);
            }

            float targetYRot = host.getYRot();
            if (rider != null) {
                targetYRot = rider.getYRot();
            }

            this.setYRot(targetYRot);
            this.yBodyRot = targetYRot;
            this.yHeadRot = targetYRot;
        }
    }

    @Override
    protected void readAdditionalSaveData(net.minecraft.world.level.storage.ValueInput valueInput) {
        super.readAdditionalSaveData(valueInput);
    }

    @Override
    protected void addAdditionalSaveData(net.minecraft.world.level.storage.ValueOutput valueOutput) {
        super.addAdditionalSaveData(valueOutput);
    }

    @Override
    public boolean hurtServer(ServerLevel serverLevel, net.minecraft.world.damagesource.DamageSource damageSource,
            float amount) {
        return false;
    }
}