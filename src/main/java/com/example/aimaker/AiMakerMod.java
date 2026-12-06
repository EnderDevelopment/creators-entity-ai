package com.example.aimaker;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AiMakerMod implements ModInitializer {
    public static final String MOD_ID = "aimaker";
    public static final Logger LOGGER = LoggerFactory.getLogger("AI Maker");

    @Override
    public void onInitialize() {
        ModEntities.init();
        ModItems.init();
        ModCommands.init();
        LOGGER.info("AI Maker initialized");
    }
}
