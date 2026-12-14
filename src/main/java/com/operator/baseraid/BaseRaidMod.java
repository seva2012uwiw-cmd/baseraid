package com.operator.baseraid;
import com.operator.baseraid.entity.BotEntity;
import com.operator.baseraid.entity.ModEntities;
import com.operator.baseraid.event.DayEventHandler;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
public class BaseRaidMod implements ModInitializer {
    public static final String MOD_ID = "baseraid";
    @Override public void onInitialize() {
        ModEntities.register();
        FabricDefaultAttributeRegistry.register(ModEntities.BOT, BotEntity.createBotAttributes());
        ServerTickEvents.END_SERVER_TICK.register(DayEventHandler::onServerTick);
    }
}
