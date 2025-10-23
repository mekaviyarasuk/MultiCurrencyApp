package multicurrency.com.dto;

public class Profile {

	private String userName;
	private String countryCurrencyCode;
	public Profile() {
	}
	
	public Profile(String userName, String countryCurrencyCode) {
		this.userName = userName;
		this.countryCurrencyCode = countryCurrencyCode;
	}

	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getCountryCurrencyCode() {
		return countryCurrencyCode;
	}
	public void setCountryCurrencyCode(String countryCurrencyCode) {
		this.countryCurrencyCode = countryCurrencyCode;
	}

	
}
