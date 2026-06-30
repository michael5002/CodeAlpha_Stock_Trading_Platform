package alpha;

import alpha.code.Market;

import alpha.code.Stock;
import alpha.code.Transaction;
import alpha.code.User;

import java.io.*;
import java.nio.channels.IllegalSelectorException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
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

                //buy Stocks
                case 2:
                    System.out.println("Enter Stock Symbol: ");
                    String buySymbl = sc.next().toUpperCase();

                    if (market.stocks.containsKey(buySymbl)) {

                        try {
                            System.out.println("Enter quantity: ");
                            int buyQty = sc.nextInt();

                            if (buyQty <= 0) {
                                System.out.println("Invalid quantity!");
                                break;
                            }

                            // Get the selected stock
                            Stock stock = market.stocks.get(buySymbl);

                            // Calculate total cost
                            double totalCost = buyQty * stock.getPrice();

                            // Check balance
                            if (user.getBalance() < totalCost) {
                                System.out.println("Insufficient funds!");
                                System.out.printf("Balance = %.2f", user.getBalance());
                                System.out.printf("\nTotal cost = %.2f",totalCost);
                                System.out.println();
                                break;
                            }

                            //outputs balance before purchase
                            System.out.printf("Balance = %.2f\n", user.getBalance());
                            // Deduct balance
                            user.setBalance(user.getBalance() - totalCost);

                            // Buy stock
                            user.getPortfolio().buyStock(stock, buyQty);


                            System.out.printf("Purchase of %d shares of %s was successful.%n",
                                    buyQty, buySymbl);

                            System.out.printf("Remaining Balance: %.2f%n",
                                    user.getBalance());

                            savePerformance(user,market);
                            saveUser(user);
                            market.updateMarket();
                            break;

                        } catch (InputMismatchException e) {
                            System.out.println("Input digits only!");
                            sc.nextLine(); // clear invalid input
                            break;
                        }

                    } else {
                        System.out.println("Stock not found!");
                        break;
                    }

                //sell Stocks
                case 3:
                    System.out.println("Enter Stock Symbol: ");
                    String sellSymbl = sc.next().toUpperCase();

                    if (market.stocks.containsKey(sellSymbl)) {

                        try {
                            System.out.println("Enter quantity: ");
                            int sellQty = sc.nextInt();

                            if (sellQty <= 0) {
                                System.out.println("Invalid quantity!");
                                break;
                            }

                            // Get the selected stock
                            Stock stock = market.stocks.get(sellSymbl);

                            // Calculate total cost
                            double totalSale = sellQty * stock.getPrice();

                            boolean sold = user.getPortfolio().sellStock(stock,sellQty);

                            if(sold){
                                // Add balance
                                user.setBalance(user.getBalance() + totalSale);

                                // Buy stock
                                user.getPortfolio().sellStock(stock, sellQty);

                                System.out.printf("Remaining Balance: %.2f%n",
                                        user.getBalance());

                                savePerformance(user,market);
                                saveUser(user);
                                market.updateMarket();
                                break;
                            }


                        } catch (InputMismatchException e) {
                            System.out.println("Input digits only!");
                            sc.nextLine(); // clear invalid input
                            break;
                        }

                    } else {
                        System.out.println("Stock not found!");

                    }
                    break;

                case 4:

                    user.portfolio.displayPortfolio(market.stocks,user.getBalance());
                    market.updateMarket();
                    break;

                case 5:

                    user.portfolio.showTransaction();
                    break;

                case 6:
                    showPerformanceHistory();

                case 7:
                    savePerformance(user,market);
                    saveUser(user);
                    System.out.println("\nPortfolio Saved.");
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Wrong Input!");
                    break;

            }
        }while(choice != 7);

    sc.close();

    }

    public static void menu(){
        String menu = """
                \n1. View Market
                \n2. Buy Stocks
                \n3. Sell Stocks
                \n4. View Portfolio
                \n5. View Transactions
                \n6. View Performance History
                \n7. Save & Exit
                
                CHOOSE OPTION:
                """;

        System.out.println(menu);
    }

    static final String HISTORY_FILE = "performance.txt";

    public static void savePerformance(User user, Market market) {

        try (FileWriter writer = new FileWriter(HISTORY_FILE, true)) {

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

            String time = LocalDateTime.now().format(formatter);

            double value =
                    user.getPortfolio().getPortfolioValue(market);

            writer.write(time + "," + value + "\n");

        } catch (IOException e) {

            System.out.println("Unable to save performance history.");

        }
    }

    public static void showPerformanceHistory() {

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(HISTORY_FILE))) {

            String line;

            System.out.println("\nPortfolio Performance History\n");

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                System.out.printf(
                        "%s    Portfolio Value: ₦%.2f%n",
                        parts[0],
                        Double.parseDouble(parts[1])
                );
            }

        } catch (IOException e) {

            System.out.println("No history available.");

        }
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
