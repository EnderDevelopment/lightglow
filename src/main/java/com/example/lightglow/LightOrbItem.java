package com.example.lightglow;

import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.SwingAnimation;
import net.minecraft.world.level.Level;

/**
 * Light Orb: right-click to glow and see in the dark for a while.
 */
public class LightOrbItem extends Item {
    public static final int GLOW_DURATION_TICKS = 20 * 60; // 60 seconds

    public LightOrbItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (!level.isClientSide()) {
            player.addEffect(GlowEffects.glowing(GLOW_DURATION_TICKS));
            player.addEffect(GlowEffects.nightVision(GLOW_DURATION_TICKS));
            player.swing(hand, SwingAnimation.DEFAULT, true);
        }
        return level.isClientSide() ? InteractionResult.SUCCESS : InteractionResult.SUCCESS_SERVER;
    }
}
