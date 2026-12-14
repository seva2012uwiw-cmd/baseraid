package com.operator.baseraid.entity;
import com.operator.baseraid.ai.FleeOnApproachGoal;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.ai.goal.LookAroundGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
public class BotEntity extends PathAwareEntity {
    private double detectionRadius = 10.0;
    public BotEntity(EntityType<? extends BotEntity> type, World world) { super(type, world); this.setPersistent(); }
    @Override protected void initGoals() {
        this.goalSelector.add(1, new FleeOnApproachGoal(this, 1.55D));
        this.goalSelector.add(6, new WanderAroundFarGoal(this, 0.6D));
        this.goalSelector.add(7, new LookAtEntityGoal(this, PlayerEntity.class, 8.0F));
        this.goalSelector.add(8, new LookAroundGoal(this));
    }
    public static DefaultAttributeContainer.Builder createBotAttributes() {
        return PathAwareEntity.createMobAttributes().add(EntityAttributes.GENERIC_MAX_HEALTH, 20.0).add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.30).add(EntityAttributes.GENERIC_FOLLOW_RANGE, 32.0);
    }
    public double getDetectionRadius() { return detectionRadius; }
    public void setDetectionRadius(double r) { this.detectionRadius = r; }
    public void equipIron() {
        this.equipStack(EquipmentSlot.HEAD, new ItemStack(Items.IRON_HELMET));
        this.equipStack(EquipmentSlot.CHEST, new ItemStack(Items.IRON_CHESTPLATE));
        this.equipStack(EquipmentSlot.LEGS, new ItemStack(Items.IRON_LEGGINGS));
        this.equipStack(EquipmentSlot.FEET, new ItemStack(Items.IRON_BOOTS));
        this.equipStack(EquipmentSlot.MAINHAND, new ItemStack(Items.IRON_SWORD));
    }
    public void smoothLookAt(double tx, double ty, double tz, float stepDegrees) {
        double dx = tx - this.getX(); double dz = tz - this.getZ();
        float target = (float)(MathHelper.atan2(dz, dx) * (180.0 / Math.PI)) - 90.0F;
        float current = this.getYaw(); float delta = MathHelper.wrapDegrees(target - current);
        if (delta > stepDegrees) delta = stepDegrees;
        if (delta < -stepDegrees) delta = -stepDegrees;
        this.setYaw(current + delta); this.bodyYaw = this.getYaw(); this.headYaw = this.getYaw();
    }
}
