package com.hardmode;

import com.hardmode.handler.*;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.MinecraftServer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HardmodeMod implements ModInitializer {
    public static final String MOD_ID = "hardmode";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static boolean hardmodeActive = false;
    private static MinecraftServer server;

    @Override
    public void onInitialize() {
        LOGGER.info("[Hardmode] Initializing Hardmode Mod...");

        HardmodeManager.load();

        MobEnhancer.register();
        LootModifier.register();

        ServerTickEvents.START_SERVER_TICK.register(s -> server = s);

        LOGGER.info("[Hardmode] Mod initialized! Hardmode: " + (hardmodeActive ? "ACTIVE" : "INACTIVE"));
    }

    public static MinecraftServer getServer() {
        return server;
    }

    public static void activateHardmode() {
        if (!hardmodeActive) {
            hardmodeActive = true;
            HardmodeManager.save();
            LOGGER.info("[Hardmode] HARDMODE ACTIVATED!");
        }
    }
}
