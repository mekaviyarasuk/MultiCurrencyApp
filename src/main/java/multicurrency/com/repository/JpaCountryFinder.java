package multicurrency.com.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import multicurrency.com.entity.CurrencyCodeCountryEntity;

public interface JpaCountryFinder extends JpaRepository<CurrencyCodeCountryEntity, String>{

}
