import java.util.List;
import java.util.Scanner;

public class KioskApp {
    private static final double SALES_TAX_RATE = 0.07; // 7%

    public static void main(String[] args) {
        Cart cart = new Cart();
        try (Scanner scanner = new Scanner(System.in)) {
            ConsoleIO io = new ConsoleIO(scanner);

            while (true) {
                System.out.println();
                System.out.println("--- Fast Food Kiosk ---");
                System.out.println("1. Add Burger (" + Money.format(MenuItem.BURGER.unitPrice()) + ")");
                System.out.println("2. Add Fries (" + Money.format(MenuItem.FRIES.unitPrice()) + ")");
                System.out.println("3. View Cart");
                System.out.println("4. Checkout");

                int choice = io.readInt("Enter your choice: ");

                switch (choice) {
                    case 1 -> addItem(io, cart, MenuItem.BURGER);
                    case 2 -> addItem(io, cart, MenuItem.FRIES);
                    case 3 -> printCart(cart);
                    case 4 -> {
                        checkout(io, cart);
                        return;
                    }
                    default -> System.out.println("Invalid choice. Please select 1–4.");
                }
            }
        }
    }

    private static void addItem(ConsoleIO io, Cart cart, MenuItem item) {
        int quantity = io.readInt("Enter quantity of " + item.displayName() + ": ");
        if (quantity < 0) {
            System.out.println("Error: Quantity cannot be negative.");
            return;
        }
        if (quantity == 0) {
            System.out.println("Nothing added.");
            return;
        }

        cart.add(item, quantity);
        System.out.println("Added " + quantity + " " + item.displayName() + "(s) to cart.");
    }

    private static void printCart(Cart cart) {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }

        System.out.println();
        System.out.println("--- Cart ---");
        List<CartLine> lines = cart.linesSnapshot();
        for (CartLine line : lines) {
            System.out.println(
                    line.quantity() + "x " + line.item().displayName()
                            + " @ " + Money.format(line.item().unitPrice())
                            + " = " + Money.format(line.lineTotal())
            );
        }
        System.out.println("Subtotal: " + Money.format(cart.subtotal()));
    }

    private static void checkout(ConsoleIO io, Cart cart) {
        System.out.println();
        System.out.println("--- Checkout ---");
        if (cart.isEmpty()) {
            System.out.println("No items purchased.");
            return;
        }

        Receipt receipt = buildReceipt(io, cart);
        String receiptText = ReceiptFormatter.format(receipt);
        System.out.println(receiptText);

        if (io.readYesNo("Save receipt to file?")) {
            try {
                var path = ReceiptWriter.writeToReceiptsFolder(receiptText);
                System.out.println("Saved: " + path.toString());
            } catch (Exception e) {
                System.out.println("Could not save receipt: " + e.getMessage());
            }
        }

        System.out.println("Thanks for your order!");
    }

    private static Receipt buildReceipt(ConsoleIO io, Cart cart) {
        double subtotal = cart.subtotal();
        double discountAmount = computeDiscount(io, subtotal);
        double taxable = Math.max(0.0, subtotal - discountAmount);
        double taxAmount = taxable * SALES_TAX_RATE;
        double total = taxable + taxAmount;

        return new Receipt(
                cart.linesSnapshot(),
                cart.totalItems(),
                subtotal,
                discountAmount,
                taxAmount,
                total
        );
    }

    private static double computeDiscount(ConsoleIO io, double subtotal) {
        String code = io.readLine("Promo code (press Enter to skip): ");
        if (code.isBlank()) {
            return 0.0;
        }

        if (code.equalsIgnoreCase("STUDENT10")) {
            return subtotal * 0.10;
        }
        if (code.equalsIgnoreCase("FREEMEAL")) {
            return Math.min(subtotal, 5.00);
        }

        System.out.println("Unknown promo code. No discount applied.");
        return 0.0;
    }
}
