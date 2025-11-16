package com.boltslotted;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;
import com.boltslotted.gui.BoltGuiScreen;

public class BoltSlotted implements ModInitializer {
    private static boolean wasPressed=false;

    @Override
    public void onInitialize() {
        ClientTickEvents.END_CLIENT_TICK.register(client->{
            long window=MinecraftClient.getInstance().getWindow().getHandle();
            boolean pressed=GLFW.glfwGetKey(window,GLFW.GLFW_KEY_RIGHT_SHIFT)==GLFW.GLFW_PRESS;

            if(pressed && !wasPressed){
                client.setScreen(new BoltGuiScreen());
            }

            wasPressed=pressed;
        });
        System.out.println("BoltSlotted loaded!");
    }
}
