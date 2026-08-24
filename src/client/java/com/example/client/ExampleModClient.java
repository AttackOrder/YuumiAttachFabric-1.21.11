package com.example.client;

import com.example.ExampleMod;
import com.example.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.Identifier;

public class ExampleModClient implements ClientModInitializer {
    public static final ModelLayerLocation YUUMI_BOOK_LAYER = new ModelLayerLocation(
            Identifier.fromNamespaceAndPath(ExampleMod.MOD_ID, "yuumi_book"), "main");

    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(YUUMI_BOOK_LAYER, YuumiBookModel::createBodyLayer);
        EntityRendererRegistry.register(ModEntities.YUUMI_BOOK, YuumiBookRenderer::new);
    }
}