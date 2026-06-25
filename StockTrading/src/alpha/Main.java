package alpha;

import alpha.code.Market;

import alpha.code.User;

import java.io.*;
import java.nio.channels.IllegalSelectorException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Market market = new Market();

        User user = loaduser();
        if(user == null){
            System.out.println("Enter name:");
            user = new User(sc.nextLine());
        }
        int choice = 0;
        do{
            menu();

            while(true) {
                try {
                    choice = sc.nextInt();

                    break;
                } catch (InputMismatchException e) {

                    System.out.println("Enter correct input!");
                    menu();
                    sc.nextLine();

                }
            }

            switch (choice){
                case 1:
                    market.displayMarket();
                    break;

                case 2:
                    System.out.println("Enter Stock Symbol: ");
                    String buySymbl = sc.next();

                    if(market.stocks.containsKey(buySymbl.toUpperCase())){
                        int buyQty = 0;
                        try {
                            System.out.println("Enter quantity: ");
                            buyQty = sc.nextInt();
                            user.portfolio.buyStock(market.stocks.get(buySymbl.toUpperCase()),buyQty);
                            System.out.printf("Purchase of %d shares of %s was successful", buyQty, buySymbl.toUpperCase());
                            System.out.println();
                            saveUser(user);
                            break;

                        }catch (InputMismatchException e){
                            System.out.println("Input Digits Only!");
                            break;
                        }

                    }else{
                        System.out.println("Not Found!!");
                        break;
                    }

                case 3:

                    System.out.println("Enter Stock Symbol: ");
                    String sellSymbl = sc.next();

                    if(market.stocks.containsKey(sellSymbl.toUpperCase())){
                        int sellQty = 0;
                        try {
                            System.out.println("Enter quantity: ");
                            sellQty = sc.nextInt();
                            user.portfolio.sellStock(market.stocks.get(sellSymbl.toUpperCase()),sellQty);
                            saveUser(user);
                            break;

                        }catch (InputMismatchException e){
                            System.out.println("Input Digits Only!");
                            break;
                        }

                    }else{
                        System.out.println("Not Found!!");
                    }


                    break;
                case 4:

                    user.portfolio.displayPortfolio(market.stocks);
                    break;

                case 5:
                    user.portfolio.showTransaction();
                    break;

                case 6:
                    saveUser(user);
                    System.out.println("\nPortfolio Saved.");
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Wrong Input!");
                    break;

            }
        }while(choice != 6);

    sc.close();

    }

    public static void menu(){
        String menu = """
                \n1. View Market
                \n2. Buy Stocks
                \n3. Sell Stocks
                \n4. View Portfolio
                \n5. View Transactions
                \n6. Save & Exit
                
                CHOOSE OPTION:
                """;

        System.out.println(menu);
    }

    static final String FILE_NAME = "portfolio.dxt";
    public static void saveUser(User user){
        try(ObjectOutputStream ob = new ObjectOutputStream(new FileOutputStream(FILE_NAME))){
            ob.writeObject(user);
        }catch (IOException e){
            System.out.println("Error saving portfolio");
        }
    }

    public static User loaduser(){
        try(ObjectInputStream objectInput = new ObjectInputStream(new FileInputStream(FILE_NAME))){
            return (User) objectInput.readObject();
        }catch (Exception e){
            return null;
        }
    }
}
