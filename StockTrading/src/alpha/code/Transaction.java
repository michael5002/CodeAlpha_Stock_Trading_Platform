package alpha.code;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class Transaction implements Serializable {
    private String stockSymbol;
    private int quantity;
    private String type; // BUY or SELL
    private double price;
    private LocalDateTime transactionTime;

    public Transaction(String stockSymbol, int quantity, String type, double price) {
        this.stockSymbol = stockSymbol;
        this.quantity = quantity;
        this.type = type;
        this.price = price;
        transactionTime = LocalDateTime.now();
    }

    public Transaction(String stockSymbol){
        this.stockSymbol=stockSymbol;
    }

    @Override
    public String toString() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

        return String.format("""
            -----------------------------
            %s

            Stock      : %s
            Quantity   : %d
            Price      : %.2f
            Total      : %.2f
            Time       : %s
            -----------------------------
            """,
                type.toUpperCase(),
                stockSymbol,
                quantity,
                price,
                quantity * price,
                transactionTime.format(formatter)
        );
    }


}
