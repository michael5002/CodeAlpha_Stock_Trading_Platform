package alpha.code;

import java.io.Serializable;
import java.util.Random;

public class Stock implements Serializable {

    private String symbol;
    private double currentPrice;
    private double previousPrice;

    public Stock(String symbol, double price) {
        this.symbol = symbol;
        this.currentPrice = price;
        this.previousPrice = price;
    }
    public Stock(double price){
        this.currentPrice = price;

    }

    public String getSymbol() {
        return symbol;
    }

    public double getPrice() {
        return currentPrice;
    }

    public double getPreviousPrice() {
        return previousPrice;
    }

    public void updatePrice() {

        previousPrice = currentPrice;

        Random random = new Random();

        double percentage = (random.nextDouble() * 10) - 5;

        currentPrice += currentPrice * percentage / 100;

        if(currentPrice < 1){
            currentPrice = 1;
        }
    }

    public double getPriceChange() {
        return currentPrice - previousPrice;
    }

    public double getPriceChangePercent() {

        return ((currentPrice - previousPrice) / previousPrice) * 100;
    }
}