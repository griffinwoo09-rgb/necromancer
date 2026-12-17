# Changelog

All notable changes to this mod. Format based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/).

Requirements: Minecraft 26.4.1 from 1.3.4 on (26.3 up to 1.3.3), Fabric Loader 0.19.5 or newer, Fabric API, Java 25.

## [1.3.4] - 2026-12-17 — Minecraft 26.4.1

Ported to Minecraft 26.4.1. No gameplay changes.

### ⚠️ Upgrade notes
- **Needs Minecraft 26.4.1** and Fabric API 0.169.5+26.4.1 or newer. It no longer runs on 26.3; stay on 1.3.3 for that.
- Replace `necromancer-1.3.3-fabric-0.19.5.jar` with `necromancer-1.3.4-fabric-26.4.1.jar`. Worlds carry over.

### Changed
- Spawn eggs use 26.4's `Item.Properties.spawns` (1.3.3 crashed on startup on 26.4 because `spawnEgg` was removed).
- Entity renderers are registered in 26.4's new client renderer registry.
- The bone spike break sound uses 26.4's block sound sets.
- Animation clamping uses Java's `Math.clamp`, since 26.4 removed `Mth.clamp`.

## [1.3.3] - 2026-11-22 — Fair fights

Fixes from a code audit.

### ⚠️ Upgrade notes
- No breaking changes. Replace `necromancer-1.3.2-fabric-0.19.5.jar` with `necromancer-1.3.3-fabric-0.19.5.jar`.

### Fixed
- **Soul skulls can now actually be punched back.**
  - In 26.3, only projectiles in the `minecraft:redirectable_projectile` tag can be deflected, and the soul skull wasn't in it, so hitting one did nothing.
  - Even when deflected, it kept homing in on the player who hit it.
  - Now a punched skull flies home, homing in on the Necromancer that cast it, at its normal speed.
- **The staff sweep no longer hits through walls.** It needs line of sight to start, and only hits what the Necromancer can see, so hiding behind a block works.
- **The pause between spells is now as long as intended.** Since 1.3.1, the 1.5-second breather (5 seconds after summoning) was counted from the moment a spell fired, while the casting pose ran on for up to another second. The real pause after a spike cast was only about half a second. The pause now starts when the cast ends.

### Added
- New automated tests (31 total):
  - A soul skull punched back as it arrives hits its own caster.
  - The sweep can't hit a target behind a wall.
  - A Necromancer fighting a player never starts a spell within 1.5 seconds of the last one ending.

## [1.3.2] - 2026-11-22 — Staff removed

### ⚠️ Upgrade notes
- Replace `necromancer-1.3.1-fabric-0.19.5.jar` with `necromancer-1.3.2-fabric-0.19.5.jar`.
- **Any Necromancer's Staff already in a world disappears** on update (from inventories, chests and item frames), because the item no longer exists.

### Removed
- **The Necromancer's Staff item** (all five variants), added in 1.3.0. That includes:
  - its drop from Necromancers;
  - its Combat creative-tab entry, textures, models and names;
  - its enchanting tags and config values.
- The pet-protection damage hook that only existed for staff-cast spikes.
- The staff tests and the staff screenshots (28 tests total).

The Necromancer itself is unchanged: it still has its staff in hand, with the sweep, soul skulls and bone spikes.

## [1.3.1] - 2026-11-22 — Pacing and a ragtag army

The Necromancer no longer summons an army and then keeps casting non-stop, and its skeletons look like a mixed rabble instead of a uniformed squad.

### ⚠️ Upgrade notes
- No breaking changes. Replace `necromancer-1.3.0-fabric-0.19.5.jar` with `necromancer-1.3.1-fabric-0.19.5.jar`.
- Skeletons summoned before the update keep their old gear.
- Bare-headed army skeletons burn in daylight like normal skeletons, so daytime armies thin out faster.

### Changed
- **Longer cooldowns:**

  | Attack | Before | Now |
  |---|---|---|
  | Bone spikes | 5 s | 7 s |
  | Soul skull | 4 s | 6 s |
  | Aura | 12 s | 16 s |
  | Staff sweep | 3 s | 4 s |

- **A breather between spells.** After any spell, no other spell starts for 1.5 seconds, so attacks come in waves instead of a constant stream.
- **Rest after summoning.** After raising an army, the Necromancer waits 5 seconds before casting again, so its skeletons do the fighting for a while. The staff sweep still works during the pause, so it can defend itself up close.
- **Mostly swords.**
  - Army skeletons now carry swords about 75% of the time and spears about 25% (was 50/50). Iron or stone is still a coin flip.
  - Shield bearers roll the same way, so most now carry a sword and shield.
- **Mixed helmets.** About 50% chainmail, 15% iron, and 35% bare-headed (was always chainmail).
- All the new numbers (`SPELL_GAP`, `SUMMON_RECOVERY`, `SPEAR_CHANCE`, helmet chances, cooldowns) are in `NecromancerConfig.java`.

### Added
- New automated test that equips 400 army skeletons and checks the mix: mostly swords, some spears, and chainmail, iron and bare heads (30 tests total).

## [1.3.0] - 2026-11-22 — The Bone & Soul update

Necromancers become real mini-bosses with their own attacks, worthwhile loot, and a rare staff you can wield yourself.

### ⚠️ Upgrade notes
- No breaking changes. Replace `necromancer-1.2.1-fabric-0.19.5.jar` with `necromancer-1.3.0-fabric-0.19.5.jar`.
- **Necromancers already in a world keep their old 24 health.** Only ones spawned after the update get 60 health and armor.
- Bone spikes keep the old entity ID (`necromancer:necromancer_fangs`), so commands and worlds still work.

### Added
- **Necromancer's Staff**, one per variant. A rare drop: 1.5% of player kills from that variant, +0.5% per Looting level.
  - **Right-click:** raise a line of 8 bone spikes where you look.
  - **Sneak + right-click:** raise a ring of 6 around you.
  - Spikes carry the variant's effect (knockback, fire, Wither, Poison, or lightning shock), and never hurt you or your own tamed pets.
  - **Balance:** 2-second cooldown shared by all staffs, 250 durability (1 per cast), weak in melee (3 damage, slow). Rare (aqua name).
  - **Enchanting:** takes Unbreaking, Mending and Curse of Vanishing. Repair by combining two staffs on an anvil.
  - Found in the Combat creative tab, after the trident.
- **Soul-skull bolt.** At 7–16 blocks, the Necromancer levels its staff and lobs a small glowing skull.
  - The skull turns gently toward you, so you can sidestep it.
  - It deals 4 damage plus the variant's effect, and can be punched back like a ghast fireball.
  - It fires two at once on Hard.
- **Staff sweep.** Anyone within 3 blocks gets a wide horizontal swing of the staff: 6 damage, strong knockback and a particle swoosh, every 3 seconds. It now fights back up close instead of only backing away.
- **New animations:**
  - **Bolt pose:** staff levelled like a wand, free hand gathering the skull, recoil on release.
  - **Sweep:** staff drawn across the body, then whipped round with a torso twist and follow-through.
- **Better loot.** Every kill drops 1–3 emeralds. Player kills can also drop (Looting raises every chance):

  | Drop | Chance |
  |---|---|
  | Bottles o' Enchanting | 30% |
  | Enchanted book | 6% |
  | Golden apple | 4% |
  | Diamond | 3% |

  This is on top of the totem, raw gold, netherite scrap and variant drops.
- **New automated tests (29 total):**
  - The two armies never fight.
  - Mini-boss stats.
  - The soul skull homes in and applies its effect.
  - The sweep only hits what's in front.
  - The staff casts owned spikes with a cooldown and durability cost, and spares your tamed wolf.
  - The staff drop rate is right.
  - The new loot drops.
- **Screenshot test:** now covers bone spikes, a soul skull in flight, the bolt and sweep poses, and the staffs in item frames and in hand.

### Changed
- **Mini-boss stats.** 60 health (was 24), 6 armor, 30% knockback resistance, 25 XP (was 10). It now backs away from players at 5 blocks instead of 8, after trying its sweep.
- **Bone spikes replace the Evoker fangs.** Clusters of jagged bone shards burst out of the ground with bone splinters and a dry crack, rattle, then sink back. Their tips glow in the variant's colour. Same line and ring patterns, timing and damage as before.

### Fixed
- **Skeleton armies fighting each other.** With several Necromancers around, one army's skeleton could hit another's (a spear charge through the crowd, or a stray arrow from a wild skeleton). The victim then retaliated, and the armies brawled. All skeletons and Necromancers are now on the same side, ally hits do nothing, and they never pick each other as targets.

## [1.2.1] - 2026-11-22 — Maintenance

Fixes from a code audit. Gameplay is unchanged.

### ⚠️ Upgrade notes
- No breaking changes. Replace `necromancer-1.2.0-fabric-0.19.5.jar` with `necromancer-1.2.1-fabric-0.19.5.jar`.

### Fixed
- **Lightning shock.** The extra 3 damage now lands immediately after the fang bite, instead of waiting in a queue until the end of the server tick. Quitting a world in the exact tick a shock landed could apply it to an entity from the closed world; that can no longer happen.
- **Reproducible builds.** Pinned the Fabric Loom build plugin to `1.19.4` instead of the moving `1.19-SNAPSHOT`, so rebuilding a tagged release gives the same result.

### Added
- New automated test for the skeleton army's once-a-second summoner check (23 tests total):
  - The army stays while its Necromancer is alive.
  - The army crumbles after the Necromancer disappears without dying (despawned or removed).
- README: Windows build steps (PowerShell) and the Windows command for the texture generator.

### Removed
- The end-of-tick shock queue and its server-tick hook (12 lines).

## [1.2.0] - 2026-11-22 — The Storm update

A fifth Necromancer arrives, every pose got reworked, and the staff no longer cuts through the body.

### ⚠️ Upgrade notes
- No breaking changes. Existing Necromancers keep their variant, and the Lightning Necromancer joins the random desert spawns (each variant is now 1 in 5).
- Replace `necromancer-1.1.0-fabric-0.19.5.jar` with `necromancer-1.2.0-fabric-0.19.5.jar`.

### Added
- **Lightning Necromancer** (gold robe, electric-yellow glow, spark particles, trident-thunder cast sound). Its fangs and aura:
  - call down a **cosmetic** lightning bolt on the target: thunder and flash only, no fire, and no creeper, pig or villager conversions. At most one bolt per target every half second.
  - **shock** for 3 extra damage.
  - **stun** with Slowness III for 1.5 seconds.
- **Lightning drops:**
  - Every kill: 1–3 glowstone dust (+Looting).
  - Player kills: 2% trident (2.5% +0.5% per Looting level).
- **Lightning extras:** a Lightning Necromancer Spawn Egg, and a banner shield for its skeletons (yellow bolt slashing across black, in a yellow frame).
- **A distinct pose for each spell:**
  - Fangs: draws the staff back, then thrusts it at the target with the orb tipped forward.
  - Summon: both arms flung overhead with the staff held high, skull thrown back.
  - Aura: plants the staff in the ground in front, bows its head, spreads its free hand.
- **Idle life:**
  - Slow breathing and skull sway.
  - Cape and robe ripple out of step across a group.
  - Legs dangle while hovering.
  - A flinch when hit.
- New automated test for the lightning shock: damage and Slowness land, and the pig isn't set on fire, converted, or near any fire (22 tests total). The screenshot test now covers all 5 variants, every banner shield, each cast pose from both sides, and a lightning strike.

### Changed
- **Smooth animation blending.** Casting poses ease in and out over about a quarter second instead of snapping.
- **New staff:**
  - Thicker 2×2 ebony shaft with grain, a leather-wrapped grip and silver ferrule.
  - Silver collar under the orb.
  - The glowing halo is now a hollow ring.
  - The grip sits lower on the shaft, so less of it hangs below the hand.
- **Staff toss idle:** the staff is thrown above the head and spins about its middle before being caught.
- Docs screenshots retaken.

### Fixed
- **Staff clipping through the body.** Four causes:
  - It was held right against the robe and swung with the arm, so its foot cut into the robe and legs while walking. It's now held further out, tilted slightly away, and kept upright as the arm swings, like a walking stick.
  - The cast pose could push the orb into the hood.
  - The idle toss spun the staff around the hand, which swept it through the skull and crown.
  - The idle toss also lowered the staff when it was meant to lift it.

## [1.1.0] - 2026-11-22 — The Necromancer update

The Sorcerer is now the **Necromancer**, and its shield-bearing skeletons fight under their master's colours.

### ⚠️ Upgrade notes
- **This is a breaking rename.** The mod ID changed from `sorcerer` to `necromancer`. Any Sorcerers, Sorcerer spawn eggs and summoned skeletons already in a world will be removed when you update. New Necromancers spawn normally in deserts.
- Remove the old `sorcerer-*.jar` from your `mods` folder before adding `necromancer-1.1.0-fabric-0.19.5.jar`. Having both installed gives you two separate mobs.
- Commands, datapacks and loot table overrides need the new IDs (see "Changed").

### Added
- **Banner shields for shield skeletons.** A Necromancer's spear-and-shield skeleton now carries a shield painted to match its master's variant:
  - Wind: light blue, white swirl (Flow pattern), white border
  - Fire: red, orange gradient rising into yellow flames
  - Wither: black, pale gray skull, gray border
  - Poison: green, lime orb, lime curly border
- The shields still never drop.
- New automated test checking each variant's shield colour and patterns (21 tests total).

### Changed
- **Renamed Sorcerer → Necromancer everywhere:** in-game names, spawn eggs, README, code, files and the jar name.
  - Entities: `necromancer:necromancer`, `necromancer:necromancer_fangs`, `necromancer:necromancer_skeleton`
  - Spawn eggs: `necromancer:wind_necromancer_spawn_egg`, `fire_…`, `wither_…`, `poison_…`
  - Loot tables: `necromancer:entities/necromancer` (shared) and `necromancer:entities/necromancer/<variant>`
  - Spawn biome tag: `necromancer:spawns_necromancer`
  - Example: `/summon necromancer:necromancer ~ ~ ~5 {Variant:"fire"}`
- **New skull face.** The nose now runs into a dark mouth slit, with four square teeth along the chin, on all four variants. This replaces the 1.0.1 face, which still looked off.
- Screenshots in `docs/` retaken with the new names and face.

## [1.0.1] - 2026-11-22 — Loot and polish

### ⚠️ Upgrade notes
- Witch-style drops are gone (see "Removed"). Farms built around them will stop producing.
- Raw gold, netherite scrap and the totem now drop **only when a player gets the kill**.

### Added
- **Variant drops.** Every kill drops the variant's item:
  - Wind: 1–3 wind charges
  - Fire: 1–2 blaze powder
  - Wither: 1–3 bones
  - Poison: 1–2 spider eyes
- **Variant rare drops** (player kills, 10%): breeze rod (wind), blaze rod (fire), wither rose (wither), fermented spider eye (poison).
- **Skeleton armies crumble with their master.** When a Sorcerer dies, the skeletons it summoned fall apart in soul smoke and drop nothing. If the Sorcerer disappears any other way (despawned, /kill'd, unloaded), they crumble after about 5 seconds (`ORPHAN_CRUMBLE_SECONDS` in the config). Skeletons that weren't summoned are unaffected.
- New automated tests that kill hundreds of Sorcerers and check what actually lands on the ground: each variant's item drops, raw gold and scrap drop from player kills, no witch items, and no rare drops from non-player kills. Also a test that the army crumbles when its Sorcerer dies (20 tests total).

### Changed
- **Raw gold and netherite scrap drop much more often.** They were rare enough to look broken:
  - Raw gold: 8% → **25%**, 1–3 per drop (was 1–4, mostly 1)
  - Netherite scrap: 3% → **8%**, 1–2 per drop
  - Totem of Undying: stays at 12%
  - Looting raises all three chances, and adds raw gold.
- **Skull face redrawn.** Removed the stray pixels that made the mouth look like a lopsided smirk.
- Fabric Loader requirement lowered to 0.19.5 in the source too, so builds from source run on 0.19.5.
- README updated: correct drop list, skeleton armies are sword/spear (not bow), new test count.

### Removed
- **All witch drops:** glowstone dust, sugar, spider eyes (the general pool; poison keeps its own), glass bottles, gunpowder, sticks and redstone.

### Fixed
- Raw gold and netherite scrap seemed never to drop: the chances were too low (3% scrap) to show up in normal play. They're now raised, and the new tests prove they drop.

## [1.0.0-fabric-0.19.5] - 2026-11-22 — Fabric Loader 0.19.5 support

### Fixed
- The mod refused to load on Fabric Loader 0.19.5 ("requires version 0.20.1 or later of mod 'Fabric Loader'"). The minimum is now 0.19.5. Nothing else changed from 1.0.0.

[1.3.3]: ../../releases/tag/v1.3.3
[1.3.2]: ../../releases/tag/v1.3.2
[1.3.1]: ../../releases/tag/v1.3.1
[1.3.0]: ../../releases/tag/v1.3.0
[1.2.1]: ../../releases/tag/v1.2.1
[1.2.0]: ../../releases/tag/v1.2.0
[1.1.0]: ../../releases/tag/v1.1.0
[1.0.1]: ../../releases/tag/v1.0.1
[1.0.0-fabric-0.19.5]: ../../releases/tag/v1.0.0-fabric-0.19.5
