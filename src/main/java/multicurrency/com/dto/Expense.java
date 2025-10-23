package multicurrency.com.dto;

import java.util.Date;

public class Expense {

	public Expense() {
	}
	private int id;
	private int userId;
	private String username;
	private double expenseAmount;
	private String category;
	private String currencyCode;
	private Date expenseDate;
	private String description;
	private String expenseFrequency;
	private String frequencyStatus;
	private Date createdOn;
	private Date updatedOn;
	private String spendingCurrency;
	private double spedingAmount;
	
	public String getSpendingCurrency() {
		return spendingCurrency;
	}
	public void setSpendingCurrency(String spendingCurrency) {
		this.spendingCurrency = spendingCurrency;
	}
	public double getSpedingAmount() {
		return spedingAmount;
	}
	public void setSpedingAmount(double spedingAmount) {
		this.spedingAmount = spedingAmount;
	}
	public Expense(int id, int userId, double expenseAmount, String category, String currencyCode, Date expenseDate,
			String description, String expenseFrequency, String frequencyStatus, Date createdOn, Date updatedOn) {
		super();
		this.id = id;
		this.userId = userId;
		this.expenseAmount = expenseAmount;
		this.category = category;
		this.currencyCode = currencyCode;
		this.expenseDate = expenseDate;
		this.description = description;
		this.expenseFrequency = expenseFrequency;
		this.frequencyStatus = frequencyStatus;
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
	public double getExpenseAmount() {
		return expenseAmount;
	}
	public void setExpenseAmount(double expenseAmount) {
		this.expenseAmount = expenseAmount;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getCurrencyCode() {
		return currencyCode;
	}
	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}
	public Date getExpenseDate() {
		return expenseDate;
	}
	public void setExpenseDate(Date expenseDate) {
		this.expenseDate = expenseDate;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getExpenseFrequency() {
		return expenseFrequency;
	}
	public void setExpenseFrequency(String expenseFrequency) {
		this.expenseFrequency = expenseFrequency;
	}
	public String getFrequencyStatus() {
		return frequencyStatus;
	}
	public void setFrequencyStatus(String frequencyStatus) {
		this.frequencyStatus = frequencyStatus;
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
	@Override
	public String toString() {
		return "Expense [id=" + id + ", userId=" + userId + ", expenseAmount=" + expenseAmount + ", category="
				+ category + ", currencyCode=" + currencyCode + ", expenseDate=" + expenseDate + ", description="
				+ description + ", expenseFrequency=" + expenseFrequency + ", frequencyStatus=" + frequencyStatus
				+ ", createdOn=" + createdOn + ", updatedOn=" + updatedOn + "]";
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	
	
}
