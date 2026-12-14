package com.operator.baseraid.entity;
import com.operator.baseraid.BaseRaidMod;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
public final class ModEntities {
    public static final EntityType<BotEntity> BOT = FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, BotEntity::new).dimensions(EntityDimensions.fixed(0.6F, 1.8F)).trackRangeBlocks(64).build();
    public static void register() { Registry.register(Registries.ENTITY_TYPE, Identifier.of(BaseRaidMod.MOD_ID, "bot"), BOT); }
}
