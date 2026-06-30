package alpha.code;

import java.io.Serializable;

//represents a trader.
public class User implements Serializable {
    private String name;
    private double balance;
    public Portfolio portfolio = new Portfolio();


    public User(String name){
        this.name=name;
        this.balance =10000;
        this.portfolio = new Portfolio();
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public Portfolio getPortfolio() {
        return portfolio;
    }


}
