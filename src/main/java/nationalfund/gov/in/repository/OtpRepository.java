package nationalfund.gov.in.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import nationalfund.gov.in.model.Otp;

@Repository
public interface OtpRepository extends JpaRepository<Otp, Long> {

	Otp findOtpByMobileNumber(String mobileNumber);

	

	

	
	
	
	

}
