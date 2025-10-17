package adapter;

public class TengeAdapter implements CurrencyAdapter {
    private static final double TENGE_TO_USD = 0.0022;
    
    @Override
    public double convertToUSD(double amount) {
        return amount * TENGE_TO_USD;
    }
    
    @Override
    public String getCurrencySymbol() {
        return "₸";
    }
    
    @Override
    public String getCurrencyName() {
        return "Kazakhstani Tenge";
    }
}
