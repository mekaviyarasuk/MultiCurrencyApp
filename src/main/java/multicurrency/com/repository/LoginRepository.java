package multicurrency.com.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import multicurrency.com.DbConnection.MariaDBConnection;
import multicurrency.com.dto.Users;

@Repository
public class LoginRepository {

	@Autowired
	MariaDBConnection dbConnection;

	public List<Users> getLoginUsers() {
		List<Users> userList = new ArrayList<Users>();
		try {
			Connection conn = dbConnection.getDbConnection();
			Statement stmt = conn.createStatement();
			String sql = "SELECT username,password,role,User_Access FROM users"; // example query
			ResultSet rs = stmt.executeQuery(sql);
			Users obj = null;
			// Process results
			while (rs.next()) {

				String username = rs.getString("username");
				String password = rs.getString("password");
				String role = rs.getString("role");
				String userAccess = rs.getString("User_Access");
				obj = new Users();
				obj.setUsername(username);
				obj.setPassword(password);
				obj.setRole(role);
				obj.setUserAccess(userAccess);
				System.out.println("password: " + password + ", username: " + username);
				userList.add(obj);
			}

			rs.close();
			stmt.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return userList;
	}

	public Users getSingleLoginUser(String uname, String pass) {
		Users obj = null;
		try {
			Connection conn = dbConnection.getDbConnection();
			Statement stmt = conn.createStatement();
			String sql = "SELECT id,username,password,role,User_Access,email,country FROM users where username = '" + uname +"'";
					if(pass!= null && !pass.isEmpty()) {
					sql = sql+" and password = '" + pass + "'"; 
					}
					System.out.println("sql---->"+sql);
			ResultSet rs = stmt.executeQuery(sql);

			// Process results
			while (rs.next()) {
				int id =rs.getInt("Id");
				String username = rs.getString("username");
				String password = rs.getString("password");
				String role = rs.getString("role");
				String userAccess = rs.getString("User_Access");
				String email = rs.getString("email");
				String country = rs.getString("country");
				obj = new Users();
				obj.setId(id);
				obj.setEmail(email);
				obj.setUsername(username);
				obj.setPassword(password);
				obj.setRole(role);
				obj.setUserAccess(userAccess);
				obj.setCountry(country);
			}

			rs.close();
			stmt.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return obj;

	}

	public boolean insertNewUser(Users user) throws SQLException {
		Connection conn = dbConnection.getDbConnection();
		String sql = "INSERT INTO users(username, password, role, user_access, email, country) VALUES (?, ?, 'User', 'Y', ?, ?)";
		System.out.println("sql--->"+sql);
		PreparedStatement pstmt = conn.prepareStatement(sql);

		pstmt.setString(1, user.getUsername());
		pstmt.setString(2, user.getPassword());
		pstmt.setString(3, user.getEmail());
		pstmt.setString(4, user.getCountry());

		int rows = pstmt.executeUpdate();
	            System.out.println("rows--->"+rows);
	   return true;
	       
	}

	public Users getUserByUsername(Users user) {
		return null;
	}

}
