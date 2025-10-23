package multicurrency.com.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

@Entity
@Table(name = "ms_currency_code_country")
public class CurrencyCodeCountryEntity {

    @Id
    @Column(name = "CURRENCY_CODE", length = 5, nullable = false)
    private String currencyCode;

    @Column(name = "COUNTRY", length = 100)
    private String country;

    // Default constructor
    public CurrencyCodeCountryEntity() {}

    // Getters and setters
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
}
