package com.veloblur.client.screen;

import com.veloblur.client.VeloBlurClient;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.List;
import java.util.stream.IntStream;

public final class VeloBlurScreen extends Screen {
    private final Screen parent;

    public VeloBlurScreen(Screen parent) {
        super(Component.literal("VeloBlur Settings"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int center = this.width / 2;
        var config = VeloBlurClient.config();

        addRenderableWidget(CycleButton.onOffBuilder(config.isBlurEnabled())
            .create(center - 100, this.height / 2 - 58, 200, 20,
                Component.literal("Motion blur"),
                (button, value) -> {
                    config.setBlurEnabled(value);
                    config.save();
                }));

        List<Integer> values = IntStream.rangeClosed(0, 100).boxed().toList();
        addRenderableWidget(CycleButton.<Integer>builder(
                value -> Component.literal("Blur strength: " + value + "%"),
                value -> Component.literal(value + "%"))
            .withValues(values)
            .withInitialValue(config.getBlurPercent())
            .create(center - 100, this.height / 2 - 30, 200, 20,
                Component.literal("Blur strength"),
                (button, value) -> {
                    config.setBlurPercent(value);
                    config.save();
                }));

        addRenderableWidget(CycleButton.onOffBuilder(config.isReduceParticles())
            .create(center - 100, this.height / 2 - 2, 200, 20,
                Component.literal("Reduce particles"),
                (button, value) -> {
                    config.setReduceParticles(value);
                    config.save();
                }));

        addRenderableWidget(CycleButton.onOffBuilder(config.isKeepHandSharp())
            .create(center - 100, this.height / 2 + 26, 200, 20,
                Component.literal("Keep hand sharp"),
                (button, value) -> {
                    config.setKeepHandSharp(value);
                    config.save();
                }));

        addRenderableWidget(Button.builder(Component.literal("Done"), button -> onClose())
            .bounds(center - 100, this.height / 2 + 58, 200, 20)
            .build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(graphics, mouseX, mouseY, partialTick);
        graphics.text(this.font, "VeloBlur", this.width / 2 - 25, this.height / 2 - 91, 0xFFFFFFFF, true);
        graphics.text(this.font, "Frame blending renderer: planned", this.width / 2 - 83,
            this.height / 2 + 88, 0xFFAAAAAA, false);
    }

    @Override
    public void onClose() {
        VeloBlurClient.config().save();
        this.minecraft.gui.setScreen(parent);
    }
}
