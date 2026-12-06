# AI Maker — Minecraft Entity AI Mod

AI Maker is a Fabric mod for Minecraft 26.3 that adds a custom AI-driven entity, the Maker Golem, to your world. The Maker Golem is a friendly mob built on a real Minecraft AI goal stack — it wanders around, looks at nearby players, glances around, and can be toggled into a follow-the-nearest-player mode by right-clicking it. The mod also ships with an AI Gear item, a spawn egg-free command-based spawning system, and utility commands for managing entities in-game. It is a clean, well-structured starting point for anyone who wants to learn how custom entity AI, entity registration, entity models, renderers, items, and Brigadier commands work in a modern Fabric environment.

## Features

- Maker Golem entity with a real AI goal stack (custom follow goal, random stroll, look at players, look around)
- Right-click the Maker Golem to toggle "follow the nearest player" mode; it confirms the change in chat and plays a sound
- Blocky "engineer robot" client model with walking leg/arm swing animation
- AI Gear item, available in the creative inventory (placeholder gear)
- `/aimaker spawn` command (permission level 2) to spawn a Maker Golem at your position
- `/aimaker count <entity>` command to count matched entities

## Install

1. Install the Fabric Loader for Minecraft 26.3 (loader 0.20.1 or newer) and the Fabric API mod.
2. Build the project (or obtain the release jar) and place the jar in your `mods` folder.
3. Requires Java 25 or newer.
4. Launch the game with the Fabric profile.

## Use

1. Enter a world (creative or with operator permissions for commands).
2. To spawn a Maker Golem, run `/aimaker spawn`. A golem appears at your position.
3. Right-click the Maker Golem to toggle following mode. When enabled, it follows the nearest player within 16 blocks and stops moving once it is within 3 blocks. The current mode is shown in chat.
4. Right-click again to disable following mode.
5. Use `/aimaker count <entity>` (for example `/aimaker count @e[type=!player]`) to count all entities matching a selector.
6. Find the AI Gear item in the creative inventory under Ingredients.

## Notes

- The mod registers a client renderer; the golem uses a custom blocky model with walk animation.
- The AI Gear is a creative-only placeholder item.

---

More Minecraft mod projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/3c4da01a-6e7c-45d8-b23f-9ff6cbcb033c?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=3c4da01a-6e7c-45d8-b23f-9ff6cbcb033c
