package warehouse;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

/**
 * Console inventory system (Smart Warehouse Management).
 */
public final class Main {
    private static final DateTimeFormatter ISO_DATE = DateTimeFormatter.ISO_LOCAL_DATE;
    private static final int TABLE_SKU = 10;
    private static final int TABLE_NAME = 22;
    private static final int TABLE_TYPE = 10;
    private static final int TABLE_QTY = 5;
    private static final int TABLE_EXTRA = 28;

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in).useLocale(Locale.US)) {
            List<WarehouseItem> inventory = new ArrayList<>();
            runMenu(scanner, inventory);
        }
    }

    private static void runMenu(Scanner scanner, List<WarehouseItem> inventory) {
        while (true) {
            printMenu();
            int choice = readIntInRange(scanner, "Choose an option: ", 0, 7);
            if (choice == 0) {
                System.out.println("Goodbye.");
                break;
            }
            switch (choice) {
                case 1 -> addPerishable(scanner, inventory);
                case 2 -> addFragile(scanner, inventory);
                case 3 -> listAll(inventory);
                case 4 -> addStockBySku(scanner, inventory);
                case 5 -> removeStockBySku(scanner, inventory);
                case 6 -> {
                    if (inventory.isEmpty()) {
                        System.out.println("Warehouse is empty; nothing to list in detail.\n");
                    } else {
                        for (int i = 0; i < inventory.size(); i++) {
                            System.out.println((i + 1) + ". " + inventory.get(i).displayInfo());
                        }
                        System.out.println();
                    }
                }
                case 7 -> printShortSummary(inventory);
                default -> System.out.println("Unknown option.\n");
            }
        }
    }

    private static void printMenu() {
        System.out.println("=== Smart Warehouse Management ===");
        System.out.println("1. Add perishable product (PerishableItem)");
        System.out.println("2. Add fragile product (FragileItem)");
        System.out.println("3. List all products (table)");
        System.out.println("4. Restock by SKU");
        System.out.println("5. Remove from stock (by SKU)");
        System.out.println("6. List as displayInfo() one line per item");
        System.out.println("7. Short summary (line count)");
        System.out.println("0. Exit");
    }

    private static void addPerishable(Scanner scanner, List<WarehouseItem> inventory) {
        String name = readNonBlankLine(scanner, "Name: ");
        String sku = readNonBlankLine(scanner, "SKU: ");
        if (findBySku(inventory, sku) != null) {
            System.out.println("A product with this SKU already exists. Cancelled.\n");
            return;
        }
        double weight = readPositiveDouble(scanner, "Weight (kg): ");
        int quantity = readNonNegativeInt(scanner, "Quantity on hand: ");
        double price = readNonNegativeDouble(scanner, "Unit price: ");
        LocalDate expiry = readLocalDate(scanner, "Best-before date (yyyy-MM-dd): ");
        try {
            PerishableItem item = new PerishableItem(name, sku, weight, quantity, price, expiry);
            inventory.add(item);
            System.out.println("Added: " + item.getName() + "\n");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage() + "\n");
        }
    }

    private static void addFragile(Scanner scanner, List<WarehouseItem> inventory) {
        String name = readNonBlankLine(scanner, "Name: ");
        String sku = readNonBlankLine(scanner, "SKU: ");
        if (findBySku(inventory, sku) != null) {
            System.out.println("A product with this SKU already exists. Cancelled.\n");
            return;
        }
        double weight = readPositiveDouble(scanner, "Weight (kg): ");
        int quantity = readNonNegativeInt(scanner, "Quantity on hand: ");
        double price = readNonNegativeDouble(scanner, "Unit price: ");
        int level = readIntInRange(scanner, "Fragility level (1-5): ", 1, 5);
        try {
            FragileItem item = new FragileItem(name, sku, weight, quantity, price, level);
            inventory.add(item);
            System.out.println("Added: " + item.getName() + "\n");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage() + "\n");
        }
    }

    private static void listAll(List<WarehouseItem> inventory) {
        if (inventory.isEmpty()) {
            System.out.println("The warehouse is empty.\n");
            return;
        }
        printRow("SKU", "Name", "Type", "Qty", "Details");
        printSeparator();
        for (WarehouseItem item : inventory) {
            String type = item.getItemTypeLabel();
            String extra = buildExtraColumn(item);
            printRow(
                    trimTo(item.getSku(), TABLE_SKU),
                    trimTo(item.getName(), TABLE_NAME),
                    trimTo(type, TABLE_TYPE),
                    String.valueOf(item.getQuantity()),
                    trimTo(extra, TABLE_EXTRA)
            );
        }
        System.out.println();
    }

    private static String buildExtraColumn(WarehouseItem item) {
        if (item instanceof PerishableItem p) {
            return "until " + p.getExpiryDate();
        }
        if (item instanceof FragileItem f) {
            return "frag. " + f.getFragilityLevel() + "/5";
        }
        return "—";
    }

    private static void printRow(String a, String b, String c, String d, String e) {
        System.out.printf(
                "%-" + TABLE_SKU + "s | %-" + TABLE_NAME + "s | %-" + TABLE_TYPE + "s | %-" + TABLE_QTY
                        + "s | %-" + TABLE_EXTRA + "s%n",
                a, b, c, d, e
        );
    }

    private static void printSeparator() {
        int total = TABLE_SKU + TABLE_NAME + TABLE_TYPE + TABLE_QTY + TABLE_EXTRA + 12;
        System.out.println("-".repeat(total));
    }

    private static String trimTo(String s, int max) {
        if (s == null) {
            return "";
        }
        if (s.length() <= max) {
            return s;
        }
        return s.substring(0, max - 1) + "…";
    }

    private static void addStockBySku(Scanner scanner, List<WarehouseItem> inventory) {
        String sku = readNonBlankLine(scanner, "SKU: ");
        WarehouseItem item = findBySku(inventory, sku);
        if (item == null) {
            System.out.println("Product not found.\n");
        } else {
            int add = readPositiveInt(scanner, "Quantity to add: ");
            item.setQuantity(item.getQuantity() + add);
            System.out.println("New on-hand quantity: " + item.getQuantity() + "\n");
        }
    }

    private static void removeStockBySku(Scanner scanner, List<WarehouseItem> inventory) {
        String sku = readNonBlankLine(scanner, "SKU: ");
        WarehouseItem item = findBySku(inventory, sku);
        if (item == null) {
            System.out.println("Product not found.\n");
        } else {
            int remove = readNonNegativeInt(scanner, "Quantity to remove: ");
            if (item.getQuantity() < remove) {
                System.out.println("Not enough stock. Current: " + item.getQuantity() + ".\n");
            } else {
                item.setQuantity(item.getQuantity() - remove);
                System.out.println("New on-hand quantity: " + item.getQuantity() + "\n");
            }
        }
    }

    private static void printShortSummary(List<WarehouseItem> inventory) {
        if (inventory.isEmpty()) {
            System.out.println("The warehouse is empty. Line items: 0\n");
        } else {
            int totalUnits = 0;
            for (WarehouseItem w : inventory) {
                totalUnits += w.getQuantity();
            }
            System.out.println("Line items in the list: " + inventory.size()
                    + ", total units: " + totalUnits + "\n");
        }
    }

    private static WarehouseItem findBySku(List<WarehouseItem> inventory, String sku) {
        for (WarehouseItem w : inventory) {
            if (w.getSku().equalsIgnoreCase(sku.trim())) {
                return w;
            }
        }
        return null;
    }

    private static String readNonBlankLine(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("Input cannot be empty; try again.");
        }
    }

    private static int readIntInRange(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int v = scanner.nextInt();
                scanner.nextLine();
                if (v >= min && v <= max) {
                    return v;
                }
                System.out.println("Enter a number from " + min + " to " + max + ".");
            } else {
                scanner.nextLine();
                System.out.println("Enter an integer.");
            }
        }
    }

    private static int readNonNegativeInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int v = scanner.nextInt();
                scanner.nextLine();
                if (v >= 0) {
                    return v;
                }
                System.out.println("Quantity cannot be negative.");
            } else {
                scanner.nextLine();
                System.out.println("Enter a non-negative integer.");
            }
        }
    }

    private static int readPositiveInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int v = scanner.nextInt();
                scanner.nextLine();
                if (v > 0) {
                    return v;
                }
                System.out.println("Enter a positive number.");
            } else {
                scanner.nextLine();
                System.out.println("Enter a positive integer.");
            }
        }
    }

    private static double readPositiveDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                double v = scanner.nextDouble();
                scanner.nextLine();
                if (v > 0) {
                    return v;
                }
                System.out.println("Weight must be positive.");
            } else {
                scanner.nextLine();
                System.out.println("Enter a positive number (e.g. 1.5).");
            }
        }
    }

    private static double readNonNegativeDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                double v = scanner.nextDouble();
                scanner.nextLine();
                if (v >= 0) {
                    return v;
                }
                System.out.println("Price cannot be negative.");
            } else {
                scanner.nextLine();
                System.out.println("Enter a non-negative number.");
            }
        }
    }

    private static LocalDate readLocalDate(Scanner scanner, String prompt) {
        while (true) {
            String line = readNonBlankLine(scanner, prompt);
            try {
                return LocalDate.parse(line, ISO_DATE);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date. Use the yyyy-MM-dd format.");
            }
        }
    }
}
