# Parks Equipment Tracker — Architecture

```text
+---------------------------------------------------------------+
|                         Terminal UI                           |
|                        src/Main.java                          |
|  - Menu 1-5 & Filter Sub-Menu (A / C / K)                     |
|  - Formatted equipment status table & prompts                 |
+-------------------------------+-------------------------------+
                                |
                 Calls methods / passes user input
                                v
+---------------------------------------------------------------+
|                    InventoryManager.java                      |
|  - Holds List<Equipment> in memory                            |
|  - Validates & adds items, toggles status                     |
|  - Filters by availability & searches by name                 |
|  - Loads & saves CSV records                                  |
+---------------+-------------------------------+---------------+
                |                               |
   Creates / updates items                 Reads / writes rows
                v                               v
+-------------------------------+   +---------------------------+
|        Equipment.java         |   |    data/inventory.csv     |
|  - id, name, checkedOut       |   |  id,name,status           |
|  - Status label & CSV format  |   |  EQ01,Basketball,AVAILABLE|
+-------------------------------+   +---------------------------+

