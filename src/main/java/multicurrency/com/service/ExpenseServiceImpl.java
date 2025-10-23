package multicurrency.com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import multicurrency.com.dto.Expense;
import multicurrency.com.repository.ExpenseRepository;

@Service
public class ExpenseServiceImpl implements ExpenseService{
	
	@Autowired
	ExpenseRepository expenseRepository;
	
	@Override
	public boolean insertExpense(Expense expenseObj) {
		return expenseRepository.insertExpense(expenseObj);
	}

}
