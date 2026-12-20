package com.skidsolutions.v4;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;

public final class ModuleRuntime {
    private final MinecraftClient client;

    public ModuleRuntime() {
        this.client = MinecraftClient.getInstance();
        register();
    }

    private void register() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null || client.world == null) return;

            ModuleRegistry.Module sprint = ModuleRegistry.get("Sprint");
            if (sprint != null && sprint.enabled && !client.player.isSneaking()
                    && client.player.forwardSpeed > 0.0F && client.player.isOnGround()) {
                client.player.setSprinting(true);
            }

            ModuleRegistry.Module fastPlace = ModuleRegistry.get("FastPlace");
            if (fastPlace != null && fastPlace.enabled) {
                client.options.getUseKey().setPressed(true);
            }

            ModuleRegistry.Module jumpReset = ModuleRegistry.get("JumpReset");
            if (jumpReset != null && jumpReset.enabled
                    && client.player.isOnGround() && client.player.fallDistance > 1.0F) {
                client.player.jump();
            }

            ModuleRegistry.Module aimAssist = ModuleRegistry.get("AimAssist");
            if (aimAssist != null && aimAssist.enabled) {
                aimAssist(client);
            }

            ModuleRegistry.Module velocity = ModuleRegistry.get("Velocity");
            if (velocity != null && velocity.enabled && client.player.hurtTime > 0) {
                client.player.setVelocity(client.player.getVelocity().multiply(0.6D, 0.6D, 0.6D));
            }

            ConfigManager.save();
        });
    }

    private void aimAssist(MinecraftClient client) {
        if (client.world == null || client.player == null) return;

        net.minecraft.entity.Entity target = null;
        double nearest = 4.0D;

        for (net.minecraft.entity.Entity entity : client.world.getEntities()) {
            if (entity == client.player || !(entity instanceof net.minecraft.entity.player.PlayerEntity)) continue;
            double distance = client.player.distanceTo(entity);
            if (distance < nearest) {
                nearest = distance;
                target = entity;
            }
        }

        if (target == null) return;

        double dx = target.getX() - client.player.getX();
        double dz = target.getZ() - client.player.getZ();
        double dy = target.getY() + target.getStandingEyeHeight() - client.player.getY() - client.player.getStandingEyeHeight();

        float yaw = (float) (Math.toDegrees(Math.atan2(dz, dx)) - 90.0D);
        float pitch = (float) -Math.toDegrees(Math.atan2(dy, Math.sqrt(dx * dx + dz * dz)));
        float yawDelta = ((yaw - client.player.getYaw()) + 540.0F) % 360.0F - 180.0F;

        client.player.setYaw(client.player.getYaw() + yawDelta * 0.12F);
        client.player.setPitch(client.player.getPitch() + (pitch - client.player.getPitch()) * 0.12F);
    }
}
