package multicurrency.com.forex.api;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import multicurrency.com.dto.BaseCurrencyResponse;
import multicurrency.com.dto.CountryCurrency;
import multicurrency.com.dto.ExchangeRateResponse;
import multicurrency.com.dto.Expense;
import multicurrency.com.entity.LiveForexRatesEntity;
import multicurrency.com.repository.ForexRespository;
import multicurrency.com.repository.JpaCountryFinder;
import multicurrency.com.repository.JpaLiveForexRatesRepository;
import multicurrency.com.service.ForexServiceImpl;
import multicurrency.com.util.PostConstructUtil;

@Component
public class ForexApiUtil {
	
	@Value("forex.url")
	String forexUrl;
	
	@Autowired
	JpaLiveForexRatesRepository jpaLiveForexRatesRepository;
	
	@Autowired
	JpaCountryFinder jpaCountryFinder;
	
	@Autowired
	PostConstructUtil postConstructUtil;
	
	@Autowired
	ForexRespository forexRespository;
	
	@Autowired
	ForexServiceImpl forexServiceImpl;
	
	private final ObjectMapper objectMapper = new ObjectMapper();
	
	public String getLiveExchangeRates(@RequestParam(defaultValue = "USD") String base) {
		System.out.println("Base currency: " + base);
		String apiUrl = "https://open.er-api.com/v6/latest/" + base;
		RestTemplate restTemplate = new RestTemplate();
		try {
			Map<?, ?> response = restTemplate.getForObject(apiUrl, Map.class);
			String jsonString = objectMapper.writeValueAsString(response);
			System.out.println("JSON String: " + jsonString);
			return jsonString;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "";
	}
		
	public void getLiveForextRatesBasedOnBaseCurrency(String baseCurrency) {
		System.out.println("forexUrl--->"+forexUrl);
	       System.out.println("Base currency: " + baseCurrency);
	        String apiUrl = "https://open.er-api.com/v6/latest/" + baseCurrency;
	        RestTemplate restTemplate = new RestTemplate();
	        try {
	        	 ExchangeRateResponse response = restTemplate.getForObject(apiUrl,ExchangeRateResponse.class);

	             System.out.println("Result: " + response.getResult());
	             System.out.println("Base Currency: " + response.getBase_code());
	             System.out.println("Time Last Updated (UTC): " + response.getTime_last_update_utc());
	             System.out.println("Number of rates fetched: " + response.getRates().size());
	             System.out.println("Rate for USD: " + response.getRates().get("USD"));
	             
	             saveLiveExchangeRates(baseCurrency,response.getRates());	       
	        } catch (Exception e) {
	           e.printStackTrace();
	        }
	}

	private void saveLiveExchangeRates(String baseCurrency, Map<String, Double> rates) {
		Date now = new Date();
		List<LiveForexRatesEntity> currencyRateList = new ArrayList<LiveForexRatesEntity>();
		Map<String, String> countryByCurrencyCode =	postConstructUtil.getCountryByCurrencyCode();
		
		if(countryByCurrencyCode == null || countryByCurrencyCode.isEmpty()) {
			countryByCurrencyCode =	postConstructUtil.getCountryByCurrencyCode();
		}
        // Iterate through each currency and its rate from the API response
        for (Map.Entry<String, Double> entry : rates.entrySet()) {
            String currencyCode = entry.getKey();
            Double rate = entry.getValue();

            // Create a new CurrencyRate entity
            LiveForexRatesEntity currencyRate = new LiveForexRatesEntity();
            currencyRate.setBaseCurrency(baseCurrency);
            currencyRate.setCurrencyCode(currencyCode);
            if("EUR".equals(currencyCode)) {
            	currencyRate.setCountry("European Union");
            }else {
            currencyRate.setCountry(countryByCurrencyCode.get(currencyCode));
            }
            currencyRate.setCurrencyRate(rate.intValue());
            currencyRate.setCreatedDate(now);
            currencyRate.setUpdatedDate(now);
            
            // Save the new entity to the database
            
            currencyRateList.add(currencyRate);
        }
        jpaLiveForexRatesRepository.deleteAll();
        jpaLiveForexRatesRepository.saveAll(currencyRateList);
	}

	public double convertExpenseAmountToBaseCurrency(Expense expenseObj, CountryCurrency currencyObj) {
		
		try {
			ExchangeRateResponse obj = null;
				BaseCurrencyResponse baseCurrencyRes = forexServiceImpl.getBaseCurrencyResponse(expenseObj.getCurrencyCode());
				
				if(baseCurrencyRes != null && baseCurrencyRes.getResponse() != null) {
					BaseCurrencyResponse baseCurrencyResBycurrentDate = forexServiceImpl.getCurrentDateBaseCurrencyResponse(expenseObj.getCurrencyCode());
					if(baseCurrencyResBycurrentDate == null) {
						String jsonResponse = getLiveExchangeRates(expenseObj.getCurrencyCode());
						BaseCurrencyResponse toUpdate = jsonStrinToBaseCurrencyResponse(jsonResponse);
						toUpdate.setId(baseCurrencyRes.getId());
						forexServiceImpl.updateBaseCurrencyResTable(toUpdate);
						obj = convertForexJsonStringToExchangeRateResponseObj(toUpdate.getResponse());
					}else {
						
						obj = convertForexJsonStringToExchangeRateResponseObj(baseCurrencyResBycurrentDate.getResponse());
					}
				}else {
				String jsonResponse = getLiveExchangeRates(expenseObj.getCurrencyCode());
				BaseCurrencyResponse toInsert = jsonStrinToBaseCurrencyResponse(jsonResponse);
				forexServiceImpl.insertBaseCurrencyResTable(toInsert);
				obj = convertForexJsonStringToExchangeRateResponseObj(toInsert.getResponse());
				}
				Map<String, Double> rates = getRatesMap(obj);
				Double currencyRateToday = rates.get(currencyObj.getCurrencyCode());
				System.out.println("currencyRateToday----->"+currencyRateToday);
				return expenseObj.getExpenseAmount()*currencyRateToday;
				
		} catch (JsonMappingException e) {
			e.printStackTrace();
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}
		
		return 1;
	}
private BaseCurrencyResponse jsonStrinToBaseCurrencyResponse(String jsonString ) throws JsonMappingException, JsonProcessingException{
	BaseCurrencyResponse baseCurrencyObj = new BaseCurrencyResponse();
	ExchangeRateResponse obj = objectMapper.readValue(jsonString, ExchangeRateResponse.class);
	System.out.println(obj.getBase_code()+"--"+obj.getResult());
	baseCurrencyObj.setBaseCurrency(obj.getBase_code());
	baseCurrencyObj.setStatus(obj.getResult());
	baseCurrencyObj.setRequest(obj.getBase_code());
	baseCurrencyObj.setResponse(jsonString);
	return baseCurrencyObj;
}
	private Map<String, Double> getRatesMap(ExchangeRateResponse obj) {
		return obj.getRates();
	}

	private ExchangeRateResponse convertForexJsonStringToExchangeRateResponseObj(String response) throws JsonMappingException, JsonProcessingException {
		ExchangeRateResponse obj = objectMapper.readValue(response, ExchangeRateResponse.class);
		return obj;
	}
	
	

}
