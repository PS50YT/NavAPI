package online.navapi.api;

import java.util.logging.Logger;

/** Minimal services shared by all NavAPI platform implementations. */
public interface Platform {
    String name();
    Logger logger();
}
