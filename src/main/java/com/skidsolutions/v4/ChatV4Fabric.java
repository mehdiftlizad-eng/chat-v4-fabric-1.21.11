package com.skidsolutions.v4;

import net.fabricmc.api.ClientModInitializer;

public final class ChatV4Fabric implements ClientModInitializer {
    public static final String MOD_ID = "chatv4";

    @Override
    public void onInitializeClient() {
        ModuleRegistry.initialize();
        ConfigManager.load();
        new ModuleRuntime();
        new VisualRuntime();
    }
}
