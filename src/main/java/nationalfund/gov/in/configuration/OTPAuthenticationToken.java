package nationalfund.gov.in.configuration;
import java.util.Collection;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;

public class OTPAuthenticationToken extends UsernamePasswordAuthenticationToken {
	
	
	private final String otp;

    /**
     * Constructor for initializing the OTPAuthenticationToken.
     * @param mobileNumber The mobile number as the principal.
     * @param otp The one-time password.
     */
    public OTPAuthenticationToken(String mobileNumber, String otp) {
        super(mobileNumber, null);
        this.otp = otp;
    }

    /**
     * Constructor for initializing an authenticated OTPAuthenticationToken.
     * @param mobileNumber The mobile number as the principal.
     * @param otp The one-time password.
     * @param authorities The authorities granted to the user.
     */
    public OTPAuthenticationToken(String mobileNumber, String otp, Collection<? extends GrantedAuthority> authorities) {
        super(mobileNumber, null, authorities);
        this.otp = otp;
    }

    /**
     * Gets the OTP associated with this token.
     * @return The OTP.
     */
    public String getOtp() {
        return otp;
    }

}
