package multicurrency.com.service;

import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import multicurrency.com.dto.Users;
import multicurrency.com.repository.LoginRepository;

@Service
public class LoginServiceImpl implements LoginService{

    @Autowired
    LoginRepository loginRepository;
    @Override
    public List<Users> getLoginUsers() {

        List<Users> userList = loginRepository.getLoginUsers();
        return userList;
       // throw new UnsupportedOperationException("Unimplemented method 'getLoginUsers'");
    }
    @Override
    public Users getSingleLoginUser(String uname,String pass) {
     Users user = loginRepository.getSingleLoginUser(uname,pass);
        return user;
    }
	@Override
	public boolean insertNewUser(Users user) throws SQLException {
		boolean status = loginRepository.insertNewUser(user);
		System.out.println("insertNewUser--->"+status);
		return status;
	}
    
}
