package nationalfund.gov.in.admincontroller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import nationalfund.gov.in.admin.dto.DistributionDTObybptoSchool;
import nationalfund.gov.in.admin.dto.DistributionDataDTO;
import nationalfund.gov.in.admin.service.BooksAppAdminService;
import nationalfund.gov.in.admin.service.DistributionByBPToSchooladminService;
import nationalfund.gov.in.admin.service.DistributionadminService;
import nationalfund.gov.in.admin.service.SchoolAppadminService;
import nationalfund.gov.in.admin.service.StudentAppAdminService;
import nationalfund.gov.in.dto.FinalReportDTO;
import nationalfund.gov.in.model.BooksMaster;
import nationalfund.gov.in.model.SpecialSchoolApp;
import nationalfund.gov.in.model.StudentMaster;
import nationalfund.gov.in.service.BraillePressAppService;
import nationalfund.gov.in.service.ClassAppService;
import nationalfund.gov.in.service.SchoolAppService;
import nationalfund.gov.in.service.UserService;

@Controller
public class adminController {
	
	
	private UserService userService;

	@Autowired
	private  BraillePressAppService braillepressappService;
	
	@Autowired
	private DistributionadminService organizationadminService;
	
	@Autowired
	private SchoolAppadminService schoolappadminService;
	
	@Autowired
	private DistributionadminService distributionadminService;
	
	@Autowired
	private DistributionByBPToSchooladminService distributionbyBPToschoolService;
	
	
	@Autowired
	private BooksAppAdminService booksappadminService;
	
	@Autowired
	private ClassAppService classappService;
	
	@Autowired
	private SchoolAppService schoolappService;
	
	@Autowired
	private StudentAppAdminService studentappadminService;
	

	@Autowired
	private DistributionByBPToSchooladminService distributionBPTadminService;

	
	
	
	@GetMapping("admin/dashboard")
	public String adminDashboard( Model model)
	{
		DistributionadminService orgservicelist = organizationadminService;
		model.addAttribute("listform1st", orgservicelist.findAll());
		return "admin/dashboard";
		
	}
	@GetMapping("admin/braillepresslist")
	public String form1stList(RedirectAttributes redirect, Model model, HttpSession session, HttpServletRequest request,
			HttpServletResponse respose)
	{
		model.addAttribute("brailleList", braillepressappService.findAll());
		return "admin/braillepresslist";
	}
	
	@GetMapping("admin/schoollist")
	public String form2ndList(RedirectAttributes redirect, Model model, HttpSession session, HttpServletRequest request,
			HttpServletResponse respose, @RequestParam(defaultValue = "0") int pageNo,
            @RequestParam(defaultValue = "10") int pageSize)
	{
		Page<SpecialSchoolApp> schoollist=schoolappadminService.getAllSchool(pageNo, pageSize);
		
		model.addAttribute("schoollist", schoollist.getContent());
		model.addAttribute("currentPage", pageNo);
		model.addAttribute("size", pageSize);
		model.addAttribute("totalPages", schoollist.getTotalPages());
		
		return "admin/schoollist";
	}
	
	@GetMapping("admin/bookslist")
	 public String getProducts(RedirectAttributes redirect, Model model, HttpSession session, HttpServletRequest request,
			HttpServletResponse respose,  @RequestParam(defaultValue = "0") int pageNo,
            @RequestParam(defaultValue = "10") int pageSize)
	{
		Page<BooksMaster> productPage = booksappadminService.getAllBooks(pageNo, pageSize);
		
		 model.addAttribute("boooklist", productPage.getContent());
	        model.addAttribute("currentPage", pageNo);
	        model.addAttribute("size", pageSize);
	        model.addAttribute("totalPages", productPage.getTotalPages());
		
      //  return ResponseEntity.ok(products);
        
		//model.addAttribute("boooklist", booksappadminService.findAll());
	        return "admin/bookslist";
	}
	
	
	
	@GetMapping("admin/studentlist")
	 public String getAllStudent(RedirectAttributes redirect, Model model, HttpSession session, HttpServletRequest request,
			HttpServletResponse respose,  @RequestParam(defaultValue = "0") int pageNo,
           @RequestParam(defaultValue = "10") int pageSize)
	{
		Page<StudentMaster> productPage = studentappadminService.getAllStudent(pageNo, pageSize);
		
		 model.addAttribute("studentlist", productPage.getContent());
	        model.addAttribute("currentPage", pageNo);
	        model.addAttribute("size", pageSize);
	        model.addAttribute("totalPages", productPage.getTotalPages());
		
     //  return ResponseEntity.ok(products);
       
		//model.addAttribute("boooklist", booksappadminService.findAll());
	        return "admin/studentList";
	}
	
	@GetMapping("admin/distbooks")
	public String form4thList(@ModelAttribute("distdtobybptoSchool")DistributionDTObybptoSchool distdtobybptoSchool, BindingResult result, RedirectAttributes redirect, Model model, HttpSession session, HttpServletRequest request,
			HttpServletResponse respose)
	{
		model.addAttribute("classList", classappService.findAll());
		
		model.addAttribute("schoollist", schoolappService.findAll());
		model.addAttribute("bookslist", booksappadminService.findAll());
		
		
		return "admin/distbooks";
	}
	
	@GetMapping("/admin/reportoption")
    public String yourHandlerMethod(@ModelAttribute("finalDTo")FinalReportDTO finalreportDTO,  BindingResult result, Model model) {
       
  
	   model.addAttribute("schoolList", schoolappService.findAll());
       model.addAttribute("brailleList", braillepressappService.findAll());
        return "admin/reportoption";
    }
	

	@RequestMapping(value = "/admin/finalreport", method = RequestMethod.POST)
    public String form2ndView(@ModelAttribute("finalDTo")FinalReportDTO finalreportDTO,Model model, BindingResult result) {
      
		model.addAttribute("briallList", braillepressappService.findBybraillpressId(finalreportDTO.getBraillepressId()));
			
		model.addAttribute("schoolList", schoolappadminService.findByschoolId(finalreportDTO.getSchoolId()));
		
		
		List<Object[]> results = distributionadminService.findByDistId(finalreportDTO.getBraillepressId(),finalreportDTO.getSchoolId());	
		
		
		Map<String, List<DistributionDataDTO>> mapData = results.stream()
        .map(data -> new DistributionDataDTO(
            (String) data[0], // book_class
            (String) data[1], // student_name
            (String) data[2], // book_name
            (Long) data[3], // book_noofpage
            (Long) data[4], // distribution_id
            (Long) data[5], // student_id
            (Long) data[7], // book_id
            (Long) data[9], // braille_press_id
            (Long) data[10]  // special_school_id
        ))
        .collect(Collectors.groupingBy(DistributionDataDTO::getBookClass));
					
		model.addAttribute("distList",results );
		
		
		if (mapData == null) {
		    model.addAttribute("mapData", new HashMap<String, List<DistributionDataDTO>>());
		} else {
		    model.addAttribute("mapData", mapData);
		}
					
		
		
		
        return "admin/finalreport";
    }
	

	
    @RequestMapping(value = "admin/save-dist-form", method = RequestMethod.POST)
	public String form3rdView( @ModelAttribute("distdtobybptoSchool")DistributionDTObybptoSchool distdtobybptoSchool, BindingResult result, RedirectAttributes redirect, Model model, HttpSession session, HttpServletRequest request, Authentication authentication) {
      
    	DistributionDTObybptoSchool distbptschool=distributionBPTadminService.save(distdtobybptoSchool);
	   
        return "admin/dashboard";
    }
	
	
	@GetMapping("/editbraillpress")
    public String editBraillPress(@RequestParam Long braillpressId, Model model) {
            
  
		model.addAttribute("form4thDetails", braillepressappService.findBybraillpressId(braillpressId));

        return "admin/detailsform4th";
    }
	
//	@GetMapping("/users")
//    public String users(Model model){
//        List<UserDto> users = userService.findAllUsers();
//        model.addAttribute("users", users);
//        return "users";
//    }
//	
//	
//	@GetMapping("/admin/orgreject/")
//    public String form1ChangeStatus(@RequestParam Long app3rddetailsId, Model model) {
//        // Your controller logic
//      //  model.addAttribute("receivedVariable", app1stdetailsId);
//       System.out.println("Character = " + app3rddetailsId);
//        
//  
//       annform3rdService annform3rdService2 = annform3rdservice;
//       annform3rdService2.changeStatusById(app3rddetailsId);
//		System.out.println(annform3rdService2);
//        return "admin/detailsform1st";
//    }
//	
//	@GetMapping("/admin/orgaccept/")
//    public String form3ChangeStatus(@RequestParam Long app3rddetailsId, Model model) {
//        // Your controller logic
//      //  model.addAttribute("receivedVariable", app1stdetailsId);
//       System.out.println("Character = " + app3rddetailsId);
//        
//  
//       annform3rdService annform3rdService2 = annform3rdservice;
//       annform3rdService2.changeStatusById1(app3rddetailsId);
//		System.out.println(annform3rdService2);
//        return "admin/detailsform1st";
//    }
//	
//	
//	@GetMapping("/admin/org1accept/")
//    public String form11ChangeStatus(@RequestParam Long app3rddetailsId, Model model) {
//        // Your controller logic
//      //  model.addAttribute("receivedVariable", app1stdetailsId);
//       System.out.println("Character = " + app3rddetailsId);
//        
//  
//       annform3rdService annform3rdService2 = annform3rdservice;
//       annform3rdService2.changeStatusById1(app3rddetailsId);
//		System.out.println(annform3rdService2);
//        return "admin/detailsform1st";
//    }
//	
//	
////	@GetMapping("/admin/form1ststatus/")
////  public String orgAppChangeStatus(@RequestParam Long app1stdetailsId,@RequestParam String statusa, Model model) {
////      // Your controller logic
////    //  model.addAttribute("receivedVariable", app1stdetailsId);
////   
////
////	//	ApplicationRemkarks savedAll=applicatonremarksService.saveForm();
////		
////		DistributionadminService annform1stservice2 = organizationadminService;
////		annform1stservice2.changeStatusById(app1stdetailsId, statusa);
////		System.out.println(annform1stservice2);
////      return "admin/detailsform1st";
////  }
//	
//	@GetMapping("/admin/specialstatus/")
//	  public String specialApplChangeStatus( @RequestParam Long applform2Id,@RequestParam String statusa, Model model) {
//	      // Your controller logic
//	    //  model.addAttribute("receivedVariable", app1stdetailsId);
//	   
//
//	//		ApplicationRemkarks savedAll=applicatonremarksService.saveForm();
//			
////			annform2ndservice annform1stservice2 = annform1stservice;
//			annform2ndservice.changeStatusById(applform2Id, statusa);
//	
//	      return "admin/form2ndlist";
//	  }
//	
////	@GetMapping("/admin/orgstatus/")
////	  public String orgApplChangeStatus(@RequestParam Long orgappID,@RequestParam String statusa, Model model) {
////	      // Your controller logic
////	    //  model.addAttribute("receivedVariable", app1stdetailsId);
////	   
////
////		//	ApplicationRemkarks savedAll=applicatonremarksService.saveForm();
////			
//////			annform2ndservice annform1stservice2 = annform1stservice;
////			organizationadminService.changeStatusById(orgappID, statusa);
////	
////	      return "admin/form2ndList";
////	  }
//	
//	
//	@RequestMapping(value = "/admin/orgcompliance", method = RequestMethod.POST)
//	String orgApplChangeStatus( RedirectAttributes redirect, ApplicationRemkarksDTO applicationremkarksDTO, Model model, HttpSession session, HttpServletRequest request,
//			HttpServletResponse respose)throws Exception {
//	      // Your controller logic
//	    //  model.addAttribute("receivedVariable", app1stdetailsId);
//	   
//
//		ApplicationRemkarksDTO savedAll=organizationadminService.saveForm(applicationremkarksDTO);
//			
////			annform2ndservice annform1stservice2 = annform1stservice;
//		//	organizationadminService.changeStatusById(orgappID, statusa);
//	
//	      return "admin/form2ndList";
//	  }
//	
//	
	
}
