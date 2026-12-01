public class MarketMonitor {
    private double currentPrice;
    private double tickChange;
    private double lowestPrice;
    private double highestPrice;
    private int totalTicks;
    private double priceSum;

    public MarketMonitor() {
        totalTicks = 0;
        currentPrice = 0;
        tickChange = 0;
        highestPrice = 0;
        lowestPrice = 0;
        priceSum = 0;

    }

    public double getCurrentPrice() {
        return currentPrice;
    }

    public double getHighestPrice() {
        return highestPrice;
    }

    public double getLowestPrice() {
        return lowestPrice;
    }

    public int getTotalTicks() {
        return totalTicks;
    }

    public double getAveragePrice() {
        if (totalTicks == 0) {
            return 0.0;
        }
        return priceSum / totalTicks;
    }

    public void processTick(String line) {
        // the line looks like "228.62 +0.12": PRICE, a space, TICK_CHANGE
        int space = line.indexOf(" ");
        double price = Double.parseDouble(line.substring(0, space));
        double change = Double.parseDouble(line.substring(space + 1));

        if (totalTicks == 0) {
            currentPrice = price;
            tickChange = change;
            lowestPrice = price;
            highestPrice = price;
            priceSum += price;
            totalTicks++;
        } else {
            tickChange = change;
            currentPrice = price;
            if (price < lowestPrice) {
                lowestPrice = price;
            } else if (price > highestPrice) {
                highestPrice = price;
            }
            priceSum += price;
            totalTicks++;
        }
    }

    public String toString() {
        return String.format("Tick %d | Price: $%,.2f (%+.2f) | High: $%,.2f | Low: $%,.2f | Avg: $%,.2f",
                totalTicks, currentPrice, tickChange, highestPrice, lowestPrice, getAveragePrice());
    }
}
