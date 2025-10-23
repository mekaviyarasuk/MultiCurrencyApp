package multicurrency.com.util;

import java.sql.Connection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import multicurrency.com.DbConnection.MariaDBConnection;
import multicurrency.com.entity.CurrencyCodeCountryEntity;
import multicurrency.com.repository.JpaCountryFinder;

@Component
public class PostConstructUtil {

	Map<String, String> countryByCurrencyCode = new HashMap<String, String>();

	@Autowired
	MariaDBConnection dbConnection;

	@Autowired
	JpaCountryFinder jpaCountryFinder;

	public Map<String, String> getCountryByCurrencyCode() {
		try {
			Connection con = dbConnection.getDbConnection();
			List<CurrencyCodeCountryEntity> objList = jpaCountryFinder.findAll();
			for (CurrencyCodeCountryEntity currencyCodeCountryEntity : objList) {
				countryByCurrencyCode.put(currencyCodeCountryEntity.getCurrencyCode(),
						currencyCodeCountryEntity.getCountry());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		for (Map.Entry<String, String> entries : countryByCurrencyCode.entrySet()) {
			System.out.println(entries.getKey() + "---" + entries.getValue());
		}
		return countryByCurrencyCode;
	}
}
