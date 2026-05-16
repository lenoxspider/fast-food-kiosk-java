import java.util.List;

public record Receipt(
        List<CartLine> lines,
        int totalItems,
        double subtotal,
        double discountAmount,
        double taxAmount,
        double total
) {}

