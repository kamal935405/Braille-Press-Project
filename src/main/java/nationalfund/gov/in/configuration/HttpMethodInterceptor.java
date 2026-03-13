package nationalfund.gov.in.configuration;

import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class HttpMethodInterceptor implements HandlerInterceptor{

	 @Override
	    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
	            throws Exception {
	        String method = request.getMethod();
	        if ("TRACE".equalsIgnoreCase(method) || "PUT".equalsIgnoreCase(method) || 
	            "DELETE".equalsIgnoreCase(method) || "CONNECT".equalsIgnoreCase(method)) {
	            response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "Method Not Allowed");
	            return false;
	        }
	        return true;
	    }
}
