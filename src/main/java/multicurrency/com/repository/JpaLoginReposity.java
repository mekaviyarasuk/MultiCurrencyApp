package multicurrency.com.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import jakarta.transaction.Transactional;
import multicurrency.com.entity.UsersEntity;


@Repository
public interface JpaLoginReposity extends JpaRepository<UsersEntity,Long>{

	 	@Modifying
	    @Transactional
	    @Query("UPDATE UsersEntity u SET u.password = :password WHERE u.id = :id")
	    int resetPasswordById(@Param("id") int id, @Param("password") String password);
}
