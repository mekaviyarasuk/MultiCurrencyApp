package multicurrency.com.service;

import multicurrency.com.dto.Users;

public interface ForgetPasswordService {

	Users getUserByUsername(Users user);

	void resetPasswordById(Users user);

}
