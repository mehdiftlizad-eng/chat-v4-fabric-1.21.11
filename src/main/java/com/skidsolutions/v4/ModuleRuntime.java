package com.skidsolutions.v4;

public final class ModuleRuntime {
    public ModuleRuntime() {
        ModuleRegistry.initialize();
    }

    public boolean isEnabled(String name) {
        ModuleRegistry.Module module = ModuleRegistry.get(name);
        return module != null && module.enabled;
    }
}
