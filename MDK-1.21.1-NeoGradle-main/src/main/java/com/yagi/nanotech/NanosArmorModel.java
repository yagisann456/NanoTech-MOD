package com.yagi.nanotech;

import software.bernie.geckolib.model.GeoModel;
import net.minecraft.resources.ResourceLocation;

/**
 * ナノスアーマーの3Dモデル定義
 * GeckoLibを使用してアニメーション対応
 */
public class NanosArmorModel extends GeoModel<NanosArmor> {
    
    @Override
    public ResourceLocation getModelResource(NanosArmor object) {
        return ResourceLocation.fromNamespaceAndPath("nanotech", "geo/nano_armor.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(NanosArmor object) {
        return ResourceLocation.fromNamespaceAndPath("nanotech", "textures/armor/nano_armor.png");
    }

    @Override
    public ResourceLocation getAnimationResource(NanosArmor animatable) {
        return ResourceLocation.fromNamespaceAndPath("nanotech", "animations/nano_armor.animation.json");
    }
}
