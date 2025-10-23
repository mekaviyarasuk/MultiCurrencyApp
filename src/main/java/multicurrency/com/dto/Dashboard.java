package multicurrency.com.dto;

import java.util.ArrayList;

public class Dashboard {
	
	
	private String username;
	private String userBaseCurrency;
	private Double monthlyIncome;
	private Double monthlyExpense;
	private Double remainingAmount;
	private String monthYearToOrder;
	private String monthYear;
	private Double totalSpent;
	private Double totalIncome;
	private int noOfIncome;
	private int noOfSpending;
	
	
	private ArrayList<ChartData> chartDataList = new ArrayList<ChartData>();

	public String getMonthYearToOrder() {
		return monthYearToOrder;
	}

	public void setMonthYearToOrder(String monthYearToOrder) {
		this.monthYearToOrder = monthYearToOrder;
	}

	public String getMonthYear() {
		return monthYear;
	}

	public void setMonthYear(String monthYear) {
		this.monthYear = monthYear;
	}

	public Double getTotalSpent() {
		return totalSpent;
	}

	public void setTotalSpent(Double totalSpent) {
		this.totalSpent = totalSpent;
	}

	public int getNoOfSpending() {
		return noOfSpending;
	}

	public void setNoOfSpending(int noOfSpending) {
		this.noOfSpending = noOfSpending;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public Double getMonthlyIncome() {
		return monthlyIncome;
	}

	public void setMonthlyIncome(Double monthlyIncome) {
		this.monthlyIncome = monthlyIncome;
	}

	public Double getMonthlyExpense() {
		return monthlyExpense;
	}

	public void setMonthlyExpense(Double monthlyExpense) {
		this.monthlyExpense = monthlyExpense;
	}

	public Double getRemainingAmount() {
		return remainingAmount;
	}

	public void setRemainingAmount(Double remainingAmount) {
		this.remainingAmount = remainingAmount;
	}

	public ArrayList<ChartData> getChartDataList() {
		return chartDataList;
	}

	public void setChartDataList(ArrayList<ChartData> chartDataList) {
		this.chartDataList = chartDataList;
	}

	public String getUserBaseCurrency() {
		return userBaseCurrency;
	}

	public void setUserBaseCurrency(String userBaseCurrency) {
		this.userBaseCurrency = userBaseCurrency;
	}

	public Double getTotalIncome() {
		return totalIncome;
	}

	public void setTotalIncome(Double totalIncome) {
		this.totalIncome = totalIncome;
	}

	public int getNoOfIncome() {
		return noOfIncome;
	}

	public void setNoOfIncome(int noOfIncome) {
		this.noOfIncome = noOfIncome;
	}

}
