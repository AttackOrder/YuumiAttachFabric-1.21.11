# Yuumi Attach (Fabric 1.21.11)

A Minecraft Fabric mod that lets you attach to other players (and living entities) like **Yuumi** from *League of Legends*.

## Features

- **Right-Click to Attach:** Right-click a player or living entity with your main hand to shrink (`0.4x` scale) and float beside their shoulder on a custom animated **GeckoLib** book entity (`yuumiattach:yuumi_book`).
- **Untargetable While Attached:** Attached riders cannot take damage (`PlayerMixin`), and host, rider, and book share a no-collision scoreboard team (`yuumi_ghost`) so movement isn't obstructed.
- **Smooth Follow & Facing:** The floating book tracks the host's position and turns to match the rider's facing direction while looping its GeckoLib animation.
- **Clean Dismount & Disconnect Handling:** Sneak/dismount or disconnect (as either rider or host) to restore normal player scale (`1.0x`) and clean up the proxy and book entities automatically.

## Requirements

- **Minecraft:** `1.21.11`
- **Fabric Loader:** `>=0.19.3`
- **Fabric API:** `0.141.6+1.21.11` (or compatible 1.21.11 build)
- **GeckoLib:** `>=5.4.5` (Fabric 1.21.11)
- **Java:** `21`

## Building from Source

```bash
# Build the mod JAR (output in build/libs/)
./gradlew build

# Launch a dev Minecraft client
./gradlew runClient
```

A second dev client configuration (`runClient2` / `Player2`) is also configured in `build.gradle` for local multiplayer testing.

## Author & License

- **Author:** yuumizoomi
- **License:** [MITNC-1.0](LICENSE) (`LicenseRef-MITNC-1.0`)
