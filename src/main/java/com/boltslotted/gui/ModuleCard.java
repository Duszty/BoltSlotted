package com.boltslotted.gui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.MinecraftClient;

public class ModuleCard {
    public String name;
    public boolean enabled=false;

    public ModuleCard(String name){
        this.name=name;
    }

    public void render(DrawContext ctx,int x,int y,int mx,int my){
        int w=200;
        int h=28;
        int bg=enabled?0xFFEE88CC:0xFF222222;

        ctx.fill(x,y,x+w,y+h,bg);
        ctx.drawText(MinecraftClient.getInstance().textRenderer,name,x+8,y+10,0xFFFFFFFF,false);
    }

    public void click(double mx,double my,int x,int y){
        if(mx>=x && mx<=x+200 && my>=y && my<=y+28){
            enabled=!enabled;
        }
    }
}
