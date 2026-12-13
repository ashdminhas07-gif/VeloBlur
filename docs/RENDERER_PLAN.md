# VeloBlur frame-blending implementation plan

Frame blending is temporal accumulation, not a directional smear shader.

For each frame, the renderer will need:
- Current scene color.
- Previous accumulated frame.
- A blend factor derived from the configured 0–100% value and frame timing.
- A history buffer swap after successful presentation.

The renderer must use Minecraft 26.2's Blaze3D GPU abstractions so the same code path can target OpenGL and Vulkan. It must also account for:
- Window resize and GUI scale changes.
- Resource reload and GPU device recreation.
- First frame after joining a world (clear history).
- Pause screens and menus.
- Hand rendering policy.
- Avoiding stale history after world/dimension changes.

No raw OpenGL imports or LWJGL GL calls should be introduced.
