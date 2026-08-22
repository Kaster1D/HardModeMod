package com.hardmode;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

public class HardmodeManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_DIR = FabricLoader.getInstance().getConfigDir();
    private static final Path CONFIG_FILE = CONFIG_DIR.resolve("hardmode.json");
    
    private static HardmodeData data = new HardmodeData();
    
    public static void load() {
        try {
            if (Files.exists(CONFIG_FILE)) {
                String json = Files.readString(CONFIG_FILE);
                data = GSON.fromJson(json, HardmodeData.class);
                HardmodeMod.hardmodeActive = data.active;
                HardmodeMod.LOGGER.info("[Hardmode] Loaded state: active=" + data.active);
            } else {
                save();
            }
        } catch (Exception e) {
            HardmodeMod.LOGGER.error("[Hardmode] Failed to load config", e);
        }
    }
    
    public static void save() {
        try {
            data.active = HardmodeMod.hardmodeActive;
            Files.createDirectories(CONFIG_DIR);
            Files.writeString(CONFIG_FILE, GSON.toJson(data));
        } catch (Exception e) {
            HardmodeMod.LOGGER.error("[Hardmode] Failed to save config", e);
        }
    }
    
    public static boolean isActive() {
        return data.active;
    }
    
    public static void setActive(boolean active) {
        data.active = active;
    }
    
    public static class HardmodeData {
        public boolean active = false;
        public long activatedAt = 0;
        public int mobsKilled = 0;
    }
}
