package nationalfund.gov.in.configuration;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class CustomNoOpPasswordEncoder implements PasswordEncoder {

	    @Override
	    public String encode(CharSequence rawPassword) {
	        return rawPassword.toString(); // Return the password as-is
	    }

	    @Override
	    public boolean matches(CharSequence rawPassword, String encodedPassword) {
	        return rawPassword.toString().equals(encodedPassword); // Compare plain text passwords
	    }
	
}
