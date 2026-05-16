import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ReceiptWriter {
    private static final DateTimeFormatter FILE_STAMP = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

    private ReceiptWriter() {}

    public static Path writeToReceiptsFolder(String receiptText) throws IOException {
        Path dir = Path.of("receipts");
        Files.createDirectories(dir);
        Path file = dir.resolve("receipt-" + LocalDateTime.now().format(FILE_STAMP) + ".txt");
        Files.writeString(file, receiptText, StandardCharsets.UTF_8);
        return file;
    }
}

