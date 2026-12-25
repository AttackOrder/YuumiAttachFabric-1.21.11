package com.yuumizoomi.yuumiattach.mixin;

import com.yuumizoomi.yuumiattach.IYuumiProxy;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.pig.Pig;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.UUID;

@Mixin(Mob.class)
public class PigMixin implements IYuumiProxy {

    @Unique
    private UUID hostPlayer;
    @Unique
    private UUID riderPlayer;

    private static final double BLOCKS_TO_RIGHT = 0.70;
    private static final double BLOCKS_BEHIND = 0.75;

    @Unique
    private UUID bookUuid;

    @Override
    public UUID getHostPlayer() {
        return hostPlayer;
    }

    @Override
    public void setHostPlayer(UUID uuid) {
        this.hostPlayer = uuid;
    }

    @Override
    public UUID getRiderPlayer() {
        return riderPlayer;
    }

    @Override
    public void setRiderPlayer(UUID uuid) {
        this.riderPlayer = uuid;
    }

    @Override
    public UUID getBookUuid() {
        return bookUuid;
    }

    @Override
    public void setBookUuid(UUID uuid) {
        this.bookUuid = uuid;
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void onTick(CallbackInfo ci) {
        if ((Object) this instanceof Pig proxy) {
            if (this.hostPlayer != null) {
                if (!proxy.level().isClientSide()) {
                    Player host = proxy.level().getPlayerByUUID(this.hostPlayer);

                    if (host != null && host.isAlive() && proxy.isVehicle()) {
                        float yawRad = host.getYRot() * ((float) Math.PI / 180F);
                        double offsetX = BLOCKS_TO_RIGHT * Math.sin(yawRad) - BLOCKS_BEHIND * Math.cos(yawRad);
                        double offsetZ = -BLOCKS_TO_RIGHT * Math.cos(yawRad) - BLOCKS_BEHIND * Math.sin(yawRad);
                        proxy.teleportTo(host.getX() + offsetX, host.getY() + 2.0, host.getZ() + offsetZ);
                        proxy.setYRot(host.getYRot());

                        if (this.bookUuid != null) {
                            net.minecraft.world.entity.Entity book = ((net.minecraft.server.level.ServerLevel) proxy
                                    .level()).getEntity(this.bookUuid);
                            if (book != null) {
                                book.teleportTo(host.getX() + offsetX, host.getY() + 1.25, host.getZ() + offsetZ);
                                
                                float bookYRot = host.getYRot();
                                if (this.riderPlayer != null) {
                                    Player rider = proxy.level().getPlayerByUUID(this.riderPlayer);
                                    if (rider != null) {
                                        bookYRot = rider.getYRot();
                                    }
                                }
                                book.setYRot(bookYRot);
                                if (book instanceof net.minecraft.world.entity.LivingEntity livingBook) {
                                    livingBook.yBodyRot = bookYRot;
                                    livingBook.yHeadRot = bookYRot;
                                }
                            }
                        }
                    } else if (proxy.tickCount > 20 || !proxy.isVehicle()) {
                        if (this.riderPlayer != null) {
                            Player rider = proxy.level().getPlayerByUUID(this.riderPlayer);
                            if (rider != null && rider.getAttribute(Attributes.SCALE) != null) {
                                rider.getAttribute(Attributes.SCALE).setBaseValue(1.0);
                            }
                        }

                        if (this.bookUuid != null) {
                            net.minecraft.world.entity.Entity book = ((net.minecraft.server.level.ServerLevel) proxy
                                    .level()).getEntity(this.bookUuid);
                            if (book != null) {
                                book.discard();
                            }
                        }

                        proxy.discard();
                    }
                }
            }
        }
    }
}
