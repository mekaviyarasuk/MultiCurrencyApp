package multicurrency.com.controllers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import multicurrency.com.dto.Users;
import multicurrency.com.repository.JpaLoginReposity;
import multicurrency.com.service.ForgetPasswordService;
import multicurrency.com.service.LoginService;

@RestController
public class ForgetPasswordController {
	
	@Autowired
	ForgetPasswordService forgetPasswordService;
	
	@Autowired
	LoginService loginService;
	
	@Autowired
	JpaLoginReposity jpaLoginRepository;
	
	@RequestMapping(value = "/forgetpassword", method = RequestMethod.POST)
	private Map<String, Object> resetPassword(@RequestBody Users user) {
		Map<String, Object> response = new HashMap<>();
		try {
			
			//Users userDbObj = forgetPasswordService.getUserByUsername(user);	
			if(user != null) {
				String uname = user.getUsername();
				Users userDbObj = loginService.getSingleLoginUser(uname, "");
				
				if(userDbObj != null) {
					
					System.out.println("userid-->"+userDbObj.getId());
					System.out.println("username-->"+userDbObj.getUsername());
					System.out.println("Old password-->"+userDbObj.getPassword());
					System.out.println("email-->"+userDbObj.getEmail());
					userDbObj.setPassword(user.getPassword());
					forgetPasswordService.resetPasswordById(userDbObj);
					//jpaLoginRepository.resetPasswordById(userDbObj.getId(), userDbObj.getPassword());
					
					response.put("success", true);
		            response.put("message", "Password updated Succussfully!");
					
				}else {
					response.put("success", false);
		            response.put("message", "Invalid username!");
				}
				
			}
			
		}catch(Exception e) {
			e.printStackTrace();
			response.put("success", false);
            response.put("message", "Internal Server Error!");
		}
		
		return response;

	}

}
