package com.veloblur.client;

import com.veloblur.client.config.VeloBlurConfig;
import com.veloblur.client.screen.VeloBlurScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import com.mojang.brigadier.arguments.IntegerArgumentType;

public final class VeloBlurClient implements ClientModInitializer {
    private static VeloBlurConfig config;

    @Override
    public void onInitializeClient() {
        config = VeloBlurConfig.load();
        registerCommands();
    }

    private void registerCommands() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) ->
            dispatcher.register(
                ClientCommands.literal("imotionblur")
                    .executes(context -> {
                        Minecraft.getInstance().gui.setScreen(
                            new VeloBlurScreen(Minecraft.getInstance().gui.screen())
                        );
                        return 1;
                    })
                    .then(ClientCommands.argument("percentage", IntegerArgumentType.integer(0, 100))
                        .executes(context -> {
                            int value = IntegerArgumentType.getInteger(context, "percentage");
                            config.setBlurPercent(value);
                            config.save();
                            context.getSource().sendFeedback(
                                Component.literal("VeloBlur strength set to " + value + "%")
                            );
                            return 1;
                        })
                    )
            )
        );
    }

    public static VeloBlurConfig config() {
        return config;
    }

    public static boolean shouldFilterParticle(String particleClassName) {
        if (config == null || !config.isReduceParticles()) return false;
        String name = particleClassName.toLowerCase();
        return name.contains("terrain")
            || name.contains("block")
            || name.contains("explosion")
            || name.contains("explosionemitter");
    }
}
