package online.ihne.dimensionelytracontrol.gamerule;

import net.minecraft.world.level.GameRules;

public final class ModGameRules {
    public static final GameRules.Key<GameRules.BooleanValue> DISABLE_END =
            registerBoolean("disableEnd");
    public static final GameRules.Key<GameRules.BooleanValue> DISABLE_ELYTRA_FLIGHT =
            registerBoolean("disableElytraFlight");
    public static final GameRules.Key<GameRules.BooleanValue> DISABLE_NETHER =
            registerBoolean("disableNether");

    private ModGameRules() {
    }

    public static void register() {
        // Loading this class initializes and registers all keys before a world is loaded.
    }

    private static GameRules.Key<GameRules.BooleanValue> registerBoolean(String name) {
        return GameRules.register(name, GameRules.Category.MISC, GameRules.BooleanValue.create(false));
    }
}
