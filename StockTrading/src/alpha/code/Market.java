package alpha.code;

import java.util.HashMap;

public class Market {
    public HashMap<String, Stock> stocks = new HashMap<>();
    public void updateMarket(){

        for(Stock stock : stocks.values()){

            stock.updatePrice();


        }

    }

    public Market(){
        stocks.put("GTCO", new Stock("GTCO",145));
        stocks.put("ARADEL", new Stock("ARADEL",1750));
        stocks.put("CWG", new Stock("CWG",20.65));
        stocks.put("CUTIX", new Stock("CUTIX",2.90));
        stocks.put("DANGCEM", new Stock("DANGCEM",145));

    }



    //outputs available shares
    public void displayMarket(){

        updateMarket();

        System.out.println("\nMARKET DATA");

        for(Stock stock : stocks.values()){

            System.out.printf(
                    "%-10s Current: %.2f Previous: %.2f Change: %.2f%% %n",
                    stock.getSymbol(),
                    stock.getPrice(),
                    stock.getPreviousPrice(),
                    stock.getPriceChangePercent()
            );
        }

    }

    public Stock get(String symbol) {
        return stocks.get(symbol);
    }
}
