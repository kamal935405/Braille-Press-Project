package nationalfund.gov.in.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import nationalfund.gov.in.model.ConfirmationToken;

@Repository
public interface ConfirmationTokenRepository  extends JpaRepository<ConfirmationToken, Long> {

	 ConfirmationToken findByConfirmationToken(String confirmationToken);
	
}
