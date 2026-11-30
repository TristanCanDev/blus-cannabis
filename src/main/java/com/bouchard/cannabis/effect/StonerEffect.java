package com.bouchard.cannabis.effect;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public class StonerEffect extends MobEffect{

    protected StonerEffect(){
        super(MobEffectCategory.NEUTRAL, 0x63b063);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier){
        return true; // Apply every tick (how do I/ should I change this? What effects are only every couple ticks and how do I configure this to do something similar to those effects?)
    }

    @Override 
    public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier){
        if(entity instanceof Player){
            
            

        }

        return super.applyEffectTick(level, entity, amplifier);
    }

}