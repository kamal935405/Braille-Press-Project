package nationalfund.gov.in.admincontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import javassist.NotFoundException;
import nationalfund.gov.in.model.BraillePressMaster;
import nationalfund.gov.in.model.SpecialSchoolApp;
import nationalfund.gov.in.model.User;
import nationalfund.gov.in.service.BraillePressAppService;
import nationalfund.gov.in.service.SchoolAppService;
import nationalfund.gov.in.service.UserService;

@ControllerAdvice
public class GlobalControllerAdvice {
	
	@Autowired
	private UserService userService;
	
	@Autowired
	private SchoolAppService schoolappService;
	
	@Autowired
	private BraillePressAppService braillePressAppService;

	 @ModelAttribute("currentUser")
		public String getCurrentUser() throws NotFoundException {
			Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
			if (authentication == null || !authentication.isAuthenticated()) {
				return null;
			}

			String mobileNumber = authentication.getName();

			if (!mobileNumber.equals("anonymousUser")) {
				User userdata = userService.findUserByMobileNumber(mobileNumber);

				if (userdata != null && userdata.getUserId() != null) {
				    if ("special school".equals(userdata.getType())) {
				        SpecialSchoolApp school = schoolappService.findByUserId(userdata.getUserId());
				        if (school != null) {
				            return school.getNameofSchool();
				        } else {
				            // Handle case where no school is found for the given user ID
				            throw new NotFoundException("No special school found for user ID: " + userdata.getUserId());
				        }
				    }
				    else if(userdata.getType().equals("individual")) {
					  	BraillePressMaster braillpressId = braillePressAppService.findBybraillpressEmailId(userdata.getEmail());
					  	return braillpressId.getBraillepressName();
						
					}
				    else {
						return authentication.getName();
					}
				} else {
				    // Handle case where userdata or user ID is null
				    throw new IllegalArgumentException("User data or User ID must not be null");
				}
				
				
			}
			return authentication.getName();
		}
}
