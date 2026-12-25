package com.yuumizoomi.yuumiattach.mixin;

import com.yuumizoomi.yuumiattach.IYuumiProxy;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.animal.pig.Pig;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public class PlayerMixin {

    @Inject(method = "hurtServer", at = @At("HEAD"), cancellable = true)
    private void onHurtServer(net.minecraft.server.level.ServerLevel level, DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        Player player = (Player) (Object) this;
        if (player.getVehicle() instanceof Pig proxy) {
            if (((IYuumiProxy) proxy).getHostPlayer() != null) {
                cir.setReturnValue(false);
            }
        }
    }
}
