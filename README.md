# Parks Equipment Tracker

A terminal-based Java inventory management application built for parks and recreation staff to view equipment availability, add items, check gear in and out, search or filter inventory, and persist state to `data/inventory.csv`.

## Walkthrough

Watch the project walkthrough (3–4 minutes): [Parks Equipment Tracker Walkthrough]https://youtu.be/RylKH8beTCY

## Architecture

See [docs/architecture.md](docs/architecture.md) for the system diagram showing how `Main`, `InventoryManager`, `Equipment`, and `data/inventory.csv` interact.

## Project Structure

- `src/Equipment.java` — Model class representing equipment items, availability state, status labels, and CSV formatting.
- `src/InventoryManager.java` — Controller/service class managing the equipment list, input validation, search/filtering, and CSV load/save persistence.
- `src/Main.java` — Terminal UI menu loop, user prompts, and formatted status tables.
- `test/InventoryManagerTest.java` — Verification test for core inventory operations.
- `data/inventory.csv` — CSV storage file holding persisted equipment records (`id,name,status`).
- `docs/architecture.md` — Architecture and data-flow diagram.

## How to Compile and Run

From the `parks-equipment-tracker` root directory, compile and run with:

    javac -d out src/*.java test/*.java
    java -cp out InventoryManagerTest
    java -cp out Main

## Features

- **View Equipment Dashboard (Option 1):** Displays equipment IDs, names, and current availability status.
- **Add Equipment (Option 2):** Adds new items with ID normalization, blank-field validation, and duplicate-ID checks.
- **Check Out / Return Equipment (Option 3):** Toggles availability status for a specified equipment ID.
- **Search & Filter (Option 4):** Filters equipment by **(A)vailable**, **(C)hecked Out**, or case-insensitive **(K)eyword** search.
- **Save & Exit (Option 5):** Persists updated inventory records to `data/inventory.csv` and exits cleanly.

## Git Workflow

- `main` holds the tested application, edge-case handling, merged features, and documentation.
- `feature/search-filter` was used to develop availability filtering and keyword search before merging into `main`.

## Future Roadmap

- Expand automated tests for edge cases in search, filtering, and CSV parsing.
- Add optional metadata such as item condition, notes, or check-out timestamps.
- Explore multi-user or web/database persistence if needed for larger operations.
