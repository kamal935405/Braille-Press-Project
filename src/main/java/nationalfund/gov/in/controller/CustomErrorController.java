package nationalfund.gov.in.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class CustomErrorController {

	  @RequestMapping("/custom-error")
	    public String handleError(HttpServletRequest request) {
	        Integer statusCode = (Integer) request.getAttribute("javax.servlet.error.status_code");
	        if (statusCode == 404) {
	            return "error/404"; // Handle 404 error
	        } else if (statusCode == 500) {
	            return "error/500"; // Handle 500 error
	        }
	        return "error/default"; // Handle other errors
	    }

	 
	    public String getErrorPathString() {
	        return "/error";
	    }
}
