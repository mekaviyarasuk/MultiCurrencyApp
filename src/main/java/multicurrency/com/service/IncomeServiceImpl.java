package multicurrency.com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import multicurrency.com.dto.Income;
import multicurrency.com.repository.IncomeRepository;

@Service
public class IncomeServiceImpl implements IncomeService{
	
	@Autowired
	IncomeRepository incomeRepository;

	@Override
	public boolean insertIncome(Income incomeObj) {
		return incomeRepository.insertIncome(incomeObj);
	}

}
