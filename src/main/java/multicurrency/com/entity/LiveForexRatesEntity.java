package multicurrency.com.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.Date;

@Entity
@Table(name = "Live_Forex_Rates") // Assumes your table is named this.
public class LiveForexRatesEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "currency_code", length = 10)
    private String currencyCode;

    @Column(name = "country", length = 30)
    private String country;

    @Column(name = "base_currency", length = 10)
    private String baseCurrency;

    @Column(name = "currency_rate")
    private Integer currencyRate;

    @Column(name = "created_date")
    private Date createdDate;

    @Column(name = "updated_date")
    private Date updatedDate;

    public LiveForexRatesEntity() {}
    

	public LiveForexRatesEntity(Integer id, String currencyCode, String country, String baseCurrency, Integer currencyRate,
			Date createdDate, Date updatedDate) {
		super();
		this.id = id;
		this.currencyCode = currencyCode;
		this.country = country;
		this.baseCurrency = baseCurrency;
		this.currencyRate = currencyRate;
		this.createdDate = createdDate;
		this.updatedDate = updatedDate;
	}


	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getBaseCurrency() {
		return baseCurrency;
	}

	public void setBaseCurrency(String baseCurrency) {
		this.baseCurrency = baseCurrency;
	}

	public Integer getCurrencyRate() {
		return currencyRate;
	}

	public void setCurrencyRate(Integer currencyRate) {
		this.currencyRate = currencyRate;
	}

	public Date getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	public Date getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}


}

