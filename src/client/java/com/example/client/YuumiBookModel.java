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

        partdefinition.addOrReplaceChild("seat", CubeListBuilder.create().texOffs(0, 0).addBox(-4F, 0F, -4F, 8F, 2F, 8F), PartPose.offsetAndRotation(0F, 4F, 0F, 0.0F, 0.0F, 0.0F));
        partdefinition.addOrReplaceChild("right_leg_1", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-1F, 0F, -1F, 2F, 5F, 2F), PartPose.offsetAndRotation(3F, 0F, -3F, 0.08726646259971647F, 0.0F, 0.08726646259971647F));
        partdefinition.addOrReplaceChild("left_leg_1", CubeListBuilder.create().texOffs(0, 0).addBox(-1F, 0F, -1F, 2F, 5F, 2F), PartPose.offsetAndRotation(-3F, 0F, -3F, 0.08726646259971647F, 0.0F, -0.08726646259971647F));
        partdefinition.addOrReplaceChild("right_leg_2", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-1F, 0F, -1F, 2F, 5F, 2F), PartPose.offsetAndRotation(3F, 0F, 3F, -0.08726646259971647F, 0.0F, 0.08726646259971647F));
        partdefinition.addOrReplaceChild("left_leg_2", CubeListBuilder.create().texOffs(0, 0).addBox(-1F, 0F, -1F, 2F, 5F, 2F), PartPose.offsetAndRotation(-3F, 0F, 3F, -0.08726646259971647F, 0.0F, -0.08726646259971647F));
        partdefinition.addOrReplaceChild("back_post", CubeListBuilder.create().texOffs(0, 10).addBox(-4F, 0F, 1F, 8F, 5F, 0F), PartPose.offsetAndRotation(0F, 6F, 3F, 0.0F, 0.0F, 0.0F));
        
        return LayerDefinition.create(meshdefinition, 32, 32);
    }

    @Override
    public void setupAnim(LivingEntityRenderState state) {
        super.setupAnim(state);
        this.root.xRot = (float) Math.PI;
        this.root.yRot = (float) Math.PI;
    }
}
