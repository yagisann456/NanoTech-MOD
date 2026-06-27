package com.yagi.nanotech;

import software.bernie.geckolib.renderer.GeoArmorRenderer;

public class NanosArmorRenderer extends GeoArmorRenderer<NanosArmor> {
    public NanosArmorRenderer() {
        super(new NanosArmorModel());
    }
}