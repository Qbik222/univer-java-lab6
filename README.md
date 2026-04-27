# Smart Warehouse Management

Console Java project: inventory for an automated warehouse with multiple product types (class hierarchy: `WarehouseItem` → `PerishableItem`, `FragileItem`).

## Requirements

- **JDK 17+** (uses `switch` with `->` and pattern `instanceof` in `Main`).

## Build and run

### Command line (Windows, PowerShell)

1. `cd` to the project root (the folder that contains `src`).

2. Create an output directory and compile (UTF-8 keeps source and literals consistent):

   ```text
   mkdir -Force out
   javac -encoding UTF-8 -d out src/warehouse/WarehouseItem.java src/warehouse/PerishableItem.java src/warehouse/FragileItem.java src/warehouse/Main.java
   ```

3. Run the main class (package `warehouse`):

   ```text
   chcp 65001
   java -Dfile.encoding=UTF-8 -cp out warehouse.Main
   ```

`chcp 65001` switches the Windows console to UTF-8, which helps when printing Unicode (e.g. en dash in the table).

### IntelliJ IDEA

1. **File → New → Project from Existing Sources** or **Open** and select the project folder.
2. Mark `src` as a **Sources Root** (e.g. **File → Project Structure → Modules → Sources**, or right‑click `src` → **Mark Directory as → Sources Root**).
3. **Project SDK** = JDK 17+.
4. **Run → Run `Main`**: if IDEA does not pick the entry point, open `src/warehouse/Main.java` and use the green run icon next to `public static void main`.
5. Optionally, under **Run → Edit Configurations → VM options**, add `-Dfile.encoding=UTF-8` and set **File Encodings** to UTF-8 (**File → Settings → Editor → File Encodings**).

## Usage

- **1** and **2** — add perishable (date `yyyy-MM-dd`) or fragile (level 1–5) items.
- **3** — table of all lines; **4** / **5** — restock or issue stock by **SKU**; removal checks that enough quantity is on hand.
- **6** — one `displayInfo()` line per item.
- **7** — short summary (line count and total units).
- **0** — exit.

## Manual testing

1. **Add:** use option 1 or 2, fill all fields, confirm the “Added” message.
2. **Removal validation (5):** add 5 units, then try to remove 10 — you should get “not enough stock”.
3. **Duplicate SKU** on add — should be rejected if that article already exists.
4. **Empty warehouse** (3, 6) — clear empty-warehouse messages.
5. **Restock (4)** — after entering SKU and quantity, on-hand count increases.

## Layout

```text
src/warehouse/
  Main.java
  WarehouseItem.java
  PerishableItem.java
  FragileItem.java
out/          # compiled .class files
```

## OOP (summary)

- **Inheritance:** `PerishableItem`, `FragileItem` extend `WarehouseItem`.
- **Encapsulation:** `private` fields, getters/setters, validation in setters/constructors.
- **Overloading:** multiple constructors in the base and subclasses.
- **Overriding:** `displayInfo()`, `getItemTypeLabel()`, `toString()`.
- **Polymorphism:** `ArrayList<WarehouseItem>` and `displayInfo()` on list elements.
