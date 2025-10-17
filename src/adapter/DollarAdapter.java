package adapter;

public class DollarAdapter implements CurrencyAdapter {
    @Override
    public double convertToUSD(double amount) {
        return amount;
    }
    
    @Override
    public String getCurrencySymbol() {
        return "$";
    }
    
    @Override
    public String getCurrencyName() {
        return "US Dollar";
    }
}
