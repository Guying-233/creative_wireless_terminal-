# Creative Wireless Crafting Terminal — 1.21.1 (NeoForge)

An [Applied Energistics 2](https://github.com/AppliedEnergistics/Applied-Energistics-2) add-on that
adds a creative variant of AE2's Wireless Crafting Terminal that never runs out of power.
This is the **Minecraft 1.21.1 / NeoForge** port of the 1.20.1 Forge mod.

| | |
|---|---|
| Mod id | `creative_wireless_terminal` |
| Item id | `creative_wireless_terminal:creative_wireless_crafting_terminal` |
| Requires | Minecraft 1.21.1, NeoForge 21.1.x, AE2 19.0.0+ (NeoForge), GuideME 21.1.x |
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

The jar ends up in `build/libs/`. The Applied Energistics 2 jar needed for compilation is **not**
committed; the `downloadAe2` task fetches `appliedenergistics2-19.2.20.jar` into `libs/` on the
first build.

### Dependency repositories

`settings.gradle` points at `neoforged.forgecdn.net` (the official NeoForged CDN, same layout as
`maven.neoforged.net/releases`) plus its `mojang-meta` path, because `maven.neoforged.net` is
unreachable from some networks. If you have normal access, you can swap those two entries for
`https://maven.neoforged.net/releases`.

AE2 is downloaded into `libs/` by the `downloadAe2` task instead of being committed, and Modrinth's
maven is not used because `maven.modrinth:ae2:<version>` resolves to the Fabric artifact (AE2
publishes the same version number for both loaders).

## Notes

* AE2 requires GuideME at runtime; drop a `guideme-21.1.x.jar` next to AE2 in `mods/`.
* Data pack paths follow the 1.21 layout: `data/<ns>/recipe/` and `data/<ns>/advancement/`
  (singular), and recipe results use `{"id": ..., "count": ...}`.

## Curios integration (optional)

When [Curios API](https://modrinth.com/mod/curios) is installed the mod adds one extra accessory
slot, **创造无线终端 / Creative Wireless Terminal**, and the creative terminal can be equipped in it.

* The slot is a plain data pack entry:
  `data/creative_wireless_terminal/curios/slots/creative_wireless_terminal.json`, and
  `data/creative_wireless_terminal/curios/entities/player.json` assigns it to players
  (a slot type alone is not enough -- Curios only shows slots that are bound to an entity).
* Its icon is `ae2:item/wireless_crafting_terminal`, i.e. the same background the wireless
  terminal uses.
* `data/curios/tags/item(s)/creative_wireless_terminal.json` puts our item in the slot's tag, and
  `CuriosIntegration` registers the item as a curio whose `canEquip` only accepts that slot.
* Curios is declared as an optional dependency, and the Curios classes are only touched when Curios
  is actually installed, so the mod still runs without it.
## Key bind (optional, client side)

The mod registers one key bind, **打开创造无线终端 / Open Creative Wireless Terminal** (category
"Creative Wireless Terminal"), visible in *Options -> Controls -> Key Binds*. It is **unbound by
default**, so every player picks their own key.

Pressing it opens the creative wireless terminal:

1. from the player inventory (including the hotbar and offhand) if it is there, otherwise
2. straight out of the Curios accessory slot (1.21.1 uses AE2's `MenuLocators.forCurioSlot`; the
   1.20.1 build supplies its own AE2 `MenuLocator` that resolves the item from the curio slot), or
3. shows an action-bar hint when no terminal is worn or carried.