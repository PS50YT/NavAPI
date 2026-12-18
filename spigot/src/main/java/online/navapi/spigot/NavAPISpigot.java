package online.navapi.spigot;

import online.navapi.api.NavAPI;
import online.navapi.api.Platform;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.logging.Logger;

public final class NavAPISpigot extends JavaPlugin {
    @Override
    public void onEnable() {
        Logger logger = getLogger();
        NavAPI.initialize(new Platform() {
            @Override public String name() { return "Spigot"; }
            @Override public Logger logger() { return logger; }
        });
        logger.info("NavAPI Spigot adapter enabled.");
    }

    @Override
    public void onDisable() {
        NavAPI.shutdown();
    }
}
