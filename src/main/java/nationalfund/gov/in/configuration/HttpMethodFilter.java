package nationalfund.gov.in.configuration;

import java.io.IOException;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class HttpMethodFilter extends HttpFilter{
	 
	@Override
	    protected void doFilter(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
	            throws IOException, ServletException {

	        String method = request.getMethod();
	        if ("TRACE".equalsIgnoreCase(method) || "PUT".equalsIgnoreCase(method) || 
	            "DELETE".equalsIgnoreCase(method) || "CONNECT".equalsIgnoreCase(method)) {
	            response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "Method Not Allowed");
	            return;
	        }

	        chain.doFilter(request, response);
	    }
}
