package online.navapi.fabric;

import net.fabricmc.api.ModInitializer;
import online.navapi.api.NavAPI;
import online.navapi.api.Platform;

import java.util.logging.Logger;

public final class NavAPIFabric implements ModInitializer {
    private static final Logger LOGGER = Logger.getLogger("NavAPI");

    @Override
    public void onInitialize() {
        NavAPI.initialize(new Platform() {
            @Override public String name() { return "Fabric"; }
            @Override public Logger logger() { return LOGGER; }
        });
        LOGGER.info("NavAPI Fabric adapter loaded.");
    }
}
