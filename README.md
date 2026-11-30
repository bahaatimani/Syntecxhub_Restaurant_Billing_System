# SyntecxHub Restaurant Billing System

A Java console application for managing a restaurant menu and calculating itemized bills.

## Features

- Browse menu items grouped by Pizza, Burgers, Beverages, and Desserts
- Add and remove menu items during a session
- Add items and quantities to the current bill
- Print an itemized receipt with subtotal, tax, and total
- Change the tax rate during a session
- Validate menu choices, item names, prices, quantities, and tax rates

## Run in Eclipse

1. Open `RestaurantBillingSystem.java`.
2. Choose **Run As > Java Application**.
3. Use the numbered options in the Console.

## Prices and tax

Menu prices are sample dollar amounts. The tax rate starts at 5% as a demonstration value and can be changed with option 6. Enter `5` to apply 5% tax.

## Data

Menu items and the current bill are held in memory. They reset when the program exits. Printing a receipt clears the current bill.