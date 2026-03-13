package nationalfund.gov.in.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import nationalfund.gov.in.model.Otp;
import nationalfund.gov.in.repository.OtpRepository;
import nationalfund.gov.in.service.OtpService;

@Component
public class OtpServiceImpl implements OtpService{
	
	@Autowired
	private OtpRepository otpRepository;

	@Override
	public void saveOtp(Otp otpRecord) {
		otpRepository.save(otpRecord);	
	}

	@Override
	public Otp findOtpByMobileNumber(String mobileNo) {
		return otpRepository.findOtpByMobileNumber(mobileNo);
	}

}
