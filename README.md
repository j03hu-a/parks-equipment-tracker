# Parks Equipment Tracker

A terminal-based Java inventory tracker for parks and recreation staff to view equipment availability, add items, check equipment in and out, search or filter inventory, and persist state to `data/inventory.csv`.

## Architecture

See `docs/architecture.md` for the component and data-flow diagram connecting `Main`, `InventoryManager`, `Equipment`, and `data/inventory.csv`.

## Project Structure

- `src/Equipment.java` — Model class for equipment items, status formatting, and CSV serialization.
- `src/InventoryManager.java` — Manages equipment records, validation, search/filtering, and CSV load/save.
- `src/Main.java` — Console menu loop and formatted table output.
- `test/InventoryManagerTest.java` — Basic verification test for adding and toggling equipment.
- `data/inventory.csv` — Persistent inventory store (`id,name,status`).
- `docs/architecture.md` — System architecture diagram.

## How to Compile and Run

From the project root (`parks-equipment-tracker`), compile and run with:

    javac -d out src/*.java test/*.java
    java -cp out InventoryManagerTest
    java -cp out Main

## Features

- **Dashboard view (Option 1):** Displays equipment ID, item name, and current availability status.
- **Add equipment (Option 2):** Adds new items with uppercase ID normalization, blank checks, and duplicate-ID protection.
- **Check out / return (Option 3):** Toggles availability status for a given equipment ID.
- **Search & filter (Option 4):** Filters by **(A)vailable**, **(C)hecked Out**, or case-insensitive **(K)eyword** search.
- **Save & exit (Option 5):** Writes updated records to `data/inventory.csv`.

## Git Workflow

- `main` holds the tested MVP and merged feature updates.
- `feature/search-filter` was used to develop search and availability filtering before merging into `main`.
