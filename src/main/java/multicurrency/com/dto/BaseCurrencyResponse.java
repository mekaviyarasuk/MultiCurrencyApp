package multicurrency.com.dto;

import java.util.Date;

public class BaseCurrencyResponse {

	public BaseCurrencyResponse() {
	}
	
	private int id;
	private String baseCurrency;
	private String status;
	private String request;
	private String response;
	private Date createdOn;
	private Date updatedOn;
	public BaseCurrencyResponse(int id, String baseCurrency, String status, String request, String response,
			Date createdOn, Date updatedOn) {
		this.id = id;
		this.baseCurrency = baseCurrency;
		this.status = status;
		this.request = request;
		this.response = response;
		this.createdOn = createdOn;
		this.updatedOn = updatedOn;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getBaseCurrency() {
		return baseCurrency;
	}
	public void setBaseCurrency(String baseCurrency) {
		this.baseCurrency = baseCurrency;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getRequest() {
		return request;
	}
	public void setRequest(String request) {
		this.request = request;
	}
	public String getResponse() {
		return response;
	}
	public void setResponse(String response) {
		this.response = response;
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
	
	
	
}
