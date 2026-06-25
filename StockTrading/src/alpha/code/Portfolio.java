package alpha.code;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Portfolio implements Serializable {
    private HashMap<String, Integer> holdings = new HashMap<>();
    private List<Transaction> transactions = new ArrayList<>();

    public void displayPortfolio(HashMap<String, Stock> market){
        if(transactions.isEmpty()){
            System.out.println();
            System.out.println("Portfolio Is Empty!...");
            return;
        }
        double totalValue = 0;
        System.out.println("\nPortfolio Summary");
        for(String symbl : holdings.keySet()){
            int qty = holdings.get(symbl);
            double price = market.get(symbl).getPrice();
            double value = qty*price;
            totalValue += value;
            System.out.printf("%s | Quantity: %d | Value %.2f", symbl,qty,value);
//            System.out.println(symbl + " | Quantity: " + qty +
//                    " | Value "+ value);
            System.out.println();

        }
        System.out.printf("Total PortFolio Value: %.2f", totalValue);
        System.out.println();
    }
    public void buyStock(Stock stock, int quantity){
        holdings.put(
                stock.getSymbol(),
                holdings.getOrDefault(stock.getSymbol(), 0) + quantity);
        transactions.add(
                new Transaction(
                        stock.getSymbol(),
                        quantity,
                        "Buy",
                        stock.getPrice()
                )
        );
    }

    public void sellStock(Stock stock, int quantity){
        int owned = holdings.getOrDefault(stock.getSymbol(),0);

        if(quantity <= owned){
            holdings.put(stock.getSymbol(), owned-quantity);
            transactions.add(new Transaction(stock.getSymbol(), quantity,"Sell",stock.getPrice()));
            System.out.printf("Sales of %d shares of %s was successful", quantity, stock.getSymbol());
            System.out.println("\nBalance = " + (owned-quantity));
            System.out.println();
        }else{
            System.out.println("Insufficient Balance!");


        }

    }

    public void showTransaction(){
        System.out.println("\nTransaction History");
        if(transactions.isEmpty()){
            System.out.println("\nBlank...");
            return;
        }
        for(Transaction tn : transactions){
            System.out.println(tn);
        }
    }

}
