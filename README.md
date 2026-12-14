# ROBENHUD TPS PRO

Paper plugin targeting Minecraft/Paper 26.3. Requires Java 25.

## Features
- TPS and average MSPT monitoring
- Memory, loaded-chunk, entity and dropped-item counts
- Automatic low-TPS alerts for admins
- World-by-world diagnostics
- Optional old dropped-item cleanup (OFF by default)

## Commands
- `/robenhud`
- `/robenhud tps`
- `/robenhud status`
- `/robenhud diagnostics`
- `/robenhud optimize`
- `/robenhud reload`

Permission: `robenhud.admin` (default: op)

## Build
Run `gradle build` with JDK 25 and internet access. The JAR is created in `build/libs/`.
Alternatively, push this project to a GitHub repository and run the **Build ROBENHUD TPS PRO** workflow; download the generated Actions artifact.

## Install
1. Build/download the JAR.
2. Put it in the server's `plugins` folder.
3. Start Paper 26.3 using Java 25.
4. Review `plugins/ROBENHUD-TPS-PRO/config.yml`.

## Important limitations
A plugin cannot make a CPU outperform a Ryzen 9 or guarantee 20 TPS. This plugin monitors and reports load and offers a deliberately conservative optional cleanup. It does not silently change server settings, unload active chunks, or delete items by default. Use a profiler such as spark to identify the actual source of high MSPT. Back up your server before enabling cleanup.
