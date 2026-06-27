package com.yagi.nanotech;

import software.bernie.geckolib.model.GeoModel;
import net.minecraft.resources.ResourceLocation;

/**
 * ナノスアイテムの3Dモデル定義
 * GeckoLibを使用してアニメーション対応
 */
public class NanosItemModel extends GeoModel<NanosItem> {
    
    @Override
    public ResourceLocation getModelResource(NanosItem object) {
        return ResourceLocation.fromNamespaceAndPath("nanotech", "geo/nanos.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(NanosItem object) {
        return ResourceLocation.fromNamespaceAndPath("nanotech", "textures/item/nanos.png");
    }

    @Override
    public ResourceLocation getAnimationResource(NanosItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("nanotech", "animations/nanos.animation.json");
    }
}
