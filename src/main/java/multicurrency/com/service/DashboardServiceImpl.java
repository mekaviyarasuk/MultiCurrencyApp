package multicurrency.com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import multicurrency.com.dto.Dashboard;
import multicurrency.com.repository.DashboardRepository;

@Service
public class DashboardServiceImpl implements DashboardService{

	
	@Autowired
	DashboardRepository dashboardRepository;
	
	
	@Override
	public Dashboard fetchCurrentMonthDashboardCardValues(String monthYear) {
		return dashboardRepository.fetchCurrentMonthDashboardCardValues(monthYear);
	}


	@Override
	public Dashboard fetchCurrentMonthIncomeDetails(String monthYear) {
		return dashboardRepository.fetchCurrentMonthIncomeDetails(monthYear);
	}


	@Override
	public List<Dashboard> fetchDashboardDetails(int userId) {
		return dashboardRepository.fetchDashboardDetails(userId);
	}

}
