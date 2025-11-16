package com.boltslotted.modules;

import com.boltslotted.gui.ModuleCard;
import net.minecraft.client.gui.DrawContext;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    public static List<ModuleCard> modules = new ArrayList<>();
    private static int scrollOffset = 0; // scrolling offset
    private static final int MODULE_SPACING = 35; // space between modules
    private static final int VISIBLE_COUNT = 6; // how many modules visible at once

    static {
        // Add all your modules here
        modules.add(new ModuleCard("AimAssist"));
        modules.add(new ModuleCard("Velocity"));
        modules.add(new ModuleCard("ESP"));
        modules.add(new ModuleCard("Speed"));
        modules.add(new ModuleCard("AutoClicker"));
        modules.add(new ModuleCard("FullBright"));
        modules.add(new ModuleCard("NoFall"));
        modules.add(new ModuleCard("Criticals"));
        modules.add(new ModuleCard("KillAura"));
        modules.add(new ModuleCard("Scaffold"));
        modules.add(new ModuleCard("Fly"));
        modules.add(new ModuleCard("XRay"));
        modules.add(new ModuleCard("Step"));
        modules.add(new ModuleCard("Tracers"));
        modules.add(new ModuleCard("AntiBot"));
        modules.add(new ModuleCard("FastPlace"));
        modules.add(new ModuleCard("FastBreak"));
        modules.add(new ModuleCard("AutoSoup"));
        modules.add(new ModuleCard("Blink"));
        modules.add(new ModuleCard("Timer"));
        modules.add(new ModuleCard("Reach"));
        modules.add(new ModuleCard("ESP Boxes"));
        modules.add(new ModuleCard("ChestESP"));
        modules.add(new ModuleCard("PotionEffects"));
        modules.add(new ModuleCard("InventoryCleaner"));
        modules.add(new ModuleCard("AutoArmor"));
        modules.add(new ModuleCard("AutoTool"));
        modules.add(new ModuleCard("NoWeather"));
        modules.add(new ModuleCard("NoFog"));
    }

    // Called every render frame to draw modules
    public static void renderModules(DrawContext ctx, int x, int y, int mx, int my) {
        int offset = -scrollOffset;

        for (ModuleCard m : modules) {
            // Only render visible modules
            if (offset + MODULE_SPACING > -MODULE_SPACING && offset < MODULE_SPACING * VISIBLE_COUNT) {
                m.render(ctx, x, y + offset, mx, my);
            }
            offset += MODULE_SPACING;
        }
    }

    // Scroll the module list up/down
    public static void scroll(int delta) {
        scrollOffset += delta * 10; // scroll speed
        int maxOffset = Math.max(0, (modules.size() - VISIBLE_COUNT) * MODULE_SPACING);
        if (scrollOffset < 0) scrollOffset = 0;
        if (scrollOffset > maxOffset) scrollOffset = maxOffset;
    }
}
