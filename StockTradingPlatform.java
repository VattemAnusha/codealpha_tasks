import java.io.*;
import java.util.*;


// Stock Class
class Stock {
    String symbol;
    String name;
    double price;

    Stock(String symbol, String name, double price) {
        this.symbol = symbol;
        this.name = name;
        this.price = price;
    }

    void display() {
        System.out.println(symbol + " | " + name + " | $" + price);
    }
}


// Transaction Class
class Transaction {
    String type;
    String symbol;
    int quantity;
    double price;

    Transaction(String type, String symbol, int quantity, double price) {
        this.type = type;
        this.symbol = symbol;
        this.quantity = quantity;
        this.price = price;
    }

    public String toString() {
        return type + " | " + symbol +
                " | Qty: " + quantity +
                " | Price: $" + price;
    }
}


// User Class
class User {

    String name;
    double balance;
    HashMap<String,Integer> portfolio;
    ArrayList<Transaction> history;


    User(String name, double balance) {
        this.name = name;
        this.balance = balance;
        portfolio = new HashMap<>();
        history = new ArrayList<>();
    }


    void buyStock(Stock stock, int qty) {

        double cost = stock.price * qty;

        if(cost > balance) {
            System.out.println("Insufficient Balance");
            return;
        }

        balance -= cost;

        portfolio.put(
            stock.symbol,
            portfolio.getOrDefault(stock.symbol,0)+qty
        );

        history.add(
            new Transaction(
                "BUY",
                stock.symbol,
                qty,
                stock.price
            )
        );

        System.out.println("Stock Bought Successfully");
    }


    void sellStock(Stock stock, int qty) {

        if(!portfolio.containsKey(stock.symbol) ||
           portfolio.get(stock.symbol) < qty) {

            System.out.println("Not enough stocks");
            return;
        }


        balance += stock.price * qty;

        portfolio.put(
            stock.symbol,
            portfolio.get(stock.symbol)-qty
        );


        history.add(
            new Transaction(
                "SELL",
                stock.symbol,
                qty,
                stock.price
            )
        );


        System.out.println("Stock Sold Successfully");
    }


    void showPortfolio(HashMap<String,Stock> market) {

        System.out.println("\n--- Portfolio ---");

        System.out.println("Balance: $" + balance);


        double total = balance;


        for(String s : portfolio.keySet()) {

            int qty = portfolio.get(s);

            Stock stock = market.get(s);

            double value = stock.price * qty;

            total += value;


            System.out.println(
                s + " | Quantity: " + qty +
                " | Value: $" + value
            );
        }


        System.out.println(
            "Total Portfolio Value: $" + total
        );
    }


    void showHistory() {

        System.out.println("\n--- Transactions ---");

        for(Transaction t : history)
            System.out.println(t);
    }


    // File Handling
    void saveFile() {

        try {

            FileWriter fw =
            new FileWriter("portfolio.txt");


            fw.write(name+"\n");
            fw.write(balance+"\n");


            for(String s : portfolio.keySet()) {

                fw.write(
                    s+" "+portfolio.get(s)+"\n"
                );
            }


            fw.close();

            System.out.println("Saved Successfully");

        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}



// Market Class
class Market {

    HashMap<String,Stock> stocks;


    Market() {

        stocks = new HashMap<>();

        stocks.put(
            "AAPL",
            new Stock("AAPL","Apple",180)
        );

        stocks.put(
            "TSLA",
            new Stock("TSLA","Tesla",250)
        );

        stocks.put(
            "GOOG",
            new Stock("GOOG","Google",140)
        );

        stocks.put(
            "AMZN",
            new Stock("AMZN","Amazon",130)
        );
    }


    void displayMarket(){

        System.out.println("\n--- Market Data ---");

        for(Stock s : stocks.values())
            s.display();
    }
}



// Main Class
public class StockTradingPlatform {


    public static void main(String args[]) {


        Scanner sc = new Scanner(System.in);


        Market market = new Market();


        User user =
        new User("Investor",10000);



        while(true){


            System.out.println(
            "\n===== STOCK TRADING PLATFORM ====="
            );


            System.out.println("1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. Portfolio");
            System.out.println("5. History");
            System.out.println("6. Save");
            System.out.println("7. Exit");


            System.out.print("Choice: ");

            int ch = sc.nextInt();



            switch(ch){


                case 1:
                    market.displayMarket();
                    break;



                case 2:

                    System.out.print("Symbol: ");
                    String buy =
                    sc.next().toUpperCase();

                    System.out.print("Quantity: ");
                    int bq = sc.nextInt();


                    if(market.stocks.containsKey(buy))
                        user.buyStock(
                            market.stocks.get(buy),
                            bq
                        );
                    else
                        System.out.println("Invalid Stock");

                    break;




                case 3:

                    System.out.print("Symbol: ");
                    String sell =
                    sc.next().toUpperCase();


                    System.out.print("Quantity: ");
                    int sq = sc.nextInt();



                    if(market.stocks.containsKey(sell))
                        user.sellStock(
                            market.stocks.get(sell),
                            sq
                        );
                    else
                        System.out.println("Invalid Stock");


                    break;




                case 4:
                    user.showPortfolio(market.stocks);
                    break;



                case 5:
                    user.showHistory();
                    break;



                case 6:
                    user.saveFile();
                    break;



                case 7:
                    System.out.println("Thank You!");
                    System.exit(0);



                default:
                    System.out.println("Wrong Choice");
            }
        }
    }
}