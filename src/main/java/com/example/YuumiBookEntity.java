package com.example;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import java.util.UUID;

public class YuumiBookEntity extends Mob {
    private static final EntityDataAccessor<Integer> TARGET_ID = SynchedEntityData.defineId(YuumiBookEntity.class, EntityDataSerializers.INT);

    private Entity targetEntity;
    private UUID targetUuid;

    public YuumiBookEntity(EntityType<? extends Mob> entityType, Level level) {
        super(entityType, level);
        this.setNoGravity(true);
        this.noPhysics = true;
        this.setInvulnerable(true);
        this.setSilent(true);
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
        // Do nothing
    }

    @Override
    protected void doPush(Entity entity) {
        // Do nothing
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(TARGET_ID, -1);
    }

    public void setTarget(Entity target) {
        this.targetEntity = target;
        this.targetUuid = target.getUUID();
        this.entityData.set(TARGET_ID, target.getId());
    }

    public int getTargetId() {
        return this.entityData.get(TARGET_ID);
    }

    private static final double BLOCKS_TO_RIGHT = 0.70;
    private static final double BLOCKS_BEHIND = 0.75;
    private static final double BLOCKS_ABOVE = 1.0; // 1 block below the rider (who is at 2.0)

    @Override
    public void tick() {
        super.tick();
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
    public boolean hurtServer(ServerLevel serverLevel, net.minecraft.world.damagesource.DamageSource damageSource, float amount) {
        return false;
    }
}
