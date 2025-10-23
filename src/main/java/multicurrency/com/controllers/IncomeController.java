package multicurrency.com.controllers;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import multicurrency.com.dto.Income;
import multicurrency.com.dto.Users;
import multicurrency.com.service.IncomeService;
import multicurrency.com.service.LoginService;

@RestController
public class IncomeController {
	
	@Autowired
	private IncomeService incomeService;
	
	@Autowired
	private LoginService loginService;
	
	@RequestMapping(value= "/insertincome")
	public String insertIncomeDetails(@RequestBody Income incomeObj) {
		System.out.println("UserName--->"+incomeObj.getUsername());
		System.out.println("currencyCode--->"+incomeObj.getCurrencyCode());
		System.out.println("Income--->"+incomeObj.getIncomeAmount());
		
		Users user = loginService.getSingleLoginUser(incomeObj.getUsername(), null);
		System.out.println("user id --->"+user.getId());
		incomeObj.setUserId(user.getId());
		incomeObj.setIncomeDate(new Date());
		incomeObj.setCreatedOn(new Date());
		incomeObj.setUpdatedOn(new Date());
		boolean result = incomeService.insertIncome(incomeObj);
		
		return "ok";
	}

}
