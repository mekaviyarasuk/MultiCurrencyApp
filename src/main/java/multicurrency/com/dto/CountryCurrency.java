package multicurrency.com.dto;

public class CountryCurrency {

	public CountryCurrency() {
	}
    private String currencyCode;

    private String country;

	public CountryCurrency(String currencyCode, String country) {
		super();
		this.currencyCode = currencyCode;
		this.country = country;
	}

	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}
    
    
}
