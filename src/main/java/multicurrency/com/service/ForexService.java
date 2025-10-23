package multicurrency.com.service;

import multicurrency.com.dto.BaseCurrencyResponse;

public interface ForexService {

	void insertBaseCurrencyResponse(String jsonString, String base);
	void insertBaseCurrencyResTable(BaseCurrencyResponse obj);
	void updateBaseCurrencyResTable(BaseCurrencyResponse obj);
	public BaseCurrencyResponse getBaseCurrencyResponse(String base);
}
