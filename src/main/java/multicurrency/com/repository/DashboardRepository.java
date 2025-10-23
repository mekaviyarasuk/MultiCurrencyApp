package multicurrency.com.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import multicurrency.com.DbConnection.MariaDBConnection;
import multicurrency.com.dto.Dashboard;

@Repository
public class DashboardRepository {
	
	@Autowired
	MariaDBConnection dbConnection;
	
	public List<Dashboard> fetchDashboardDetails(int userId) {
	    List<Dashboard> dashboardList = new ArrayList<>();

	    String sql = 
	    	    "SELECT * FROM (" +
	    	    "  SELECT  " +
	    	    "    COALESCE(i.month_year, e.month_year) AS month_year, " +
	    	    "    COALESCE(i.monthYearNumeric, e.monthYearNumeric) AS monthYearNumeric, " +
	    	    "    COALESCE(total_income, 0) AS total_income, " +
	    	    "    COALESCE(total_expense, 0) AS total_expense, " +
	    	    "    COALESCE(total_income, 0) - COALESCE(total_expense, 0) AS net_savings " +
	    	    "  FROM " +
	    	    "    (SELECT DATE_FORMAT(income_date, '%b-%Y') AS month_year, " +
	    	    "            DATE_FORMAT(income_date, '%m-%Y') AS monthYearNumeric, " +
	    	    "            SUM(income_amount) AS total_income " +
	    	    "     FROM income_details " +
	    	    "     WHERE user_id = ? " +
	    	    "     GROUP BY month_year, monthYearNumeric) i " +
	    	    "  LEFT JOIN " +
	    	    "    (SELECT DATE_FORMAT(expense_date, '%b-%Y') AS month_year, " +
	    	    "            DATE_FORMAT(expense_date, '%m-%Y') AS monthYearNumeric, " +
	    	    "            SUM(expense_amount) AS total_expense " +
	    	    "     FROM expense_details " +
	    	    "     WHERE user_id = ? " +
	    	    "     GROUP BY month_year, monthYearNumeric) e " +
	    	    "  ON i.month_year = e.month_year " +

	    	    "  UNION " +

	    	    "  SELECT  " +
	    	    "    COALESCE(i.month_year, e.month_year) AS month_year, " +
	    	    "    COALESCE(i.monthYearNumeric, e.monthYearNumeric) AS monthYearNumeric, " +
	    	    "    COALESCE(total_income, 0) AS total_income, " +
	    	    "    COALESCE(total_expense, 0) AS total_expense, " +
	    	    "    COALESCE(total_income, 0) - COALESCE(total_expense, 0) AS net_savings " +
	    	    "  FROM " +
	    	    "    (SELECT DATE_FORMAT(income_date, '%b-%Y') AS month_year, " +
	    	    "            DATE_FORMAT(income_date, '%m-%Y') AS monthYearNumeric, " +
	    	    "            SUM(income_amount) AS total_income " +
	    	    "     FROM income_details " +
	    	    "     WHERE user_id = ? " +
	    	    "     GROUP BY month_year, monthYearNumeric) i " +
	    	    "  RIGHT JOIN " +
	    	    "    (SELECT DATE_FORMAT(expense_date, '%b-%Y') AS month_year, " +
	    	    "            DATE_FORMAT(expense_date, '%m-%Y') AS monthYearNumeric, " +
	    	    "            SUM(expense_amount) AS total_expense " +
	    	    "     FROM expense_details " +
	    	    "     WHERE user_id = ? " +
	    	    "     GROUP BY month_year, monthYearNumeric) e " +
	    	    "  ON i.month_year = e.month_year " +
	    	    ") AS combined " + 
	    	    "ORDER BY STR_TO_DATE(combined.monthYearNumeric, '%m-%Y') DESC";

	    System.out.println("Executing SQL: " + sql);

	    try (Connection conn = dbConnection.getDbConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {

	        ps.setInt(1, userId);
	        ps.setInt(2, userId);
	        ps.setInt(3, userId);
	        ps.setInt(4, userId);

	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                Dashboard dashboard = new Dashboard();
	                dashboard.setMonthYearToOrder(rs.getString("monthYearNumeric"));
	                dashboard.setMonthYear(rs.getString("month_year"));
	                dashboard.setMonthlyIncome(rs.getDouble("total_income"));
	                dashboard.setMonthlyExpense(rs.getDouble("total_expense"));
	                dashboard.setRemainingAmount(rs.getDouble("net_savings"));
	                dashboardList.add(dashboard);
	            }
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return dashboardList;
	}

	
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
	
	public Dashboard fetchCurrentMonthIncomeDetails(String monthYear) {
	    Dashboard dashboard = null;
	    String sql = "  SELECT monthYearToOrder,monthYear,totalIncome,noOfIncome FROM ( "
	    		+ "SELECT "
	    		+ "	 DATE_FORMAT(income_date, '%m-%Y') AS monthYearToOrder, "
	    		+ "DATE_FORMAT(income_date, '%b %Y') AS monthYear, "
	    		+ "SUM(income_amount) AS totalIncome, "
	    		+ "COUNT(id) AS noOfIncome "
	    		+ "FROM "
	    		+ "income_details  "
	    		+ "GROUP BY "
	    		+ "monthYear "
	    		+ "ORDER BY "
	    		+ "monthYearToOrder DESC) x WHERE x.monthYearToOrder = ?";
	    System.out.println(sql);
	    try (Connection conn = dbConnection.getDbConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {

	        ps.setString(1, monthYear);
	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) {
	                dashboard = new Dashboard();
	                dashboard.setMonthYearToOrder(rs.getString("monthYearToOrder"));
	                dashboard.setMonthYear(rs.getString("monthYear"));
	                dashboard.setTotalIncome(rs.getDouble("totalIncome"));
	                dashboard.setNoOfIncome(rs.getInt("noOfIncome"));
	            }
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return dashboard;
	}



}
