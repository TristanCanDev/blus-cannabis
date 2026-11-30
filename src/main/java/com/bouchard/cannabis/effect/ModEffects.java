package com.bouchard.cannabis.effect;


import com.bouchard.cannabis.BluSCannabis;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;

public class ModEffects implements ModInitializer{
    
    public static final Holder<MobEffect> STONER = Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, BluSCannabis.id("stoner"), new StonerEffect());
    
    @Override 
    public void onInitialize(){
        
    }

    public static void initialize(){
        
    }

}
