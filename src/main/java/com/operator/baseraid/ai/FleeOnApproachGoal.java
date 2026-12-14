package com.operator.baseraid.ai;
import com.operator.baseraid.entity.BotEntity;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.player.PlayerEntity;
public class FleeOnApproachGoal extends Goal {
    private final BotEntity bot; private final double fleeSpeedMultiplier;
    private PlayerEntity target; private int phase; private int phaseTicks; private int fleeTicks;
    public FleeOnApproachGoal(BotEntity bot, double fleeSpeedMultiplier) { this.bot = bot; this.fleeSpeedMultiplier = fleeSpeedMultiplier; }
    @Override public boolean canUse() {
        if (bot.isDead()) return false;
        PlayerEntity nearest = bot.getWorld().getClosestPlayer(bot, bot.getDetectionRadius());
        if (nearest == null || nearest.isSpectator() || nearest.isCreative()) return false;
        this.target = nearest; return true;
    }
    @Override public void start() { phase = 0; phaseTicks = 0; fleeTicks = 0; }
    @Override public boolean shouldContinue() { return target != null && target.isAlive() && bot.isAlive() && fleeTicks < 400; }
    @Override public void tick() {
        if (target == null) return;
        if (phase == 0) {
            bot.smoothLookAt(target.getX(), target.getY() + target.getStandingEyeHeight(), target.getZ(), 15.0F);
            if (++phaseTicks >= 10) { phase = 1; phaseTicks = 0; }
        } else {
            double dx = bot.getX() - target.getX(); double dz = bot.getZ() - target.getZ();
            double len = Math.sqrt(dx * dx + dz * dz);
            if (len < 0.001) { dx = 1; dz = 0; len = 1; }
            double fx = bot.getX() + (dx / len) * 20.0; double fz = bot.getZ() + (dz / len) * 20.0;
            bot.getNavigation().startMovingTo(fx, bot.getY(), fz, fleeSpeedMultiplier);
            fleeTicks++;
            if (bot.distanceTo(target) > 48.0 || fleeTicks > 360) bot.discard();
        }
    }
    @Override public void stop() { target = null; bot.getNavigation().stop(); }
}
