import java.text.NumberFormat;
import java.util.Locale;

public final class Money {
    private static final NumberFormat USD = NumberFormat.getCurrencyInstance(Locale.US);

    private Money() {}

    public static String format(double amount) {
        return USD.format(amount);
    }
}

