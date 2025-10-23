package multicurrency.com.controllers;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import multicurrency.com.dto.CountryCurrency;
import multicurrency.com.dto.Expense;
import multicurrency.com.dto.Users;
import multicurrency.com.forex.api.ForexApiUtil;
import multicurrency.com.service.CountryCurrencyService;
import multicurrency.com.service.ExpenseService;
import multicurrency.com.service.LoginService;

@RestController
public class ExpenseController {
	
	@Autowired
	private LoginService loginService;
	
	@Autowired
	ExpenseService expenseService;
	
	@Autowired
	CountryCurrencyService countryCurrencyService;
	
	@Autowired
	ForexApiUtil forexApiUtil;

	@RequestMapping(value= "/insertexpense")
	public String insertExpenseDetails(@RequestBody Expense expenseObj) {
		System.out.println("UserName--->"+expenseObj.getUsername());
		System.out.println("currencyCode--->"+expenseObj.getCurrencyCode());
		System.out.println("Expense Amount--->"+expenseObj.getExpenseAmount());
		
		Users user = loginService.getSingleLoginUser(expenseObj.getUsername(), null);
		System.out.println("user id --->"+user.getId());
		expenseObj.setUserId(user.getId());
		expenseObj.setExpenseDate(new Date());
		expenseObj.setCreatedOn(new Date());
		expenseObj.setUpdatedOn(new Date());
		
		CountryCurrency currencyObj = countryCurrencyService.getCountryCurrency(user.getCountry());
		
		if(expenseObj.getCurrencyCode().equalsIgnoreCase(currencyObj.getCurrencyCode())) {
			 expenseService.insertExpense(expenseObj);
		}else {
			double convertAmountinBase = forexApiUtil.convertExpenseAmountToBaseCurrency(expenseObj,currencyObj);
			System.out.println("After covertAmount in Base currency--->"+convertAmountinBase);
			expenseObj.setSpedingAmount(expenseObj.getExpenseAmount());
			expenseObj.setSpendingCurrency(expenseObj.getCurrencyCode());
			expenseObj.setExpenseAmount(convertAmountinBase); 
			expenseObj.setCurrencyCode(currencyObj.getCurrencyCode());
			expenseService.insertExpense(expenseObj);
		}
		
		return "ok";
	}

}
