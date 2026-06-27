package com.yagi.nanotech;

import software.bernie.geckolib.model.GeoModel;
import net.minecraft.resources.ResourceLocation;

public class NanosItemModel extends GeoModel<NanosItem> {
    @Override
    public ResourceLocation getModelResource(NanosItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("nanotech", "geo/nanos.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(NanosItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("nanotech", "textures/item/nanos.png");
    }

    @Override
    public ResourceLocation getAnimationResource(NanosItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("nanotech", "animations/nanos.animation.json");
    }
}