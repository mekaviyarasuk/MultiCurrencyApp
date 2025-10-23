package multicurrency.com.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import multicurrency.com.entity.LiveForexRatesEntity;

@Repository
public interface JpaLiveForexRatesRepository extends JpaRepository<LiveForexRatesEntity, Integer> {

}
