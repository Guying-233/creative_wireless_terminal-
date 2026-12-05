# Creative Wireless Crafting Terminal — 1.21.1 (NeoForge)

An [Applied Energistics 2](https://github.com/AppliedEnergistics/Applied-Energistics-2) add-on that
adds a creative variant of AE2's Wireless Crafting Terminal that never runs out of power.
This is the **Minecraft 1.21.1 / NeoForge** port of the 1.20.1 Forge mod.

| | |
|---|---|
| Mod id | `creative_wireless_terminal` |
| Item id | `creative_wireless_terminal:creative_wireless_crafting_terminal` |
| Requires | Minecraft 1.21.1, NeoForge 21.1.x, AE2 19.2.x (NeoForge), GuideME 21.1.x |
| Java | 21 |

> **Why there is no Forge 1.21.1 build:** AE2 does not publish a Forge build for 1.21.1 at all
> (19.x is NeoForge-only), so this add-on can only exist as a NeoForge mod on that version. It runs
> on Forge 1.21.1 only through a compatibility layer such as Sinytra Connector.

## Behaviour (same as the 1.20.1 version)

* Extends AE2's `WirelessCraftingTerminalItem`, so the GUI, upgrades and Wireless Access Point
  linking all work as usual.
* Registered with `GridLinkables.register(...)` in `FMLCommonSetupEvent`, because AE2 keys linkable
  items by `Item` instance and only registers its own two terminals.
* Reports a full power buffer to every AE2 check, but is not an energy container: `getChargeRate()`
  is 0, `getPowerFlow()` is `READ`, `injectAEPower()` returns 0, and no power is stored in item
  components.
* `appendHoverText` deliberately skips AE2's powered-item tooltip (which always prints a stored
  power line) and re-adds only the "Linked / Unlinked" line plus a gold "Creative: infinite power".
* Shapeless recipe: AE2 Wireless Crafting Terminal + AE2 Creative Energy Cell.
* Item model reuses `ae2:item/wireless_crafting_terminal`, so it looks exactly like the plain one.

## Building

Requirements: **JDK 21** (NeoForge 1.21.1 does not run on 17).

```bash
./gradlew build
```

The jar ends up in `build/libs/`.

### Dependency repositories

`settings.gradle` points at `neoforged.forgecdn.net` (the official NeoForged CDN, same layout as
`maven.neoforged.net/releases`) plus its `mojang-meta` path, because `maven.neoforged.net` is
unreachable from some networks. If you have normal access, you can swap those two entries for
`https://maven.neoforged.net/releases`.

The AE2 jar is vendored in `libs/` (Modrinth's maven resolves `maven.modrinth:ae2:<version>` to the
Fabric artifact because AE2 publishes the same version number for both loaders).

## Notes

* AE2 requires GuideME at runtime; drop a `guideme-21.1.x.jar` next to AE2 in `mods/`.
* Data pack paths follow the 1.21 layout: `data/<ns>/recipe/` and `data/<ns>/advancement/`
  (singular), and recipe results use `{"id": ..., "count": ...}`.
