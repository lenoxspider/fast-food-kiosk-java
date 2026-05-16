import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ReceiptFormatter {
    private static final DateTimeFormatter STAMP = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private ReceiptFormatter() {}

    public static String format(Receipt receipt) {
        StringBuilder sb = new StringBuilder();
        sb.append("--- Fast Food Kiosk Receipt ---").append(System.lineSeparator());
        sb.append("Date: ").append(LocalDateTime.now().format(STAMP)).append(System.lineSeparator());
        sb.append(System.lineSeparator());

        for (CartLine line : receipt.lines()) {
            sb.append(line.quantity())
                    .append("x ")
                    .append(line.item().displayName())
                    .append(" @ ")
                    .append(Money.format(line.item().unitPrice()))
                    .append(" = ")
                    .append(Money.format(line.lineTotal()))
                    .append(System.lineSeparator());
        }

        sb.append(System.lineSeparator());
        sb.append("Items: ").append(receipt.totalItems()).append(System.lineSeparator());
        sb.append("Subtotal: ").append(Money.format(receipt.subtotal())).append(System.lineSeparator());
        if (receipt.discountAmount() > 0) {
            sb.append("Discount: -").append(Money.format(receipt.discountAmount())).append(System.lineSeparator());
        }
        sb.append("Tax: ").append(Money.format(receipt.taxAmount())).append(System.lineSeparator());
        sb.append("Total: ").append(Money.format(receipt.total())).append(System.lineSeparator());

        return sb.toString();
    }
}

