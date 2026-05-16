import java.util.ArrayList;
import java.util.List;

public final class Cart {
    private final List<CartLine> lines = new ArrayList<>();

    public void add(MenuItem item, int quantity) {
        if (quantity <= 0) {
            return;
        }

        for (CartLine line : lines) {
            if (line.item() == item) {
                line.addQuantity(quantity);
                return;
            }
        }

        lines.add(new CartLine(item, quantity));
    }

    public int totalItems() {
        int count = 0;
        for (CartLine line : lines) {
            count += line.quantity();
        }
        return count;
    }

    public double subtotal() {
        double total = 0.0;
        for (CartLine line : lines) {
            total += line.lineTotal();
        }
        return total;
    }

    public boolean isEmpty() {
        return lines.isEmpty();
    }

    public List<CartLine> linesSnapshot() {
        return new ArrayList<>(lines);
    }
}

