package multicurrency.com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import multicurrency.com.dto.BaseCurrencyResponse;
import multicurrency.com.dto.ExchangeRateResponse;
import multicurrency.com.repository.ForexRespository;

@Service
public class ForexServiceImpl implements ForexService{
	
	@Autowired
	ForexRespository forexRepository;
	private final ObjectMapper objectMapper = new ObjectMapper();

	@Override
	public void insertBaseCurrencyResponse(String jsonString,String base) {
		
		try {
			BaseCurrencyResponse baseCurrencyObj = new BaseCurrencyResponse();
			ExchangeRateResponse obj = objectMapper.readValue(jsonString, ExchangeRateResponse.class);
			System.out.println(obj.getBase_code()+"--"+obj.getResult());
			baseCurrencyObj.setBaseCurrency(base);
			baseCurrencyObj.setStatus(obj.getResult());
			baseCurrencyObj.setRequest(base);
			baseCurrencyObj.setResponse(jsonString);
			
			BaseCurrencyResponse baseObj = forexRepository.getBaseCurrencyObj(base);
			System.out.println(baseObj != null && baseObj.getBaseCurrency() != null? "Not null":"null");
			System.out.println("baseObj.getResponse--->"+baseObj.getResponse());
			if(baseObj.getBaseCurrency() == null) {
			forexRepository.insertBaseCurrencyResponse(baseCurrencyObj);
			}else {
				forexRepository.updateBaseCurrencyResponse(baseCurrencyObj);
			}
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}
		
	}
	
	@Override
	public void insertBaseCurrencyResTable(BaseCurrencyResponse baseCurrencyObj) {
		
		forexRepository.insertBaseCurrencyResponse(baseCurrencyObj);
		
	}
	
	@Override
	public void updateBaseCurrencyResTable(BaseCurrencyResponse baseCurrencyObj) {
		
		forexRepository.updateBaseCurrencyResponse(baseCurrencyObj);
		
	}

	@Override
	public BaseCurrencyResponse getBaseCurrencyResponse(String base) {
		return forexRepository.getBaseCurrencyObj(base);
		
	}

	public BaseCurrencyResponse getCurrentDateBaseCurrencyResponse(String currencyCode) {
		return forexRepository.getCurrentDateBaseCurrencyObj(currencyCode);
	}
	
	

}
