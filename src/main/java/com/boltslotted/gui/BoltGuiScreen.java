package com.boltslotted.gui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import com.boltslotted.modules.ModuleManager;

import org.lwjgl.glfw.GLFW;
import net.minecraft.client.MinecraftClient;

public class BoltGuiScreen extends Screen {
    private float anim = 0f;
    private boolean opening = true;

    private int mouseX, mouseY;

    public BoltGuiScreen() {
        super(Text.literal("BoltSlotted"));
    }

    @Override
    public void tick() {
        // Slide + fade animation
        anim += opening ? 0.08f : -0.08f;
        if (anim < 0) anim = 0;
        if (anim > 1) anim = 1;
    }

    @Override
    public void close() {
        opening = false;
        if (anim <= 0.05f) super.close();
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        this.mouseX = mouseX;
        this.mouseY = mouseY;

        int w = width;
        int h = height;

        // Background fade
        ctx.fill(0, 0, w, h, (int)(120 * anim) << 24);

        int boxW = 260;
        int boxH = 300;

        // Slide animation
        int x = (int)(w / 2 - boxW / 2);
        int y = (int)(h / 2 - boxH / 2 - (30 * (1 - anim)));

        int bgColor = 0xFF0F0F0F;
        ctx.fill(x, y, x + boxW, y + boxH, bgColor);

        // Title
        ctx.drawText(textRenderer, "BoltSlotted", x + 20, y + 15, 0xFFFFAACC, false);

        // Render modules with scrolling
        ModuleManager.renderModules(ctx, x + 20, y + 50, mouseX, mouseY);

        super.render(ctx, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double amount) {
        // Scroll modules with mouse wheel
        ModuleManager.scroll((int) -amount); // invert if needed
        return true;
    }

    // Optional: detect key press to close GUI
    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_ESCAPE) {
            this.close();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }
}
