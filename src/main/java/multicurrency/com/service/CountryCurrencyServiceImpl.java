package multicurrency.com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import multicurrency.com.dto.CountryCurrency;
import multicurrency.com.repository.CountryCurrencyRepository;

@Service
public class CountryCurrencyServiceImpl implements CountryCurrencyService{

	@Autowired
	CountryCurrencyRepository countryCurrencyRepository;

	@Override
	public CountryCurrency getCountryCurrency(String country) {
		return countryCurrencyRepository.getCountryCurrency(country);
	}
	
	
}
