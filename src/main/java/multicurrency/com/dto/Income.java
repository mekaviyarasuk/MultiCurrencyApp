package multicurrency.com.dto;

import java.util.Date;

public class Income {

	public Income() {
	}
	
	private int id;
	private int userId;
	private String username;
	private double incomeAmount;
	private String currencyCode;
	private Date incomeDate;
	private String description;
	private String incomeFrequency;
	private Date createdOn;
	private Date updatedOn;
	
	private String actualCurrency;
	private double actualCurrencyIncome;
	

	public String getActualCurrency() {
		return actualCurrency;
	}

	public void setActualCurrency(String actualCurrency) {
		this.actualCurrency = actualCurrency;
	}

	public double getActualCurrencyIncome() {
		return actualCurrencyIncome;
	}

	public void setActualCurrencyIncome(double actualCurrencyIncome) {
		this.actualCurrencyIncome = actualCurrencyIncome;
	}

	@Override
	public String toString() {
		return "Income [id=" + id + ", userId=" + userId + ", incomeAmount=" + incomeAmount + ", currencyCode="
				+ currencyCode + ", incomeDate=" + incomeDate + ", description=" + description + ", incomeFrequency="
				+ incomeFrequency + ", createdOn=" + createdOn + ", updatedOn=" + updatedOn + "]";
	}

	public Income(int id, int userId, double incomeAmount, String currencyCode, Date incomeDate, String description,
			String incomeFrequency, Date createdOn, Date updatedOn) {
		super();
		this.id = id;
		this.userId = userId;
		this.incomeAmount = incomeAmount;
		this.currencyCode = currencyCode;
		this.incomeDate = incomeDate;
		this.description = description;
		this.incomeFrequency = incomeFrequency;
		this.createdOn = createdOn;
		this.updatedOn = updatedOn;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public double getIncomeAmount() {
		return incomeAmount;
	}

	public void setIncomeAmount(double incomeAmount) {
		this.incomeAmount = incomeAmount;
	}

	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	public Date getIncomeDate() {
		return incomeDate;
	}

	public void setIncomeDate(Date incomeDate) {
		this.incomeDate = incomeDate;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getIncomeFrequency() {
		return incomeFrequency;
	}

	public void setIncomeFrequency(String incomeFrequency) {
		this.incomeFrequency = incomeFrequency;
	}

	public Date getCreatedOn() {
		return createdOn;
	}

	public void setCreatedOn(Date createdOn) {
		this.createdOn = createdOn;
	}

	public Date getUpdatedOn() {
		return updatedOn;
	}

	public void setUpdatedOn(Date updatedOn) {
		this.updatedOn = updatedOn;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}



}
