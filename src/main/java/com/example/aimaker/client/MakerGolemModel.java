package com.example.aimaker.client;

import com.example.aimaker.AiMakerMod;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

/**
 * Blocky "engineer robot" model for the Maker Golem: body, head, two arms and
 * two legs, with walking leg swing and arm swing driven by the walk animation.
 */
public class MakerGolemModel extends EntityModel<LivingEntityRenderState> {
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(Identifier.fromNamespaceAndPath(AiMakerMod.MOD_ID, "maker_golem"), "main");

    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;
    private final ModelPart leftArm;
    private final ModelPart rightArm;

    public MakerGolemModel(ModelPart root) {
        super(root);
        this.root = root;
        this.head = root.getChild("head");
        this.leftLeg = root.getChild("left_leg");
        this.rightLeg = root.getChild("right_leg");
        this.leftArm = root.getChild("left_arm");
        this.rightArm = root.getChild("right_arm");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("body",
                CubeListBuilder.create()
                        .texOffs(0, 16)
                        .addBox(-5.0F, -8.0F, -3.5F, 10, 10, 7),
                PartPose.offset(0.0F, 14.0F, 0.0F));

        root.addOrReplaceChild("head",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-3.5F, -6.0F, -3.5F, 7, 6, 7)
                        .texOffs(28, 0)
                        .addBox(-2.0F, -2.0F, -5.0F, 4, 2, 2),
                PartPose.offset(0.0F, 6.0F, 0.0F));

        root.addOrReplaceChild("left_leg",
                CubeListBuilder.create()
                        .texOffs(28, 16)
                        .addBox(-1.5F, 0.0F, -2.0F, 3, 6, 4),
                PartPose.offset(2.5F, 24.0F, 0.0F));

        root.addOrReplaceChild("right_leg",
                CubeListBuilder.create()
                        .texOffs(28, 16)
                        .addBox(-1.5F, 0.0F, -2.0F, 3, 6, 4),
                PartPose.offset(-2.5F, 24.0F, 0.0F));

        root.addOrReplaceChild("left_arm",
                CubeListBuilder.create()
                        .texOffs(0, 33)
                        .addBox(0.0F, -1.0F, -1.5F, 2, 9, 3),
                PartPose.offset(5.5F, 7.0F, 0.0F));

        root.addOrReplaceChild("right_arm",
                CubeListBuilder.create()
                        .texOffs(0, 33)
                        .addBox(-2.0F, -1.0F, -1.5F, 2, 9, 3),
                PartPose.offset(-5.5F, 7.0F, 0.0F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(LivingEntityRenderState state) {
        float walk = state.walkAnimationPos;
        float speed = state.walkAnimationSpeed;
        float swing = walk * 0.6662F;
        float amount = Math.min(1.0F, speed);

        this.leftLeg.xRot = Mth.cos(swing) * 1.2F * amount;
        this.rightLeg.xRot = Mth.cos(swing + (float) Math.PI) * 1.2F * amount;
        this.leftArm.xRot = Mth.cos(swing + (float) Math.PI) * 0.9F * amount;
        this.rightArm.xRot = Mth.cos(swing) * 0.9F * amount;
        this.head.yRot = state.bodyRot == 0.0F ? 0.0F : Mth.wrapDegrees(state.yRot - state.bodyRot) * ((float) Math.PI / 180.0F) * 0.5F;
        this.head.xRot = state.xRot * ((float) Math.PI / 180.0F) * 0.5F;
    }
}
