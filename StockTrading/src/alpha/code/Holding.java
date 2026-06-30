package alpha.code;

import java.io.Serializable;

public class Holding implements Serializable {

    private Stock stock;
    private int quantity;
    private double averageBuyPrice;

    public Holding(Stock stock, int quantity, double averageBuyPrice) {
        this.stock = stock;
        this.quantity = quantity;
        this.averageBuyPrice = averageBuyPrice;
    }

    public Stock getStock() {
        return stock;
    }
    public String getSymbol() {
        return stock.getSymbol();
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getAverageBuyPrice() {
        return averageBuyPrice;
    }

    public void setAverageBuyPrice(double averageBuyPrice) {
        this.averageBuyPrice = averageBuyPrice;
    }

    public double getCurrentValue(){

        return quantity * stock.getPrice();

    }

    public double getCostBasis(){

        return quantity * averageBuyPrice;

    }

    public double getProfitLoss(){

        return getCurrentValue() - getCostBasis();

    }

    public double getReturnPercentage(){

        return (getProfitLoss()/getCostBasis())*100;

    }


}

