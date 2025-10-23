package multicurrency.com.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import multicurrency.com.DbConnection.MariaDBConnection;
import multicurrency.com.dto.Dashboard;

@Repository
public class ProfileRepository {

	@Autowired
	MariaDBConnection dbConnection;
	
	public Dashboard fetchCurrentMonthDashboardCardValues(String monthYear) {
	    Dashboard dashboard = null;
	    String sql = "SELECT monthYearToOrder, monthYear, totalSpent, noOfSpending FROM ( "
	            + "SELECT DATE_FORMAT(expense_date, '%m-%Y') AS monthYearToOrder, "
	            + "DATE_FORMAT(expense_date, '%b %Y') AS monthYear, "
	            + "SUM(expense_amount) AS totalSpent, "
	            + "COUNT(id) AS noOfSpending "
	            + "FROM expense_details "
	            + "GROUP BY monthYearToOrder, monthYear "
	            + "ORDER BY monthYearToOrder DESC "
	            + ") x WHERE x.monthYearToOrder = ?";
	    System.out.println(sql);
	    try (Connection conn = dbConnection.getDbConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {

	        ps.setString(1, monthYear);
	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) {
	                dashboard = new Dashboard();
	                dashboard.setMonthYearToOrder(rs.getString("monthYearToOrder"));
	                dashboard.setMonthYear(rs.getString("monthYear"));
	                dashboard.setTotalSpent(rs.getDouble("totalSpent"));
	                dashboard.setNoOfSpending(rs.getInt("noOfSpending"));
	            }
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return dashboard;
	}
}
