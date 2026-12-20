package com.skidsolutions.v4;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public final class ChatV4Fabric implements ClientModInitializer {
    public static final String MOD_ID = "chatv4";
    private KeyBinding menuKey;

    @Override
    public void onInitializeClient() {
        Identifier category = Identifier.of(MOD_ID, "controls");
        menuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.chatv4.open_gui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                category
        ));

        ModuleRegistry.initialize();
        ConfigManager.load();
        new ModuleRuntime();
        new VisualRuntime();

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (menuKey.wasPressed() && client.currentScreen == null) {
                client.setScreen(new ChatV4Screen());
            }
        });

        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null) return;

            ModuleRegistry.Module fps = ModuleRegistry.get("FpsDisplay");
            if (fps != null && fps.enabled) {
                drawContext.drawText(client.textRenderer, "FPS: " + MinecraftClient.getInstance().getDebugHud().getDebugString().split(" ")[0], 4, 4, 0xFFFFFFFF, true);
            }

            ModuleRegistry.Module coords = ModuleRegistry.get("Coordinates");
            if (coords != null && coords.enabled) {
                String coordsText = String.format("XYZ: %.1f / %.1f / %.1f", client.player.getX(), client.player.getY(), client.player.getZ());
                drawContext.drawText(client.textRenderer, coordsText, 4, 16, 0xFFFFFFFF, true);
            }

            int y = 28;
            for (ModuleRegistry.Category categoryValue : ModuleRegistry.Category.values()) {
                for (ModuleRegistry.Module module : ModuleRegistry.getModules(categoryValue)) {
                    if (module.enabled) {
                        drawContext.drawText(client.textRenderer, module.name, 4, y, 0xFF55CCFF, true);
                        y += client.textRenderer.fontHeight;
                    }
                }
            }
        });
    }
}
