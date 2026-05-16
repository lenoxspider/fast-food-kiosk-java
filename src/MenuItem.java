public enum MenuItem {
    BURGER("Burger", 5.99),
    FRIES("Fries", 2.50);

    private final String displayName;
    private final double unitPrice;

    MenuItem(String displayName, double unitPrice) {
        this.displayName = displayName;
        this.unitPrice = unitPrice;
    }

    public String displayName() {
        return displayName;
    }

    public double unitPrice() {
        return unitPrice;
    }
}

