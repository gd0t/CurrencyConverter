package CurrencyConverter;

import java.text.DecimalFormat;

public class ExchangeRateClassTest {
	
	public static void main(String[] args) {
		Country uk = new Country("", Currency.EUR);
		Country greece = new Country("", Currency.BGN);
		
		ExchangeRate er = new ExchangeRate(uk, greece);
		 
		System.out.println(er.amount(130));
	}
}
