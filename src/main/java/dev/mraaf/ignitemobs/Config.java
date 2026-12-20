package dev.mraaf.ignitemobs;

import net.fabricmc.loader.api.FabricLoader;
import java.nio.file.*;
import java.util.Properties;

public class Config {
    public static int IGNITE_SECONDS = 8;

    public static void load() {
        Path path = FabricLoader.getInstance().getConfigDir().resolve("ignitemobs.properties");
        Properties props = new Properties();
        try {
            if (Files.exists(path)) {
                props.load(Files.newInputStream(path));
                IGNITE_SECONDS = Integer.parseInt(props.getProperty("ignite_seconds", "8").trim());
            } else {
                props.setProperty("ignite_seconds", "8");
                props.store(Files.newOutputStream(path), null);
            }
        } catch (Exception ignored) {}
    }
}
