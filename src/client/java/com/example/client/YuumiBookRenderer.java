package com.example.client;

import com.example.YuumiBookEntity;
import com.example.ExampleMod;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

public class YuumiBookRenderer extends MobRenderer<YuumiBookEntity, LivingEntityRenderState, YuumiBookModel> {
    private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(ExampleMod.MOD_ID, "textures/entity/chair.png");

    public YuumiBookRenderer(EntityRendererProvider.Context context) {
        super(context, new YuumiBookModel(context.bakeLayer(ExampleModClient.YUUMI_BOOK_LAYER)), 0.5f);
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return TEXTURE;
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }
}
