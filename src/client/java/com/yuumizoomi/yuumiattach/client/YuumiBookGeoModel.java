package com.yuumizoomi.yuumiattach.client;

import com.yuumizoomi.yuumiattach.YuumiAttachMod;
import com.yuumizoomi.yuumiattach.YuumiBookEntity;
import net.minecraft.resources.Identifier;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.base.GeoRenderState;

public class YuumiBookGeoModel extends GeoModel<YuumiBookEntity> {
    @Override
    public Identifier getModelResource(GeoRenderState renderState) {
        return Identifier.fromNamespaceAndPath(YuumiAttachMod.MOD_ID, "geo/chair.geo.json");
    }

    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        return Identifier.fromNamespaceAndPath(YuumiAttachMod.MOD_ID, "textures/entity/chair.png");
    }

    @Override
    public Identifier getAnimationResource(YuumiBookEntity animatable) {
        return Identifier.fromNamespaceAndPath(YuumiAttachMod.MOD_ID, "animations/chair.animation.json");
    }
}
