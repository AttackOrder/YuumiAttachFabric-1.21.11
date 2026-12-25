package com.yuumizoomi.yuumiattach.client;

import com.yuumizoomi.yuumiattach.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public class YuumiAttachClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(ModEntities.YUUMI_BOOK, context -> new YuumiBookRenderer(context));
    }
}