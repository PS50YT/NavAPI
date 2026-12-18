package online.navapi.api;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Platform-neutral NavAPI entry point. A platform module installs its adapter
 * during startup; common code never imports Fabric or Bukkit classes.
 */
public final class NavAPI {
    private static final AtomicReference<Platform> PLATFORM = new AtomicReference<>();

    private NavAPI() {}

    public static void initialize(Platform platform) {
        Objects.requireNonNull(platform, "platform");
        if (!PLATFORM.compareAndSet(null, platform)) {
            throw new IllegalStateException("NavAPI has already been initialized");
        }
        platform.logger().info("NavAPI initialized on " + platform.name());
    }

    public static Platform platform() {
        Platform platform = PLATFORM.get();
        if (platform == null) throw new IllegalStateException("NavAPI is not initialized yet");
        return platform;
    }

    public static boolean isInitialized() {
        return PLATFORM.get() != null;
    }

    /** Allows controlled shutdown/reload by the owning platform adapter. */
    public static void shutdown() {
        PLATFORM.set(null);
    }
}
