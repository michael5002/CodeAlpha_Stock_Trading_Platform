package alpha.code;

import java.io.Serializable;
import java.util.Date;

public class Transaction implements Serializable {
    private String stockSymbol;
    private int quantity;
    private String type; // BUY or SELL
    private double price;
    Date date;

    public Transaction(String stockSymbol, int quantity, String type, double price) {
        this.stockSymbol = stockSymbol;
        this.quantity = quantity;
        this.type = type;
        this.price = price;
        this.date = new Date();
    }

    @Override
    public String toString() {
        System.out.printf(" Shares of %s%n Quantity: %d%n Price: %.2f%n ", stockSymbol,quantity,price);
        System.out.println("Total: " + quantity*price);
        return "" + date;

    }


}
