package multicurrency.com.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import multicurrency.com.DbConnection.MariaDBConnection;
import multicurrency.com.dto.Income;

@Repository
public class IncomeRepository {
	
	@Autowired
	MariaDBConnection dbConnection;
	public boolean insertIncome(Income incomeObj) {
		Connection conn = dbConnection.getDbConnection();
		try {
		String sql = "insert into income_details(user_id,income_amount,currency_code,income_date,description,"
				+ "income_frequency,CREATED_ON,Updated_ON) values ("
				+"?,?,?,NOW(),?,?,NOW(),NOW())";
		
		PreparedStatement ps = conn.prepareStatement(sql);
		ps.setInt(1, incomeObj.getUserId());
		ps.setDouble(2, incomeObj.getIncomeAmount());
		ps.setString(3, incomeObj.getCurrencyCode());

		ps.setString(4, incomeObj.getDescription());
		ps.setString(5, "Monthly");

		System.out.println("Insert into incomedetails table..!");
		int rows = ps.executeUpdate();
        System.out.println("rows--->"+rows);
        return true;
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
	
	

}
