package online.ihne.dimensionelytracontrol;

import com.mojang.logging.LogUtils;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import online.ihne.dimensionelytracontrol.event.DimensionTravelHandler;
import online.ihne.dimensionelytracontrol.event.PlayerFlightTickHandler;
import online.ihne.dimensionelytracontrol.gamerule.ModGameRules;
import org.slf4j.Logger;

@Mod(DimensionElytraControl.MOD_ID)
public final class DimensionElytraControl {
    public static final String MOD_ID = "dimensionelytracontrol";
    private static final Logger LOGGER = LogUtils.getLogger();

    public DimensionElytraControl() {
        ModGameRules.register();

        NeoForge.EVENT_BUS.addListener(DimensionTravelHandler::onEntityTravelToDimension);
        NeoForge.EVENT_BUS.addListener(PlayerFlightTickHandler::onPlayerTick);

        LOGGER.info("Dimension and Elytra Control loaded");
    }
}
