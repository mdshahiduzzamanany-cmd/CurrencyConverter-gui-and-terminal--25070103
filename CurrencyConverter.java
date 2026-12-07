
import java.util.HashMap;

public class CurrencyConverter {

    private HashMap<String, Double> rates = new HashMap<>();

    public CurrencyConverter() {

        // Sample exchange rates against USD
        rates.put("USD", 1.0);
        rates.put("BDT", 122.0);
        rates.put("EUR", 0.92);
        rates.put("GBP", 0.79);
        rates.put("INR", 87.0);
        rates.put("JPY", 153.0);
    }

    public void displayCurrencies() {

        System.out.println("\nAvailable Currencies:");
        System.out.println("USD - US Dollar");
        System.out.println("BDT - Bangladeshi Taka");
        System.out.println("EUR - Euro");
        System.out.println("GBP - British Pound");
        System.out.println("INR - Indian Rupee");
        System.out.println("JPY - Japanese Yen");
    }

    public double convert(double amount,
                          String from,
                          String to) {

        from = from.toUpperCase();
        to = to.toUpperCase();

        if (!rates.containsKey(from) ||
            !rates.containsKey(to)) {

            return -1;
        }

        // Convert source currency into USD
        double usd = amount / rates.get(from);

        // Convert USD into target currency
        double result = usd * rates.get(to);

        return result;
    }
}
