package online.ihne.dimensionelytracontrol.mixin;

import net.minecraft.world.entity.player.Player;
import online.ihne.dimensionelytracontrol.event.ElytraFlightHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
abstract class PlayerMixin {
    @Inject(method = "tryToStartFallFlying", at = @At("HEAD"), cancellable = true)
    private void dimensionElytraControl$rejectFallFlyingRequest(CallbackInfoReturnable<Boolean> callback) {
        Player player = (Player) (Object) this;
        if (ElytraFlightHandler.shouldBlockFallFlying(player)) {
            callback.setReturnValue(false);
        }
    }

    @Inject(method = "startFallFlying", at = @At("HEAD"), cancellable = true)
    private void dimensionElytraControl$blockFallFlying(CallbackInfo callback) {
        Player player = (Player) (Object) this;
        if (ElytraFlightHandler.shouldBlockFallFlying(player)) {
            // Besides clearing the flag, this marks entity data as dirty so a
            // client that started flying locally receives the correction.
            player.stopFallFlying();
            callback.cancel();
        }
    }
}
