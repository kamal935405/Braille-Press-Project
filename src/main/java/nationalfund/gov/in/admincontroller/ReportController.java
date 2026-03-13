package nationalfund.gov.in.admincontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import nationalfund.gov.in.model.BraillePressMaster;
import nationalfund.gov.in.model.DistributionByBPToSchool;
import nationalfund.gov.in.model.SpecialSchoolApp;
import nationalfund.gov.in.model.StudentMaster;
import nationalfund.gov.in.model.User;
import nationalfund.gov.in.service.BraillePressAppService;

@Controller
public class ReportController {
	
	@Autowired
	BraillePressAppService braillepressappService;

	@GetMapping("/admin/finalreport")
    public String finalReport( Model model, Authentication authenication) 
	{
     
		
//    	SpecialSchoolApp school = schoolappService.findByUserId(userId);
//    	
//    	System.out.println(school.getSchoolId());
//    	
//    	List<StudentMaster> studList = studentappService.findByschoolId(userId);
//		
//    	List<DistributionByBPToSchool> distdetails = studentappService.findByschoolId(userId);
//    	
    	
    	model.addAttribute("brailleList", braillepressappService.findAll());
//		model.addAttribute("classlist", classmasterService.findAll());
//		model.addAttribute("studList", studList);
		
		
        return "user/finalreport";
    }
}
