package com.example.aimaker;

import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

/**
 * A friendly programmable-looking entity: it wanders, follows nearby players
 * when tamed-like behavior is desired (right-click toggles "following mode"),
 * and reports its current AI task in chat when clicked.
 */
public class MakerGolemEntity extends PathfinderMob {
    private boolean following = false;

    public MakerGolemEntity(net.minecraft.world.entity.EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FollowPlayerGoal(this));
        this.goalSelector.addGoal(4, new WaterAvoidingRandomStrollGoal(this, 1.0));
        this.goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));
    }

    @Override
    public net.minecraft.world.InteractionResult mobInteract(Player player, net.minecraft.world.InteractionHand hand) {
        if (!this.level().isClientSide()) {
            following = !following;
            player.sendSystemMessage(Component.literal("Maker Golem following: " + following));
            this.level().playSound(null, blockPosition(), SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.NEUTRAL, 0.6F, 1.4F);
        }
        return net.minecraft.world.InteractionResult.SUCCESS;
    }

    private class FollowPlayerGoal extends Goal {
        private final MakerGolemEntity mob;
        private Player target;
        private int recalc;

        FollowPlayerGoal(MakerGolemEntity mob) {
            this.mob = mob;
            this.setFlags(java.util.EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            return following;
        }

        @Override
        public boolean canContinueToUse() {
            return following && target != null && target.isAlive()
                    && mob.distanceToSqr(target) > 9.0;
        }

        @Override
        public void start() {
            recalc = 0;
        }

        @Override
        public void stop() {
            target = null;
            mob.getNavigation().stop();
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        @Override
        public void tick() {
            if (--recalc <= 0) {
                recalc = 10;
                target = mob.level().getNearestPlayer(mob, 16.0);
            }
            if (target != null) {
                mob.getLookControl().setLookAt(target);
                mob.getNavigation().moveTo(target, 1.1);
            }
        }
    }
}
