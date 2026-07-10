# Dexicon Roadmap

This document outlines the planned development path for Dexicon. Dexicon merges full Pokedex completion tracking and shiny hunting into a single application, built around one core idea: every species has a record, and that record can optionally carry a full hunt log when you're actively chasing its shiny.

This is a first draft. Versions and scope are expected to shift as development starts.

---

## v0.x - Foundation (Pre-release / Internal)

Not a public release. The goal of this phase is a working native app skeleton before any streaming-facing features exist.

- JavaFX project scaffolding (build tooling, packaging pipeline for Windows/macOS/Linux)
- Core data model: species, generations, games, dex entries, hunts
- Local data persistence (SQLite via JDBC)
- Species/game/generation dataset sourced from PokeAPI, cached locally
- Basic native UI shell (navigation, empty screens for Dex view and Hunt view)
- No overlay, no hotkeys, no streaming tools yet - just proving the core app and data model work

---

## v1.0.0 - Core Tracking

The first real release. Manual dex tracking and manual shiny hunting, no streaming tools yet.

- Full dex view per generation/game - caught/seen status for every species
- Completion percentage per generation
- Form/variant tracking where applicable
- Create and track shiny hunts against any species entry
- Encounter counter (manual increment/decrement)
- Game field per hunt (filters species list appropriately)
- Active / completed status, mark a hunt as found
- Start date / end date tracking per hunt
- Hunt notes (private, not shown on any overlay)
- Basic statistics: total completed hunts, per-game breakdowns

---

## v1.1.0 - Streaming Tools: Overlay

Introduces the first streamer-facing feature: a browser-source overlay for OBS, served locally.

- Embedded local web server serving overlay pages, using Jetty
- Live data push to overlay via WebSocket (no polling/refresh needed)
- Multiple named overlays, each with a unique URL
- Assign any hunt to any overlay (or multiple at once)
- Show/hide individual hunts per overlay on demand
- Per-hunt display modes (Full / Name / Counter)
- Encounter rate / odds chance as an optional overlay element
- Statistics overlay variant (totals, per-game breakdowns)
- Milestone alerts at odds multiples (1x, 2x, 3x base rate)

---

## v1.2.0 - Streaming Tools: Global Hotkeys

- Global hotkey support via JNativeHook (Windows, macOS, Linux)
- Assign a hotkey per hunt to increment/decrement without alt-tabbing
- Platform permission handling (e.g. macOS Input Monitoring prompt, documented setup steps)
- System tray / menu bar icon with quick access to reopen the app or quit

---

## v1.3.0 - Data Management

Gives users full control over their own data, and support for hunts that didn't start in-app.

- Import dex/hunt data from JSON or CSV
- Export dex/hunt data to JSON or CSV
- Retroactively edit a hunt's start date, end date, and encounter count
- Create a hunt as already-completed at creation time (manual backfill)
- Custom game support for ROM hacks - persists in settings, full species list autocomplete, graceful no-sprite fallback when PokeAPI has no matching data

---

## v1.4.0 - Code Quality & Test Coverage

A dedicated stabilization pass before further features are layered on.

- Full unit test suite (JUnit 5)
- UI test coverage (TestFX or similar)
- Overlay-specific end-to-end tests (Playwright, scoped only to the served overlay pages)
- CI running the full suite across Windows, macOS, and Linux (Forgejo Actions / GitHub Actions)
- Input validation audit across overlay config and data import
- General audit of visual consistency across dex and hunt views

---

## v2.0.0 - Overlay Studio

Deep overlay customization, once the core overlay system has proven stable.

- Custom CSS editor per overlay, with live preview
- Expanded display options - full control over what each overlay shows
- Custom sprite support - upload a local image per hunt, served through the overlay
- More layout and style controls generally

---

## v2.1.0 - Deeper OBS Integration

- OBS WebSocket support
- Automatic scene switching on events (shiny found, milestone hit, etc.)
- Connection status indicator in the control panel

---

## v3.0.0 - Auto-Mode (Computer Vision) _(Tentative)_

The "endgame" feature discussed from the start: fully automatic shiny detection for users with the hardware to run it, sitting alongside manual mode for everyone else (lower-end PCs, physical consoles without capture cards).

- Screen/capture-feed monitoring pipeline, isolated as its own worker thread or process so it never blocks the UI or overlay
- OpenCV-based detection via JavaCV bindings
- Start simple: known shiny color-palette / template matching
- Evaluate a trained classifier (ONNX Runtime) only if simple matching proves insufficient across games/generations
- Toggle between manual and automatic mode per hunt
- Configurable capture region and detection sensitivity

> **Note:** This is the single biggest architectural addition in the roadmap. It should only be started once v1.x-v2.x are stable and in real use - not before.

---

## v4.0.0 - Dexicon Share _(Tentative)_

An optional web platform for sharing dex progress and hunt history publicly. Direct successor to the old "Shiny Share" concept.

- Opt-in cloud sync - Dexicon works completely without it
- Public profile pages (dex completion + shiny hunt history)
- Share individual hunts, full dex progress, or full history with others

> **Note:** This is the most speculative item on this roadmap, same as its predecessor. Only pursued if the rest of the application is in a solid, stable state.

---

## Explicitly Out of Scope (for now)

- No mobile companion app
- No always-on cloud requirement - the app must remain fully useful offline, forever
