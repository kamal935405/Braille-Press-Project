package nationalfund.gov.in.configuration;

import java.io.IOException;

import org.springframework.security.core.session.SessionInformation;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class CustomSessionInformationExpiredStrategy {

	 public void onExpiredSessionDetected(HttpServletRequest request, HttpServletResponse response, SessionInformation sessionInformation) throws IOException {
	        // Redirect to login page with an expired session message
	        response.sendRedirect("/login?expired");
	    }
}
