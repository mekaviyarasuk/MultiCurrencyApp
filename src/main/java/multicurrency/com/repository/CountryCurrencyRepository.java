package multicurrency.com.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import multicurrency.com.DbConnection.MariaDBConnection;
import multicurrency.com.dto.BaseCurrencyResponse;
import multicurrency.com.dto.CountryCurrency;

@Repository
public class CountryCurrencyRepository {

	@Autowired
	MariaDBConnection dbConnection;
	
	public CountryCurrency getCountryCurrency(String country) {
		CountryCurrency obj = new CountryCurrency();
		try {
			Connection conn = dbConnection.getDbConnection();
			String sql = "select CURRENCY_CODE,country from ms_currency_code_country where country = ?";
			System.out.println("sql--->"+sql);
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, country);
			ResultSet rs = ps.executeQuery();
			
			while (rs.next()) {
				obj.setCountry(rs.getString("country"));
				obj.setCurrencyCode(rs.getString("CURRENCY_CODE"));
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		System.out.println(obj.getCountry());
		return obj;
	}
	
}
