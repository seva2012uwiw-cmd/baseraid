package com.operator.baseraid.client;
import com.operator.baseraid.client.render.BotEntityRenderer;
import com.operator.baseraid.entity.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
public class BaseRaidClient implements ClientModInitializer {
    @Override public void onInitializeClient() { EntityRendererRegistry.register(ModEntities.BOT, BotEntityRenderer::new); }
}
