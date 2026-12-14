package com.operator.baseraid.client.render;
import com.operator.baseraid.entity.BotEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.util.Identifier;
public class BotEntityRenderer extends MobEntityRenderer<BotEntity, PlayerEntityModel<BotEntity>> {
    private static final Identifier TEXTURE = Identifier.of("baseraid", "textures/entity/steve.png");
    public BotEntityRenderer(EntityRendererFactory.Context context) { super(context, new PlayerEntityModel<>(context.getPart(EntityModelLayers.PLAYER), false), 0.5F); }
    @Override public Identifier getTexture(BotEntity entity) { return TEXTURE; }
}
