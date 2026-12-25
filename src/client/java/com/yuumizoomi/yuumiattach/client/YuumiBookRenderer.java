package com.yuumizoomi.yuumiattach.client;

import com.yuumizoomi.yuumiattach.YuumiBookEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class YuumiBookRenderer extends GeoEntityRenderer<YuumiBookEntity, YuumiBookRenderState> {
    public YuumiBookRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new YuumiBookGeoModel());
    }
}
