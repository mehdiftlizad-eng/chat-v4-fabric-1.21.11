package com.skidsolutions.v4;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public final class ChatV4Screen extends Screen {
    public ChatV4Screen() {
        super(Text.literal("Chat V4 - Minecraft 1.21.11 Fabric"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, 14, 0xFFFFFFFF);

        int x = 20;
        int y = 42;
        for (ModuleRegistry.Category category : ModuleRegistry.Category.values()) {
            context.drawTextWithShadow(this.textRenderer, "[" + category.name() + "]", x, y, 0xFFAAAAAA);
            y += 12;

            for (ModuleRegistry.Module module : ModuleRegistry.getModules(category)) {
                int color = module.enabled ? 0xFF55FF55 : 0xFFFFFFFF;
                context.drawTextWithShadow(this.textRenderer,
                        (module.enabled ? "[ON] " : "[OFF] ") + module.name,
                        x + 6, y, color);
                y += 11;
            }
            y += 6;
        }

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        double mouseX = click.x();
        double mouseY = click.y();
        int button = click.button();

        if (button == 0) {
            int x = 26;
            int y = 54;

            for (ModuleRegistry.Category category : ModuleRegistry.Category.values()) {
                y += 12;
                for (ModuleRegistry.Module module : ModuleRegistry.getModules(category)) {
                    int textWidth = this.textRenderer.getWidth(module.name) + 50;
                    if (mouseX >= x && mouseX <= x + textWidth
                            && mouseY >= y - 2 && mouseY <= y + 9) {
                        module.enabled = !module.enabled;
                        ConfigManager.save();
                        return true;
                    }
                    y += 11;
                }
                y += 6;
            }
        }

        return super.mouseClicked(click, doubled);
    }
}
