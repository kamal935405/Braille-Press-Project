package nationalfund.gov.in.configuration;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RequestMethod;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class HttpMethodAdvice {

	  @ExceptionHandler(Exception.class)
	    public void handleInvalidMethods(HttpServletRequest request) throws Exception {
	        String method = request.getMethod();
	        if (RequestMethod.PUT.name().equalsIgnoreCase(method) || 
	            RequestMethod.DELETE.name().equalsIgnoreCase(method) ||
	            RequestMethod.TRACE.name().equalsIgnoreCase(method))  {
	            throw new UnsupportedOperationException("HTTP method not allowed");
	        }
	    }
}
