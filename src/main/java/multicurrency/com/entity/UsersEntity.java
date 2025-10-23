package multicurrency.com.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class UsersEntity {
    
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)	
    private int id;
    private String username;
    private String password;
    private String email;
    private String role;
    private String userAccess;
    
    public UsersEntity(int id, String username, String password, String email, String role, String userAccess) {
		super();
		this.id = id;
		this.username = username;
		this.password = password;
		this.email = email;
		this.role = role;
		this.userAccess = userAccess;
	}

	public UsersEntity() {
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public String getRole() {
        return role;
    }
    public void setRole(String role) {
        this.role = role;
    }
    public String isUserAccess() {
        return userAccess;
    }
    public void setUserAccess(String userAccess) {
        this.userAccess = userAccess;
    }

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

    
}
