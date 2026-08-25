package utils;

import java.io.InputStream;
import java.util.Properties;

public final class Config {
    private static final Properties P = new Properties();
    static {
        try (InputStream in = Config.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (in == null) throw new IllegalStateException("config.properties not found");
            P.load(in);
        } catch (Exception e) {
            throw new RuntimeException("Cannot load config.properties", e);
        }
    }
    private Config() {}
    public static String get(String key) {
        String sys = System.getProperty(key);
        if (sys != null && !sys.isBlank()) return sys;
        String env = System.getenv("UNACADEMY_" + key.toUpperCase().replaceAll("[^A-Z0-9]", "_"));
        if (env != null && !env.isBlank()) return env;
        return P.getProperty(key, "");
    }
    public static boolean bool(String key) { return Boolean.parseBoolean(get(key)); }
    public static int integer(String key) { return Integer.parseInt(get(key)); }
}
