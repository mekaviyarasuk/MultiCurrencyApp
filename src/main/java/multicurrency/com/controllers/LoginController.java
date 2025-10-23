package multicurrency.com.controllers;

import org.springframework.web.bind.annotation.RestController;

import multicurrency.com.dto.*;
import multicurrency.com.service.LoginService;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@RestController
@CrossOrigin
public class LoginController {

    @Autowired
    LoginService loginService;

    @RequestMapping(value = "/credentials", method = RequestMethod.GET)
    public List<Users> getLoginUsers() {

        List<Users> users = loginService.getLoginUsers();
        return users;
    }

    @RequestMapping(value = "/login", method = RequestMethod.POST)
    public Map<String, Object> getLogin(@RequestBody Users user) {
    	System.out.println("user.getScreen()------>"+user.getScreen());
        Users userObj = loginService.getSingleLoginUser(user.getUsername(), user.getPassword());
        Map<String, Object> response = new HashMap<>();
        if("Login".equals(user.getScreen())) {
        if (userObj != null) {
        	//System.out.println("userObj != null...");
            response.put("id", userObj.getId());
            response.put("email", userObj.getEmail());
            response.put("userAccess", userObj.getUserAccess());
            response.put("success", true);
            response.put("username", userObj.getUsername());
            response.put("role", userObj.getRole());
        } else {
            response.put("success", false);
            response.put("message", "Invalid username or password");
        }
        }else if("Sign Up".equals(user.getScreen())) {
        	System.out.println(user.getUsername());
        	System.out.println(user.getPassword());
        	System.out.println(user.getEmail());
        	System.out.println(user.getCountry());
        	System.out.println(user.getScreen());
        	boolean status = false;
			try {
				status = loginService.insertNewUser(user);
				if(status) {
					System.out.println("status--->"+status+"--user id-->"+user.getId());
		        	 response.put("success", true);
		        	 response.put("screen", "Sign Up");
		             response.put("message", "User SignUp Completed Successfully!");
				}else {
					System.out.println("status--->"+status+"--user id-->"+user.getId());
		        	 response.put("success", false);
		        	 response.put("screen", "Sign Up");
		             response.put("message", "User SignUp have issues!");
				}
			} catch (SQLException e) {
				user.setUserMessage("Please use different username!");
	        	 response.put("success", false);
	        	 response.put("screen", "Sign Up");
	             response.put("message", "Please use different username!");
				e.printStackTrace();
			}
        	
        }else {
        	response.put("success", false);
            response.put("message", "Network Error! Try again!");
        }
        return response;
    }
    
    
}
