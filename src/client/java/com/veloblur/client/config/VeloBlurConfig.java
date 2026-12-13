package com.veloblur.client.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class VeloBlurConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("veloblur.json");

    private int blurPercent = 0;
    private boolean blurEnabled = true;
    private boolean reduceParticles = true;
    private boolean keepHandSharp = false;

    public static VeloBlurConfig load() {
        try {
            if (Files.exists(FILE)) {
                VeloBlurConfig loaded = GSON.fromJson(Files.readString(FILE), VeloBlurConfig.class);
                if (loaded != null) {
                    loaded.blurPercent = clamp(loaded.blurPercent);
                    return loaded;
                }
            }
        } catch (Exception exception) {
            System.err.println("[VeloBlur] Could not read config; using defaults: " + exception.getMessage());
        }
        VeloBlurConfig config = new VeloBlurConfig();
        config.save();
        return config;
    }

    public void save() {
        try {
            Files.createDirectories(FILE.getParent());
            Files.writeString(FILE, GSON.toJson(this));
        } catch (IOException exception) {
            System.err.println("[VeloBlur] Could not save config: " + exception.getMessage());
        }
    }

    private static int clamp(int value) {
        return Math.max(0, Math.min(100, value));
    }

    public int getBlurPercent() { return blurPercent; }
    public void setBlurPercent(int value) { blurPercent = clamp(value); }

    public boolean isBlurEnabled() { return blurEnabled; }
    public void setBlurEnabled(boolean value) { blurEnabled = value; }

    public boolean isReduceParticles() { return reduceParticles; }
    public void setReduceParticles(boolean value) { reduceParticles = value; }

    public boolean isKeepHandSharp() { return keepHandSharp; }
    public void setKeepHandSharp(boolean value) { keepHandSharp = value; }

    public int effectiveBlurPercent() {
        return blurEnabled ? blurPercent : 0;
    }
}
