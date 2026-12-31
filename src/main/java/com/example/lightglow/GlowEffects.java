package com.example.lightglow;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

/**
 * Helper to build the mob effect instances used by LightGlow.
 */
public final class GlowEffects {
    private GlowEffects() {
    }

    public static MobEffectInstance glowing(int durationTicks) {
        return new MobEffectInstance(MobEffects.GLOWING, durationTicks, 0);
    }

    public static MobEffectInstance nightVision(int durationTicks) {
        return new MobEffectInstance(MobEffects.NIGHT_VISION, durationTicks, 0);
    }
}
