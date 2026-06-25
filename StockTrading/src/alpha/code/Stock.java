package alpha.code;

//represents a stock in the market
public class Stock {
//    private String companyName;
    private String symbol;
    private double price;

    public Stock( String symbol, double price) {
//        this.companyName = name;
        this.symbol = symbol;
        this.price = price;
    }

//    public String getCompanyName() {
//        return companyName;
//    }

    public String getSymbol() {
        return symbol;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
