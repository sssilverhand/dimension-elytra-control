package online.ihne.dimensionelytracontrol.event;

import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

public final class PlayerFlightTickHandler {
    private PlayerFlightTickHandler() {
    }

    public static void onPlayerTick(PlayerTickEvent.Pre event) {
        Player player = event.getEntity();
        if (!player.level().isClientSide()
                && player.isFallFlying()
                && ElytraFlightHandler.shouldBlockFallFlying(player)) {
            player.stopFallFlying();
        }
    }
}
