package adapter;

public class RubleAdapter implements CurrencyAdapter {
    private static final double RUBLE_TO_USD = 0.011;
    
    @Override
    public double convertToUSD(double amount) {
        return amount * RUBLE_TO_USD;
    }
    
    @Override
    public String getCurrencySymbol() {
        return "₽";
    }
    
    @Override
    public String getCurrencyName() {
        return "Russian Ruble";
    }
}
