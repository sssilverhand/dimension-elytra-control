package online.ihne.dimensionelytracontrol.event;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.event.entity.EntityTravelToDimensionEvent;
import online.ihne.dimensionelytracontrol.gamerule.ModGameRules;

public final class DimensionTravelHandler {
    private DimensionTravelHandler() {
    }

    public static void onEntityTravelToDimension(EntityTravelToDimensionEvent event) {
        if (event.getEntity().level().isClientSide()) {
            return;
        }

        ResourceKey<Level> destination = event.getDimension();
        if (Level.END.equals(destination)
                && event.getEntity().level().getGameRules().getBoolean(ModGameRules.DISABLE_END)) {
            event.setCanceled(true);
        } else if (Level.NETHER.equals(destination)
                && event.getEntity().level().getGameRules().getBoolean(ModGameRules.DISABLE_NETHER)) {
            event.setCanceled(true);
        }
    }
}
