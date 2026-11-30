package com.bouchard.cannabis.enchantment;

import com.bouchard.cannabis.BluSCannabis;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.enchantment.Enchantment;

public class ModEnchantments {
    
    // Infusion enchantment.. 
    public static final ResourceKey<Enchantment> INFUSED = key("infused");

    private static ResourceKey<Enchantment> key(String path){
        Identifier id = BluSCannabis.id(path);
        return ResourceKey.create(Registries.ENCHANTMENT, id);
    }

}
