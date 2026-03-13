package nationalfund.gov.in.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;

@RestController
public class CookieController {
	

	    @GetMapping("/set-cookie")
	    public ResponseEntity<String> setCookie(HttpServletResponse response) {
	        // Create a new cookie
	        Cookie cookie = new Cookie("myCookie", "cookieValue");
	        
	        // Set the SameSite attribute (using a custom header approach)
	        response.setHeader("Set-Cookie", "myCookie=cookieValue; Path=/; HttpOnly; SameSite=Strict");
	        
	        // Set the Path attribute
	        cookie.setPath("/");  // The cookie is accessible to the entire application
	        
	        // Optionally set other attributes
	        cookie.setMaxAge(7 * 24 * 60 * 60); // 7 days
	        cookie.setHttpOnly(true); // For security, prevent JavaScript access
	        cookie.setSecure(true); // Ensure the cookie is sent over HTTPS
	        
	        // Add the cookie to the response
	        response.addCookie(cookie);
	        
	        return ResponseEntity.ok("Cookie set with path /");
	    }
	}

