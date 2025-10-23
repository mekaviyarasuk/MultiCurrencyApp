package multicurrency.com.service;

import java.sql.SQLException;
import java.util.List;

import multicurrency.com.dto.Users;

public interface LoginService {

    List<Users> getLoginUsers();

    Users getSingleLoginUser(String uname,String pass);

	boolean insertNewUser(Users user) throws SQLException;

}
