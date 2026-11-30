public class MarketMonitor {
    private double currentPrice;
    private double tickChange;
    private double highestPrice;
    private double lowestPrice;
    private int totalTicks;
    private double priceSum; 

    public MarketMonitor() {
        currentPrice = 0.0;
        tickChange = 0.0;
        highestPrice = Double.MIN_VALUE;
        lowestPrice = Double.MAX_VALUE;
        totalTicks = 0;
        priceSum = 0.0;
    } 

    public double getAveragePrice() {
        if (totalTicks == 0) {
            return 0.0;
        }
        return priceSum / totalTicks;
    } 

    public void processTick(double newPrice) {
        
    }

    public String toString() {
        return String.format("Current Price: %.2f, Tick Change: %.2f, Highest Price: %.2f, Lowest Price: %.2f, Average Price: %.2f",
                currentPrice, tickChange, highestPrice, lowestPrice, getAveragePrice());
    }
}
