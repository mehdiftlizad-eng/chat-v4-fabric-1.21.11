package com.skidsolutions.v4;

public final class VisualRuntime {
    public VisualRuntime() {
        ModuleRegistry.initialize();
    }

    public boolean isVisualEnabled() {
        for (ModuleRegistry.Category category : ModuleRegistry.Category.values()) {
            for (ModuleRegistry.Module module : ModuleRegistry.getModules(category)) {
                if (module.category == ModuleRegistry.Category.RENDER && module.enabled) return true;
            }
        }
        return false;
    }
}
