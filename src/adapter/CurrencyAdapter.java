package adapter;

public interface CurrencyAdapter {
    double convertToUSD(double amount);
    String getCurrencySymbol();
    String getCurrencyName();
}
