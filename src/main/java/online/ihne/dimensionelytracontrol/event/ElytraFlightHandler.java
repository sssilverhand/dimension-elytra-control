package online.ihne.dimensionelytracontrol.event;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import online.ihne.dimensionelytracontrol.gamerule.ModGameRules;

public final class ElytraFlightHandler {
    private ElytraFlightHandler() {
    }

    public static boolean shouldBlockFallFlying(LivingEntity entity) {
        return entity instanceof Player player
                && !player.level().isClientSide()
                && player.level().getGameRules().getBoolean(ModGameRules.DISABLE_ELYTRA_FLIGHT);
    }
}
