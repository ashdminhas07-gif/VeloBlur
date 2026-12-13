package com.veloblur.client.render;

/**
 * Planned temporal frame-blending backend.
 *
 * Implementation requirements for the next milestone:
 * 1. Allocate two GPU history textures through Blaze3D, never raw GL.
 * 2. Blend current frame with previous history using strength 0..1.
 * 3. Swap history buffers once per completed frame.
 * 4. Recreate resources on window resize and resource reload.
 * 5. Skip all GPU work at 0% and while GUI screens are open.
 * 6. Validate on both OpenGL and Vulkan.
 *
 * This class is intentionally not wired into the render loop yet. A fake
 * overlay would not be genuine frame blending and could hurt PvP visibility.
 */
public final class FrameBlendingRenderer {
    private FrameBlendingRenderer() {}

    public static boolean isActive(int strengthPercent) {
        return strengthPercent > 0;
    }

    public static float strength(int strengthPercent) {
        return Math.max(0.0f, Math.min(100.0f, strengthPercent)) / 100.0f;
    }
}
