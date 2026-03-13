package nationalfund.gov.in.service;

import org.springframework.stereotype.Service;

import nationalfund.gov.in.model.Otp;

@Service
public interface OtpService {

	void saveOtp(Otp otpRecord);

	Otp findOtpByMobileNumber(String mobileNo);

}
