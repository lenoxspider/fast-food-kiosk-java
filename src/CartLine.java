public final class CartLine {
    private final MenuItem item;
    private int quantity;

    public CartLine(MenuItem item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    public MenuItem item() {
        return item;
    }

    public int quantity() {
        return quantity;
    }

    public void addQuantity(int delta) {
        quantity += delta;
    }

    public double lineTotal() {
        return quantity * item.unitPrice();
    }
}

