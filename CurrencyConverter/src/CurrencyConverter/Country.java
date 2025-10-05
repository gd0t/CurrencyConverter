package CurrencyConverter;

public class Country {
	private String name;
	private Currency currency;
	
	public Country(String name, Currency currency) {
		super();
		this.name = name;
		this.currency = currency;
	}
	
	public Currency getCurrency() {
		return this.currency;
	}
}
