package multicurrency.com.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import multicurrency.com.DbConnection.MariaDBConnection;
import multicurrency.com.dto.Expense;

@Repository
public class ExpenseRepository {
	
	@Autowired
	MariaDBConnection dbConnection;

	public boolean insertExpense(Expense expenseObj) {
		Connection conn = dbConnection.getDbConnection();
		
		try {
			String sql = "insert into expense_details(user_id,category,expense_amount,currency_code,expense_date,description,"
					+ "spending_frequency,Frequency_Status,CREATED_ON,Updated_ON,spending_currency,spending_amount) values ("
					+"?,?,?,?,NOW(),?,?,?,NOW(),NOW(),?,?)";
			
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, expenseObj.getUserId());
			ps.setString(2, expenseObj.getCategory());
			ps.setDouble(3, expenseObj.getExpenseAmount());
			ps.setString(4, expenseObj.getCurrencyCode());
			ps.setString(5, expenseObj.getDescription());
			ps.setString(6, expenseObj.getExpenseFrequency());
			ps.setString(7, expenseObj.getFrequencyStatus());
			ps.setString(8, expenseObj.getSpendingCurrency());
			ps.setDouble(9, expenseObj.getSpedingAmount());
			int rows = ps.executeUpdate();
	        System.out.println("rows--->"+rows);
	        return true;
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return false;
	}

}
