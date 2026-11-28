<p align="center"><img src="docs/assets/banner.svg" alt="Zelda-inspired Java Game — Movement, collisions, and a small editable world." width="100%"></p>

[Regan Yates](https://github.com/rjyates) · [Homelab](https://github.com/rjyates/homelab)


# A small Java game and map editor

A Zelda-inspired educational prototype using Java Swing/AWT. The project explores a model/view/controller structure, sprite movement, collisions, room transitions, pots, boomerangs, and JSON map persistence.

**Status:** legacy learning project. Java sources compiled successfully with JDK 19 on October 22, 2026; interactive gameplay was not re-tested during the documentation update.

## Run locally

Install a JDK and open a terminal in the repository root, where the image assets and `Map.json` live:

```text
javac *.java
java Game
```

Windows users can also run [build.bat](build.bat), which compiles and launches the game. Keep relative assets beside the source when launching.

## Controls

| Control | Action |
| :--- | :--- |
| Arrow keys | Move between rooms |
| Ctrl (released) | Throw a boomerang |
| Move into pots | Interact with/smash pots |
| E | Toggle map-edit mode |
| P in edit mode | Toggle pot placement versus tile placement |
| Mouse click in edit mode | Place the selected map element |
| S / L | Save / load `Map.json` |
| Q / Escape | Exit |

Saving overwrites the local map file; use a copy when experimenting.

## Structure

- [Game.java](Game.java): window, initialization, and update loop.
- [Controller.java](Controller.java): keyboard/mouse input and editing controls.
- [Model.java](Model.java): world state, updates, and JSON persistence.
- [View.java](View.java): drawing and scrolling.
- `Sprite`, `Link`, `Tile`, `Pot`, and `Boomerang`: object behavior.
- [Json.java](Json.java) and [Map.json](Map.json): map serialization and stored map.

## Original project preview

![Original gameplay screenshot](https://github.com/rjyates/Legend-of-Zelda-Game/assets/75269018/73904bbe-83bd-45cc-89a7-0df7aef72305)

## Learning context and limits

This is a small desktop learning exercise, not a finished commercial game. It has no installer, automated gameplay suite, or newly verified cross-platform distribution. Zelda references and existing art do not imply affiliation with Nintendo or permission to reuse third-party assets. Existing source and asset credits are preserved; no new license is asserted.

## Latest build check

November 27, 2026: all Java sources compiled successfully. This check covers compilation. The interactive game and map editor require a separate play-through.
