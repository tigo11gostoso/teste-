package com.rlcars.client;

import com.rlcars.RLCarsMod;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/**
 * Modelo simples estilo Octane, centrado no centro de massa. Eixos do modelo = eixos do mundo
 * com o carro virado para +Z (frente), +Y cima, +X esquerda. Unidades: píxeis (1/16 de bloco).
 */
public final class CarModel {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(RLCarsMod.id("rocket_car"), "main");

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        // chassis, cabine, spoiler (mesmas texturas por regiões de cor)
        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-12, -1, -19, 24, 5, 38), PartPose.ZERO);
        root.addOrReplaceChild("hood", CubeListBuilder.create().texOffs(0, 0).addBox(-11, 4, 5, 22, 2, 13), PartPose.ZERO);
        root.addOrReplaceChild("cabin", CubeListBuilder.create().texOffs(0, 44).addBox(-8, 4, -9, 16, 5, 14), PartPose.ZERO);
        root.addOrReplaceChild("spoiler", CubeListBuilder.create().texOffs(0, 84).addBox(-11, 7, -21, 22, 1, 4), PartPose.ZERO);
        root.addOrReplaceChild("post_l", CubeListBuilder.create().texOffs(0, 64).addBox(6, 4, -20, 2, 3, 2), PartPose.ZERO);
        root.addOrReplaceChild("post_r", CubeListBuilder.create().texOffs(0, 64).addBox(-8, 4, -20, 2, 3, 2), PartPose.ZERO);
        // rodas (visualmente por fora do chassis)
        CubeListBuilder frontWheelL = CubeListBuilder.create().texOffs(0, 64).addBox(11.5f, -5.4f, 12.4f, 3, 8, 8);
        CubeListBuilder frontWheelR = CubeListBuilder.create().texOffs(0, 64).addBox(-14.5f, -5.4f, 12.4f, 3, 8, 8);
        CubeListBuilder rearWheelL = CubeListBuilder.create().texOffs(0, 64).addBox(11.5f, -5.9f, -15.6f, 3, 9, 9);
        CubeListBuilder rearWheelR = CubeListBuilder.create().texOffs(0, 64).addBox(-14.5f, -5.9f, -15.6f, 3, 9, 9);
        root.addOrReplaceChild("wfl", frontWheelL, PartPose.ZERO);
        root.addOrReplaceChild("wfr", frontWheelR, PartPose.ZERO);
        root.addOrReplaceChild("wrl", rearWheelL, PartPose.ZERO);
        root.addOrReplaceChild("wrr", rearWheelR, PartPose.ZERO);
        return LayerDefinition.create(mesh, 128, 128);
    }
}
