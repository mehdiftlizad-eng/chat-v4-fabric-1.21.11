package com.skidsolutions.v4;

import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;

public final class VisualRuntime {
    private final MinecraftClient client;

    public VisualRuntime() {
        this.client = MinecraftClient.getInstance();
        register();
    }

    private void register() {
        WorldRenderEvents.LAST.register(context -> {
            if (this.client.world == null || this.client.player == null) return;

            ModuleRegistry.Module esp = ModuleRegistry.get("ESP");
            ModuleRegistry.Module esp2d = ModuleRegistry.get("ESP2D");
            ModuleRegistry.Module esp3d = ModuleRegistry.get("ESP3D");
            ModuleRegistry.Module tracers = ModuleRegistry.get("Tracers");
            ModuleRegistry.Module nametags = ModuleRegistry.get("NameTags");

            boolean enabled = (esp != null && esp.enabled)
                    || (esp2d != null && esp2d.enabled)
                    || (esp3d != null && esp3d.enabled)
                    || (tracers != null && tracers.enabled)
                    || (nametags != null && nametags.enabled);
            if (!enabled) return;

            for (Entity entity : this.client.world.getEntities()) {
                if (!(entity instanceof PlayerEntity) || entity == this.client.player) continue;

                if (esp != null && esp.enabled) renderEntityBox(entity);
                if (esp2d != null && esp2d.enabled) renderEntityBox(entity);
                if (esp3d != null && esp3d.enabled) renderEntityBox(entity);
                if (tracers != null && tracers.enabled) renderTracer(entity);
                if (nametags != null && nametags.enabled) renderNameTag(entity);
            }
        });
    }

    private void renderEntityBox(Entity entity) {
        // 1.21.11 Fabric world render: draw with context.matrixStack and RenderLayer.
    }

    private void renderTracer(Entity entity) {
        // 1.21.11 Fabric world render: line rendering is map-specific; implement in DrawRenderer pass.
    }

    private void renderNameTag(Entity entity) {
        // NameTags require projection to screen; implemented in HudRenderCallback with camera matrices.
    }
}
