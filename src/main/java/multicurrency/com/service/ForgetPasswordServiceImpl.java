package multicurrency.com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import multicurrency.com.dto.Users;
import multicurrency.com.entity.UsersEntity;
import multicurrency.com.repository.JpaLoginReposity;
import multicurrency.com.repository.LoginRepository;

@Service
public class ForgetPasswordServiceImpl implements ForgetPasswordService{
	
	@Autowired
	JpaLoginReposity jpaLoginRepository;
	
	@Autowired
	LoginRepository loginRepository;

	@Override
	public Users getUserByUsername(Users user) {
		return loginRepository.getUserByUsername(user);
	}

	@Override
	public void resetPasswordById(Users user) {
		UsersEntity userEntity = new UsersEntity();
		System.out.println(user.toString());
		userEntity.setId(user.getId());
		userEntity.setPassword(user.getPassword());
		userEntity.setEmail(user.getEmail());
		userEntity.setRole(user.getRole());
		userEntity.setUserAccess(user.getUserAccess());
		userEntity.setUsername(user.getUsername());
		jpaLoginRepository.save(userEntity);

		//int value = jpaLoginRepository.resetPasswordById(user.getId(), user.getPassword());
		//System.out.println("value-->"+value);
		
	}
	
	
	

}
