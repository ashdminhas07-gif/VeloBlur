# VeloBlur

A client-side Fabric mod project for Minecraft 26.2.

## Current project status

This is the initial GitHub-ready project scaffold. It includes:
- `/imotionblur` and `/imotionblur <0-100>` client commands.
- A basic in-game settings screen.
- Persistent JSON configuration.
- A configurable particle-filter hook for common block/explosion particle classes.
- A rendering-backend-safe architecture: no direct OpenGL calls.

**Important:** the frame-blending renderer is not implemented in this starter build yet. A real temporal frame blender needs GPU texture history, correct frame lifecycle integration, resize/resource-reload handling, and a tested Blaze3D pipeline. This project deliberately does not fake motion blur with a screen tint or claim that the renderer is complete. The next development milestone is the 26.2 Blaze3D frame-history implementation and validation on both OpenGL and Vulkan.

## Requirements

- Minecraft Java Edition 26.2
- Java 25
- Fabric Loader 0.19.3 or newer compatible 26.2 loader
- Fabric API 0.152.0+26.2
- Gradle 9.5.1 (or use a compatible IDE Gradle integration)

## Build

Open this folder in IntelliJ IDEA and import it as a Gradle project, or run:

```bash
gradle build
```

The mod jar will be in `build/libs/`.

## Commands

- `/imotionblur` — opens VeloBlur settings.
- `/imotionblur 0` — sets blur strength to 0%.
- `/imotionblur 50` — sets blur strength to 50%.
- `/imotionblur 100` — sets blur strength to 100%.

The percentage is saved in `config/veloblur.json`.

## Particle filter

The initial filter is intentionally conservative and uses particle class-name matching for common terrain/block and explosion emitters. Minecraft internals can change between versions, so this mixin must be verified against the exact 26.2 mappings during the first compile/run pass. The GUI setting can disable the filter.

## Performance goals

- Skip all blur work at 0%.
- Avoid per-frame allocations.
- Keep GPU work on the render thread.
- Keep history textures at the actual framebuffer size and recreate them only on resize/resource reload.
- Never call raw OpenGL APIs; use Blaze3D so Vulkan remains possible.

## License

MIT for this original starter project. Do not copy source from other mods without following their licenses.
