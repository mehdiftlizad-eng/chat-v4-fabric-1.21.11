package com.skidsolutions.v4;

import java.util.LinkedHashMap;
import java.util.Map;

public final class FeatureSettings {
    private static final Map<String, Double> doubles = new LinkedHashMap<String, Double>();
    private static final Map<String, Boolean> booleans = new LinkedHashMap<String, Boolean>();

    public static double getDouble(String key, double fallback) {
        Double value = doubles.get(key);
        return value == null ? fallback : value;
    }

    public static boolean getBoolean(String key, boolean fallback) {
        Boolean value = booleans.get(key);
        return value == null ? fallback : value;
    }

    public static void setDouble(String key, double value) { doubles.put(key, value); }
    public static void setBoolean(String key, boolean value) { booleans.put(key, value); }

    static {
        setDouble("AimAssist.Distance", 4.0D);
        setDouble("AimAssist.Speed", 12.0D);
        setDouble("Reach.Distance", 3.2D);
        setDouble("Velocity.Horizontal", 60.0D);
        setDouble("Velocity.Vertical", 60.0D);
        setDouble("FakeLag.Delay", 100.0D);
        setDouble("Clicker.MinCPS", 8.0D);
        setDouble("Clicker.MaxCPS", 12.0D);

        setBoolean("InventoryCleaner.DropGarbage", true);
        setBoolean("ChestSteal.IgnoreNBT", false);
        setBoolean("Visual.ESP.Invisible", false);
        setBoolean("Visual.ESP.Teammates", false);
        setBoolean("Nametags.Health", true);
        setBoolean("Nametags.Distance", true);
    }
}
