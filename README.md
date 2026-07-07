# Dexicon

A native desktop Pokedex completion and shiny-hunt tracker, with built-in streaming tools for OBS.

> **Status:** Early development. This project is being actively built from scratch as a learning exercise, and is not yet usable.

## What is Dexicon?

Dexicon tracks two things that turn out to be the same underlying data: whether you've seen/caught a species (dex completion), and, optionally, the full history of a shiny hunt against that species (encounters, duration, notes, and more). It also includes tools built for streamers - a live OBS browser-source overlay and global hotkeys to update counts without leaving your game.

See [ROADMAP.md](ROADMAP.md) for the full planned feature set and version breakdown.

## Tech Stack

- **Language:** Java
- **UI:** JavaFX
- **Local overlay server:** Javalin (serves the OBS browser-source overlay only)
- **Global hotkeys:** JNativeHook
- **Storage:** SQLite (via JDBC)
- **Species/sprite data:** [PokeAPI](https://pokeapi.co)
- **Testing:** JUnit 5, TestFX

## Development Status

This project is being built manually, with AI assistance limited strictly to code review, teaching, and guidance - not implementation. See `CLAUDE.md` for the working agreement governing AI involvement in this repository.

## Building From Source

_To be documented once the initial project scaffolding exists._

## License

MIT
