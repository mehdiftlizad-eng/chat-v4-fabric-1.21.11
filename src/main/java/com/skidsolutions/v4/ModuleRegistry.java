package com.skidsolutions.v4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ModuleRegistry {
    public enum Category { COMBAT, MOVEMENT, WORLD, RENDER, UTILITY, HUD, NONE }

    public static final class Module {
        public final String name;
        public final Category category;
        public boolean enabled;

        public Module(String name, Category category) {
            this.name = name;
            this.category = category;
        }
    }

    private static final Map<String, Module> MODULES = new LinkedHashMap<String, Module>();

    public static void initialize() {
        if (!MODULES.isEmpty()) return;

        addCombat("AimAssist"); addCombat("LeftClicker"); addCombat("RightClicker");
        addCombat("Triggerbot"); addCombat("Reach"); addCombat("Velocity");
        addCombat("Sprint"); addCombat("WTap"); addCombat("HitFlick");
        addCombat("HitSelect"); addCombat("BlockHit"); addCombat("JumpReset");
        addCombat("SilentAura"); addCombat("ShieldBreaker"); addCombat("CrystalAura");
        addCombat("BowAimbot"); addCombat("AutoMace"); addCombat("KnockbackDelay");

        addWorld("FakeLag"); addWorld("ChestSteal"); addWorld("FastPlace");
        addWorld("BedBreaker"); addWorld("XRay"); addWorld("AntiAFK");
        addWorld("MurderFinder");

        addRender("ESP"); addRender("ESP2D"); addRender("ESP3D");
        addRender("ESPSkeleton"); addRender("ESPOutline"); addRender("NameTags");
        addRender("Tracers"); addRender("Chams"); addRender("StorageESP");
        addRender("ItemESP"); addRender("SpawnerFinder"); addRender("Search");
        addRender("BedPlates"); addRender("Trajectories"); addRender("Projectiles");
        addRender("Arrows"); addRender("PearlESP"); addRender("Health");
        addRender("Indicators"); addRender("Explosions"); addRender("Freecam");
        addRender("Fullbright"); addRender("AntiDebuff");

        addUtility("InventoryFill"); addUtility("InventoryCleaner"); addUtility("InvCleaner");
        addUtility("AutoArmor"); addUtility("AutoTotem"); addUtility("AutoTool");
        addUtility("AutoHotbar"); addUtility("AutoPearl"); addUtility("AutoMace");
        addUtility("AutoFish"); addUtility("ArmorSwitch"); addUtility("BlockIn");
        addUtility("MLG"); addUtility("NoClickDelay");

        addHud("FpsDisplay"); addHud("Clock"); addHud("Coordinates"); addHud("Compass");
        addHud("Scoreboard"); addHud("PotionEffects"); addHud("ArmorStatus");
        addHud("Keystrokes"); addHud("ReachDisplay"); addHud("NoHurtCamera");
        addHud("NoHurtDelay"); addHud("NoFog"); addHud("NoClickDelay");
        addHud("InventoryBlur"); addHud("FreeLook"); addHud("BlockOverlay");
        addHud("BlockhitAnimation"); addHud("WeatherChanger"); addHud("TimeChanger");

        add(Category.NONE, "TextGui"); add(Category.NONE, "ConfigSettings");
    }

    private static void addCombat(String name) { add(Category.COMBAT, name); }
    private static void addWorld(String name) { add(Category.WORLD, name); }
    private static void addRender(String name) { add(Category.RENDER, name); }
    private static void addUtility(String name) { add(Category.UTILITY, name); }
    private static void addHud(String name) { add(Category.HUD, name); }

    private static void add(Category category, String name) { MODULES.put(name, new Module(name, category)); }

    public static List<Module> getModules(Category category) {
        List<Module> result = new ArrayList<Module>();
        for (Module module : MODULES.values()) {
            if (module.category == category) result.add(module);
        }
        return Collections.unmodifiableList(result);
    }

    public static Module get(String name) { return MODULES.get(name); }
}
