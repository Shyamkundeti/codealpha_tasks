import java.io.*;
import java.util.*;

// Stock class
class Stock {
    private final String symbol;
    private double price;

    public Stock(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
    }

    public String getSymbol() { return symbol; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return symbol + ": $" + price;
    }
}

// User class
class User {
    private String name;
    private double cashBalance;
    private final Map<String, Integer> portfolio;

    public User(String name, double cashBalance) {
        this.name = name;
        this.cashBalance = cashBalance;
        this.portfolio = new HashMap<>();
    }

    public void buyStock(Stock stock, int quantity) {
        double cost = stock.getPrice() * quantity;
        if (cashBalance >= cost) {
            cashBalance -= cost;
            portfolio.put(stock.getSymbol(), portfolio.getOrDefault(stock.getSymbol(), 0) + quantity);
            System.out.println(name + " bought " + quantity + " shares of " + stock.getSymbol() + " at $" + stock.getPrice());
            logTransaction("BUY", stock.getSymbol(), quantity, stock.getPrice());
        } else {
            System.out.println("Not enough balance to buy!");
        }
    }

    public void sellStock(Stock stock, int quantity) {
        int owned = portfolio.getOrDefault(stock.getSymbol(), 0);
        if (owned >= quantity) {
            double revenue = stock.getPrice() * quantity;
            cashBalance += revenue;
            portfolio.put(stock.getSymbol(), owned - quantity);
            System.out.println(name + " sold " + quantity + " shares of " + stock.getSymbol() + " at $" + stock.getPrice());
            logTransaction("SELL", stock.getSymbol(), quantity, stock.getPrice());
        } else {
            System.out.println("Not enough shares to sell!");
        }
    }

    public void showPortfolio(Map<String, Stock> market) {
        System.out.println("\nPortfolio of " + name + ":");
        double totalValue = cashBalance;
        for (String symbol : portfolio.keySet()) {
            int qty = portfolio.get(symbol);
            double value = qty * market.get(symbol).getPrice();
            System.out.println(symbol + ": " + qty + " shares (Value: $" + value + ")");
            totalValue += value;
        }
        System.out.println("Cash Balance: $" + cashBalance);
        System.out.println("Total Portfolio Value: $" + totalValue);
    }

    // Save portfolio to file
    public void savePortfolio(String filename) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            pw.println(name + "," + cashBalance);
            for (String symbol : portfolio.keySet()) {
                pw.println(symbol + "," + portfolio.get(symbol));
            }
            System.out.println("Portfolio saved to " + filename);
        } catch (IOException e) {
            System.err.println("Error saving portfolio: " + e.getMessage());
        }
    }

    // Load portfolio from file
    @SuppressWarnings("UnnecessaryTemporaryOnConversionFromString")
    public void loadPortfolio(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String[] userData = br.readLine().split(",");
            this.name = userData[0];
            this.cashBalance = Double.parseDouble(userData[1]);
            portfolio.clear();
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                portfolio.put(data[0], Integer.parseInt(data[1]));
            }
            System.out.println("Portfolio loaded from " + filename);
        } catch (IOException e) {
            System.err.println("Error loading portfolio: " + e.getMessage());
        }
    }

    // Log transactions
    private void logTransaction(String type, String symbol, int qty, double price) {
        try (PrintWriter pw = new PrintWriter(new FileWriter("transactions.log", true))) {
            pw.println(type + "," + symbol + "," + qty + "," + price + "," + new Date());
        } catch (IOException e) {
            System.err.println("Error logging transaction: " + e.getMessage());
        }
    }

    // Export portfolio to CSV
    public void exportPortfolioCSV(String filename, Map<String, Stock> market) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            pw.println("Symbol,Quantity,Value");
            for (String symbol : portfolio.keySet()) {
                int qty = portfolio.get(symbol);
                double value = qty * market.get(symbol).getPrice();
                pw.println(symbol + "," + qty + "," + value);
            }
            pw.println("Cash Balance,," + cashBalance);
            System.out.println("Portfolio exported to " + filename);
        } catch (IOException e) {
            System.err.println("Error exporting portfolio: " + e.getMessage());
        }
    }
}

// Market class
class Market {
    private final Map<String, Stock> stocks;

    public Market() {
        stocks = new HashMap<>();
        stocks.put("AAPL", new Stock("AAPL", 150));
        stocks.put("GOOG", new Stock("GOOG", 2800));
        stocks.put("TSLA", new Stock("TSLA", 700));
        stocks.put("MSFT", new Stock("MSFT", 300));
    }

    public Map<String, Stock> getStocks() { return stocks; }

    public void updatePrices() {
        Random rand = new Random();
        for (Stock stock : stocks.values()) {
            double change = (rand.nextDouble() - 0.5) * 10; // random fluctuation
            stock.setPrice(Math.round((stock.getPrice() + change) * 100.0) / 100.0);
        }
    }

    public void showMarketData() {
        System.out.println("\n--- Market Data ---");
        for (Stock stock : stocks.values()) {
            System.out.println(stock);
        }
        System.out.println("-------------------");
    }
}

// Main Simulation
public class StockTradingPlatform {
    public static void main(String[] args) {
        Market market = new Market();
        User user = new User("Shyam", 5000);

        for (int day = 1; day <= 3; day++) {
            System.out.println("\nDay " + day);
            market.updatePrices();
            market.showMarketData();

            if (day == 1) user.buyStock(market.getStocks().get("AAPL"), 10);
            if (day == 2) user.sellStock(market.getStocks().get("AAPL"), 5);

            user.showPortfolio(market.getStocks());
        }

        // File I/O examples
        user.savePortfolio("portfolio.txt");
        user.exportPortfolioCSV("portfolio.csv", market.getStocks());
    }
}
