# Fast Food Kiosk (Java)

A small console app that simulates a fast-food self-order kiosk: add items, view cart, and print a receipt at checkout.

## Run

From the `kiosk-system` folder:

```powershell
javac -d out src\*.java
java -cp out KioskApp
```

## Features

- Add items with quantity (no negative quantities)
- View cart + running subtotal
- Checkout receipt with tax + optional promo code
- Input validation (handles non-numeric input)
- Optional: save receipt to `receipts/receipt-*.txt` (ignored by git)
