package com.operator.baseraid.event;
import com.operator.baseraid.entity.BotEntity;
import com.operator.baseraid.entity.ModEntities;
import net.minecraft.block.BedBlock;
import net.minecraft.block.BlockState;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Heightmap;
import java.util.Random;
public final class DayEventHandler {
    private static final Random RNG = new Random(); private static boolean day1Done = false; private static boolean day2Done = false;
    public static void onServerTick(net.minecraft.server.MinecraftServer server) {
        ServerWorld world = server.getOverworld(); long day = world.getTime() / 24000L;
        if (day == 0 && !day1Done) {
            ServerPlayerEntity p = pickPlayer(server);
            if (p != null) { spawnBot(world, p, false); day1Done = true; }
        }
        if (day >= 1 && !day2Done) {
            for (ServerPlayerEntity p : server.getPlayerManager().getPlayerList()) {
                if (hasBedBase(p)) { spawnBot(world, p, true); spawnBot(world, p, true); day2Done = true; break; }
            }
        }
    }
    private static ServerPlayerEntity pickPlayer(net.minecraft.server.MinecraftServer server) {
        var list = server.getPlayerManager().getPlayerList(); return list.isEmpty() ? null : list.get(RNG.nextInt(list.size()));
    }
    private static boolean hasBedBase(ServerPlayerEntity player) {
        BlockPos pos = player.getSpawnPointPosition(); if (pos == null) return false;
        BlockState state = player.getWorld().getBlockState(pos); return state.getBlock() instanceof BedBlock;
    }
    private static void spawnBot(ServerWorld world, ServerPlayerEntity p, boolean iron) {
        double angle = RNG.nextDouble() * Math.PI * 2; double dist = 22.0 + RNG.nextDouble() * 8.0;
        double x = p.getX() + Math.cos(angle) * dist; double z = p.getZ() + Math.sin(angle) * dist;
        BlockPos top = world.getTopPosition(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, new BlockPos((int) x, (int) p.getY(), (int) z));
        BotEntity bot = ModEntities.BOT.create(world); if (bot == null) return;
        bot.refreshPositionAndAngles(top.getX() + 0.5, top.getY(), top.getZ() + 0.5, RNG.nextFloat() * 360.0F, 0.0F);
        if (iron) { bot.equipIron(); bot.setDetectionRadius(12.0); } else { bot.setDetectionRadius(8.0); }
        world.spawnEntity(bot);
    }
}
