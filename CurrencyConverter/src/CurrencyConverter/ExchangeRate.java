package CurrencyConverter;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;

public class ExchangeRate {
	private Country fromCurrency;
	private Country toCurrency;
	
	public ExchangeRate(Country fromCurrency, Country toCurrency) {
		this.fromCurrency = fromCurrency;
		this.toCurrency = toCurrency;
	}
	
	public String amount(double amountToBeConverted) { 
		
		Map<Currency, Double> map = new HashMap<Currency, Double>();
		
		map.put(Currency.GBP, 1.0);
		map.put(Currency.EUR, 1.15);
		map.put(Currency.BGN, 2.24);
		map.put(Currency.USD, 1.35);
		map.put(Currency.CAD, 1.88);
		map.put(Currency.BHD, 0.51);
		map.put(Currency.ALL, 110.92);
		map.put(Currency.BDT, 163.70);
		map.put(Currency.BRL, 7.24);
		map.put(Currency.ARS, 1932.30);
		
		double fromCurrentCurrency = map.get(this.fromCurrency.getCurrency());
		double toCurrentCurrency = map.get(this.toCurrency.getCurrency());
		
		double convertToGbp = amountToBeConverted / fromCurrentCurrency;
		double fromGbpToCurrency = convertToGbp * toCurrentCurrency;
		
		DecimalFormat df = new DecimalFormat("#.00");
		StringBuilder sb = new StringBuilder();
	
		sb.append(df.format(fromGbpToCurrency));
		sb.append(" " + toCurrency.getCurrency());
		
		return sb.toString();
	}
}
