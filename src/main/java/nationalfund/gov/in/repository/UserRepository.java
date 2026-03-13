package nationalfund.gov.in.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import nationalfund.gov.in.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

	User findUserByEmail(String email);

	boolean existsByEmail(String email);

	User findByEmailIgnoreCase(String emailId);

	Object findByMobileNumber(String mobileNumber);

	User findUserByMobileNumber(String mobileNumber);
}
