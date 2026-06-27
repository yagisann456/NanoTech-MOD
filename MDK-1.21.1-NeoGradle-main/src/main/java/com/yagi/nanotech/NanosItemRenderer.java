package com.yagi.nanotech;

import software.bernie.geckolib.renderer.GeoItemRenderer;

public class NanosItemRenderer extends GeoItemRenderer<NanosItem> {
    public NanosItemRenderer() {
        super(new NanosItemModel());
    }
}