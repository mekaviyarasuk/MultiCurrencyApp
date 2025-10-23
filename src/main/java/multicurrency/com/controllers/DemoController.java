package multicurrency.com.controllers;


import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import multicurrency.com.entity.CurrencyCodeCountryEntity;
import multicurrency.com.entity.UsersEntity;
import multicurrency.com.repository.JpaCountryFinder;
import multicurrency.com.repository.JpaLoginReposity;


@RestController
@CrossOrigin
public class DemoController {
    @Autowired
    JpaLoginReposity jpaLoginReposity;
    
    @Autowired
    JpaCountryFinder jpaCountryFinder;
	
    @RequestMapping(value="/temp", method=RequestMethod.GET)
    public String requestMethodName() {
    	
    	List<UsersEntity> userList = jpaLoginReposity.findAll();
    	for (UsersEntity users : userList) {
			System.out.println(users.getId()+"--"+users.getUsername());
		}
        return "Spring boot is working...! ";
    }
    
    @RequestMapping(value="/countriescurrency", method=RequestMethod.GET)
    public List<CurrencyCodeCountryEntity> countryCurrency() {
    	List<CurrencyCodeCountryEntity> currencyCodeCountryEntityList = jpaCountryFinder.findAll();
    	List<CurrencyCodeCountryEntity> finalList = new ArrayList<CurrencyCodeCountryEntity>();
    	for (CurrencyCodeCountryEntity cc : currencyCodeCountryEntityList) {
    		if(!"EUR".equals(cc.getCurrencyCode())) {
    			finalList.add(cc);
    		}
		}
    	
  
        return finalList;
    }
    
    
    
}
