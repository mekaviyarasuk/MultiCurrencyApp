package multicurrency.com.controllers;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import multicurrency.com.dto.Dashboard;
import multicurrency.com.dto.Users;
import multicurrency.com.service.DashboardService;
import multicurrency.com.service.LoginService;

@RestController
@CrossOrigin
public class DashboardController {
	
	@Autowired
	DashboardService dashboardService;
	
	@Autowired
	LoginService loginService;
	
	@RequestMapping(value="/dashboardValues", method = RequestMethod.POST)
	public List<Dashboard> fetchDashboardCardValues(@RequestBody Users user)
	{
		System.out.println("userid from ui---->"+user.getId());
		LocalDate currentDate = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM-yyyy", Locale.ENGLISH);
        String monthYear = currentDate.format(formatter);
        System.out.println("Format (MM-yyyy): " + monthYear); 
		
		/*
		 * Dashboard expenseObj =
		 * dashboardService.fetchCurrentMonthDashboardCardValues(monthYear);
		 * System.out.println(expenseObj.getTotalSpent());
		 * 
		 * Dashboard incomeObj=
		 * dashboardService.fetchCurrentMonthIncomeDetails(monthYear);
		 * System.out.println(incomeObj.getTotalIncome());
		 */
		
		List<Dashboard> dashboardObjList = dashboardService.fetchDashboardDetails(user.getId());
		
		if(dashboardObjList != null && !dashboardObjList.isEmpty()) {
			System.out.println("Current Month Details--->");
			System.out.println(dashboardObjList.get(0).getMonthYearToOrder()+" "+dashboardObjList.get(0).getMonthlyIncome()+" "
					+dashboardObjList.get(0).getMonthlyExpense()+" "+dashboardObjList.get(0).getRemainingAmount());
		}
		System.out.println("----------------------------------------------------------------");
		for (Dashboard dashboard : dashboardObjList) {
			System.out.println(dashboard.getMonthYearToOrder()+" "+dashboard.getMonthlyIncome()+" "
		+dashboard.getMonthlyExpense()+" "+dashboard.getRemainingAmount());
		}
		return dashboardObjList;
	}
}
