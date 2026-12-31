package com.example.lightglow;

import net.fabricmc.api.ModInitializer;

public final class LightGlowMod implements ModInitializer {
    public static final String MOD_ID = "lightglow";

    @Override
    public void onInitialize() {
        ModItems.init();
        ModCommands.init();
        ModEvents.init();
    }
}
