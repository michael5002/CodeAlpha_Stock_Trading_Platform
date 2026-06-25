package alpha.code;

import java.util.HashMap;

public class Market {
    public HashMap<String, Stock> stocks = new HashMap<>();


    public Market(){
        stocks.put("GTCO", new Stock("GTCO",145));
        stocks.put("ARADEL", new Stock("ARADEL",1750));
        stocks.put("CWG", new Stock("CWG",20.65));
        stocks.put("CUTIX", new Stock("CUTIX",2.90));
        stocks.put("DANGCEM", new Stock("DANGCEM",145));

    }



    //outputs available shares
    public void displayMarket(){
        System.out.println("\nMARKET DATA");
        for(Stock s: stocks.values()){
            System.out.println(s.getSymbol() + ": $" + s.getPrice());
        }
    }

}
