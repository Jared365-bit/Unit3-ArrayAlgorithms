public class MarketRunner {
    public static void main(String[] args) {
        PriceFeed feed = new PriceFeed("NVDA");
        MarketMonitor market = new MarketMonitor();
        int count = 0;
        try {
            while (count != 50) {
                double price = feed.fetchPrice();
                market.processTick(price);
                System.out.println(market);
                Thread.sleep(50000);
                count++;

            }
        } catch (Exception e) {

        }
    }

}
