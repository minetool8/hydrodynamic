# Hydro Upgrade – Forge 1.20.1 port

Port of `hydroupgradeproject-0.1.5.mc1.20.1` (Fabric, by Mhz; MIT per fabric.mod.json, CC0 text in LICENSE)
to **Minecraft Forge 1.20.1 (47.x, Java 17)**. Rebuilt from the compiled jar (no source was supplied), so class and
field names match the original, but code style/comments are new.

## Build
1. Download the official Forge **1.20.1 MDK** (files.minecraftforge.net) and copy this project's `src/`, `build.gradle`,
   `gradle.properties`, `settings.gradle` over it (this keeps the MDK's Gradle wrapper), or use `gradle wrapper` here.
2. `./gradlew build`  → jar in `build/libs/`.   Test with `./gradlew runClient`.
Needs JDK 17.

## What changed vs. the Fabric jar
- Fabric API events -> Forge events (ServerTickEvent, ClientTickEvent, PlayerLoggedOutEvent, RegisterGuiOverlaysEvent).
- Intermediary/Yarn names -> official (Mojang) mappings.
- `Math.clamp` (Java 21 only) -> `Mth.clamp`, so it runs on Java 17.
- Client and server code are separated, so a dedicated server no longer touches `Minecraft`/client classes.
- Mod Menu + Cloth Config screen -> Cloth Config screen via Forge's config-screen hook (Cloth Config is optional;
  without it, edit `config/hydroUpgrade.json`, same file and field names as before, so existing configs carry over).
- Dropped: empty `ExampleMixin`, empty datagen entrypoint, and the join-time "compatibility check" (it always
  evaluated to "compatible" in the original, so `Config.isCompatible` is simply `true`).

## Known limits (same as the original)
- The HUD gauge reads lung-pressure values from an in-memory map written by the server logic, so it only updates when the
  client and server share a JVM (singleplayer / LAN host). On a remote dedicated server the physics still run, but the
  gauge stays at 0 (no network sync existed in the original either).
- `inventoryWeight` matches item names via `getHoverName().toString()`, like the original.
- Slider min/max limits in the config screen for a few fields weren't recoverable from the bytecode; sane ranges were used.
