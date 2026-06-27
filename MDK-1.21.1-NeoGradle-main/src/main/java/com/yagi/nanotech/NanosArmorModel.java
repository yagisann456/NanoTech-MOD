package com.yagi.nanotech;

import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class NanosArmorModel extends GeoModel<NanosArmor> {
    @Override
    public ResourceLocation getModelResource(NanosArmor animatable) {
        return ResourceLocation.fromNamespaceAndPath("nanotech", "geo/nano_armor.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(NanosArmor animatable) {
        return ResourceLocation.fromNamespaceAndPath("nanotech", "textures/item/nano_armor.png");
    }

    @Override
    public ResourceLocation getAnimationResource(NanosArmor animatable) {
        return ResourceLocation.fromNamespaceAndPath("nanotech", "animations/nano_armor.animation.json");
    }
}