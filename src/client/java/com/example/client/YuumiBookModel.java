package com.example.client;

import com.example.YuumiBookEntity;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

public class YuumiBookModel extends EntityModel<LivingEntityRenderState> {
    private final ModelPart root;

    public YuumiBookModel(ModelPart root) {
        super(root);
        this.root = root;
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        partdefinition.addOrReplaceChild("cube_1", CubeListBuilder.create().texOffs(0, 18).addBox(-1F, 0F, -8F, 2F, 2F, 16F), PartPose.offsetAndRotation(0F, 0F, 0F, 0.0F, 0.0F, 0.0F));
        partdefinition.addOrReplaceChild("cube_2", CubeListBuilder.create().texOffs(0, 0).addBox(-12F, -0.2F, -8F, 11F, 2.0F, 16F), PartPose.offsetAndRotation(1F, 0F, 0F, 0.0F, 0.0F, -0.3490658503988659F));
        partdefinition.addOrReplaceChild("cube_3", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(1F, -0.2F, -8F, 11F, 2.0F, 16F), PartPose.offsetAndRotation(-1F, 0F, 0F, 0.0F, 0.0F, 0.3490658503988659F));
        return LayerDefinition.create(meshdefinition, 32, 32);
    }

    @Override
    public void setupAnim(LivingEntityRenderState state) {
        super.setupAnim(state);
        this.root.xRot = (float) Math.PI;
        this.root.yRot = (float) Math.PI;
    }
}
