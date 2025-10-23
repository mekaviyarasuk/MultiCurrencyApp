package multicurrency.com.service;

import java.util.List;

import multicurrency.com.dto.Dashboard;

public interface DashboardService {

	Dashboard fetchCurrentMonthDashboardCardValues(String monthYear);

	Dashboard fetchCurrentMonthIncomeDetails(String monthYear);

	List<Dashboard> fetchDashboardDetails(int userId);

}
