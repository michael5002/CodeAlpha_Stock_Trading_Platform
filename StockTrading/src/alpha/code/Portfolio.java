package alpha.code;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Portfolio implements Serializable {
    private HashMap<String, Holding> holdings = new HashMap<>();
    private List<Transaction> transactions = new ArrayList<>();

    public void displayPortfolio(HashMap<String, Stock> market, double balance) {

        if (holdings.isEmpty()) {
            System.out.println("\nPortfolio is Empty!");
            return;
        }

        double totalInvested = 0;
        double totalCurrentValue = 0;

        System.out.println("\n================ PORTFOLIO SUMMARY ================\n");

        for (Holding holding : holdings.values()) {

            Stock stock = market.get(holding.getSymbol());

            int quantity = holding.getQuantity();

            double averagePrice = holding.getAverageBuyPrice();

            double currentPrice = stock.getPrice();

            double invested = quantity * averagePrice;

            double currentValue = quantity * currentPrice;

            double profitLoss = currentValue - invested;

            double percentageReturn = (profitLoss / invested) * 100;

            totalInvested += invested;
            totalCurrentValue += currentValue;

            System.out.println("Stock: " + holding.getSymbol());
            System.out.printf("Quantity        : %d%n", quantity);
            System.out.printf("Bought At       : %.2f%n", averagePrice);
            System.out.printf("Current Price   : %.2f%n", currentPrice);
            System.out.printf("Invested        : %.2f%n", invested);
            System.out.printf("Current Value   : %.2f%n", currentValue);
            System.out.printf("Profit/Loss     : %+.2f%n", profitLoss);
            System.out.printf("Return          : %+.2f%%%n", percentageReturn);
            System.out.println("---------------------------------------------");
        }

        double totalAssets = balance + totalCurrentValue;
        double overallProfit = totalCurrentValue - totalInvested;

        double overallReturn = 0;

        if (totalInvested > 0) {
            overallReturn = (overallProfit / totalInvested) * 100;
        }

        System.out.println("\n============== OVERALL SUMMARY ==============");
        System.out.printf("Cash Balance      : %.2f%n", balance);
        System.out.printf("Amount Invested   : %.2f%n", totalInvested);
        System.out.printf("Portfolio Value   : %.2f%n", totalCurrentValue);
        System.out.printf("Total Assets      : %.2f%n", totalAssets);
        System.out.printf("Overall Profit    : %+.2f%n", overallProfit);
        System.out.printf("Overall Return    : %+.2f%%%n", overallReturn);
        System.out.println("=============================================");
    }

    public void buyStock(Stock stock, int quantity) {
        Holding holding = holdings.get(stock.getSymbol());

        if (holding == null) {

            holdings.put(
                    stock.getSymbol(),
                    new Holding(
                            stock,
                            quantity,
                            stock.getPrice()
                    )
            );

        } else {

            int newQuantity =
                    holding.getQuantity() + quantity;

            double averagePrice =
                    ((holding.getQuantity() * holding.getAverageBuyPrice())
                            + (quantity * stock.getPrice()))
                            / newQuantity;

            holding.setQuantity(newQuantity);
            holding.setAverageBuyPrice(averagePrice);

        }

        transactions.add(new Transaction(stock.getSymbol(),
                quantity,"Buy",stock.getPrice()));

    }

    public boolean sellStock(Stock stock, int quantity) {
        Holding holding =
                holdings.get(stock.getSymbol());

        if (holding == null) {

            System.out.println("You do not own this stock.");

            return false;

        }

        int owned = holding.getQuantity();

        if(owned>=quantity){
            transactions.add(new Transaction(stock.getSymbol(), quantity, "Sell", stock.getPrice()));
            System.out.printf("Sales of %d shares of %s was successful", quantity, stock.getSymbol());
            System.out.println();
            return true;

        }else{
            System.out.println("Insufficient Balance!");
            System.out.println("Available quantity: " + owned);

            return false;
        }


    }


    public void showTransaction() {
        System.out.println("\nTransaction History");
        if (transactions.isEmpty()) {
            System.out.println("\nBlank...");
            return;
        }
        for (Transaction tn : transactions) {
            System.out.println(tn);
        }
    }

    public double getPortfolioValue(Market market) {

        double total = 0;

        for (Holding holding : holdings.values()) {

            Stock stock = market.get(holding.getSymbol());

            total += holding.getQuantity() * stock.getPrice();
        }

        return total;
    }



}





