package com.example.aimaker.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import com.example.aimaker.ModEntities;
import net.minecraft.client.renderer.entity.NoopRenderer;

public class AiMakerClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(ModEntities.MAKER_GOLEM, NoopRenderer::new);
    }
}
