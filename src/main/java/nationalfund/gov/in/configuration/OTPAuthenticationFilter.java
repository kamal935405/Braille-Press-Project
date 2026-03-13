package nationalfund.gov.in.configuration;
import java.io.IOException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.authentication.AuthenticationManager;


public class OTPAuthenticationFilter extends UsernamePasswordAuthenticationFilter {

	

    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response)
            throws AuthenticationException {
        // Extract the mobile number and OTP from the request
        String mobileNumber = request.getParameter("mobileNumber");
        String otp = request.getParameter("otp");

        // Create an instance of OTPAuthenticationToken with mobileNumber and otp
        OTPAuthenticationToken authRequest = new OTPAuthenticationToken(mobileNumber, otp);

        // Set the details (optional)
        //setDetails(request, authRequest);

        // Authenticate the user
        return this.getAuthenticationManager().authenticate(authRequest);
    }
}
