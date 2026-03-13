package nationalfund.gov.in.usercontroller;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import nationalfund.gov.in.admin.dto.DistributionDTObybptoSchool;
import nationalfund.gov.in.admin.service.BooksAppAdminService;
import nationalfund.gov.in.admin.service.requestRaiseStoBPadminService;
import nationalfund.gov.in.dto.DistributionBooksByPressDTO;
import nationalfund.gov.in.dto.FinalReportDTO;
import nationalfund.gov.in.dto.IndividualDTO;
import nationalfund.gov.in.dto.distrequestitemDTO;
import nationalfund.gov.in.model.BookInventory;
import nationalfund.gov.in.model.BooksRequestBySchoolToBraillePress;
import nationalfund.gov.in.model.BooksRequestToBraillePress;
import nationalfund.gov.in.model.BraillePressMaster;
import nationalfund.gov.in.model.DistributionByBPToSchool;
import nationalfund.gov.in.model.DistributionByBPToSchoolOrder;
import nationalfund.gov.in.model.DistrictMaster;
import nationalfund.gov.in.model.ReleaserequesttoSchool;
import nationalfund.gov.in.model.SpecialSchoolApp;
import nationalfund.gov.in.model.StudentMaster;
import nationalfund.gov.in.model.StateMaster;
import nationalfund.gov.in.model.User;
import nationalfund.gov.in.repository.BraillePressAppRepository;
import nationalfund.gov.in.repository.DistributionByBPToSchoolOrderRepository;
import nationalfund.gov.in.repository.SchoolAppRepository;
import nationalfund.gov.in.service.BookInventoryService;
import nationalfund.gov.in.service.BraillePressAppService;
import nationalfund.gov.in.service.ClassAppService;
import nationalfund.gov.in.service.DistStudentService;
import nationalfund.gov.in.service.DistributionBooksByPressService;
import nationalfund.gov.in.service.SchoolAppService;
import nationalfund.gov.in.service.StateMasterService;
import nationalfund.gov.in.service.UserService;
import nationalfund.gov.in.utils.FileUploadUtil;
import nationalfund.gov.in.utils.Keys;

@Controller
public class userIndividualController {

	@Autowired
	private UserService userService;
	
//	@Autowired
//	private AnnexureForm3rdService annexureform3rdService;
//	
	@Autowired
	private StateMasterService statemasterService;
	
	
	private BooksAppAdminService booksappadminService;
	
	@Autowired
	private ClassAppService classappService;
	
	@Autowired
	private SchoolAppService schoolappService;
	
	@Autowired
	private BraillePressAppService braillepressappService;
	
	@Autowired
	private DistributionBooksByPressService distbooksbypressService;
	
	@Autowired
	private DistStudentService diststudentService;
	
	@Autowired
	private DistributionByBPToSchoolOrderRepository distributionorderRepository;
	
	@Autowired
	private BookInventoryService bookInventoryService;
	
	@Autowired
	private DistributionByBPToSchoolOrderRepository bpToSchoolOrderRepository;
	
	@Autowired
	private SchoolAppRepository  schoolAppRepo;
	
	@Autowired
	private BraillePressAppRepository brailleAppRepository;
	
	@Autowired
	private DistributionBooksByPressService distributionBooks;
	
	@Autowired
	private requestRaiseStoBPadminService requestraisestobpadminService;
	
	
	@Autowired
	private Keys keys;
	
//	@Autowired
//	private AnnexureForm3rdDTOService annexureform3rdDTOService;
//	
	MultipartFile f1, f2, f3, f4, f5, f6, f7, f8, f9, f10;
	String fileName1,fileName2, fileName3, fileName4, fileName5, fileName6,fileName7,fileName8,fileName9, fileName10;

	@GetMapping("braille/individualuser/createformforpwds")
	public String createformForPwds(@ModelAttribute("annexureform3rdDTO") IndividualDTO form,
            BindingResult bindingResult, Model model, IndividualDTO  individualDto) throws Exception {
		
		List<StateMaster> statelist= statemasterService.findAll();		
		
	//	System.out.println(individualDto.getStateId());
	//   List<DistrictMaster> districtlist=statemasterService.getListBylgdCodeState(individualDto.getStateId());
				
		model.addAttribute("statelist", statelist);
		
	//	model.addAllAttributes(districtlist);
		
		return "user/createformforpwds";
	}
	
	@GetMapping("braille/user/form3rdlist")
    public String listofForm3rd(@RequestParam Long app3rddetailsId, Model model) {
        System.out.println("Character = " + app3rddetailsId);
               return "viedetailsform3rd";
    }

	@GetMapping("individualuser/listof3rdform")
	public String AnnexureForm3rdList(Model model, Authentication authentication)
	{
		
		String mobileNumber = authentication.getName();
		User userdata = userService.findUserByMobileNumber(mobileNumber);
    	
//    	annexureform3rdDTO.setUserId(userdata.getUserId());
  //  	List<StudentMaster> formAdto = annexureform3rdService.getallformList(userdata.getUserId());
	//	model.addAttribute("listofapplication", formAdto);
	//	 System.out.println(formAdto);
		
		return "user/listof3rdform";
	}

			@GetMapping("braille/individualuser")
			public String UserDashboardPage( Model model, Authentication authentication)
			{
				String mobileNumber = authentication.getName();
				User userdata = userService.findUserByMobileNumber(mobileNumber);
		  
		    	List<DistributionByBPToSchoolOrder> distdata = distributionorderRepository.findDistList(userdata.getUserId());

				model.addAttribute("distList", distdata);
				
				return "user/inddashboard";
			}
				
	
	
				@GetMapping("braille/individualuser/schoolList")
				public String schoolList(Model model, Authentication authentication)
				{
					String mobileNumber = authentication.getName();
					User userdata = userService.findUserByMobileNumber(mobileNumber);
			    	
			    	
			    	model.addAttribute("schoolList", schoolappService.findSchoolbyBP(userdata.getUserId()));
			    	
			    	
					return "user/schoolList";
				}
			
			@GetMapping("braille/individualuser/pwddetails/")
		    public String yourpwddetailsMethod(@RequestParam Long app3rddetailsId, Model model) {
		     
		       System.out.println("Character = " + app3rddetailsId);
		       return "user/detailspwd";
		    }
			
			@GetMapping("braille/individualuser/distbookbypress")
			public String distBook(@ModelAttribute("distributionbypressDTO")DistributionBooksByPressDTO distributionbooksbypressDTO, BindingResult result, RedirectAttributes redirect, Model model, HttpSession session, HttpServletRequest request,
					HttpServletResponse respose)
			{
				
				model.addAttribute("stateList", statemasterService.findAll());
				model.addAttribute("classList", classappService.findAll());
				model.addAttribute("schoollist", schoolappService.findAll());
				
				
				return "user/distbookbypress";	
					
			}
			@RequestMapping(value = "braille/individualuser/save-dist-bookbypress", method = RequestMethod.POST)
			public String savedistbookbyPress(@ModelAttribute("distdtobybptoSchool")DistributionBooksByPressDTO distributionbooksbypressDTO, BindingResult result, RedirectAttributes redirect, Model model, HttpSession session, HttpServletRequest request,
					HttpServletResponse respose, Authentication authentication) throws IOException
			{
				
				MultipartFile f1=distributionbooksbypressDTO.getDisupload_path1();
				
				Date currentDate = Calendar.getInstance().getTime();
				SimpleDateFormat sf = new SimpleDateFormat("yyMMddhhmmss");
				String dateMonth = sf.format(currentDate);
				String fileNo = "FRH-".concat(dateMonth);
				String fileName1 = StringUtils.cleanPath(fileNo+"_"+f1.getOriginalFilename().trim().replaceAll(" ", "_"));							
				distributionbooksbypressDTO.setDisupload(fileName1);					
				FileUploadUtil.saveFile(keys.getFileUploadSchool(), fileName1, f1);
			
				String mobileNumber =  authentication.getName();
				User userdata = userService.findUserByMobileNumber(mobileNumber);
		    	
		    	//getting braille press id by user email
		    	BraillePressMaster brailleData = braillepressappService.findByUserId(userdata.getUserId());	    	
		    	distributionbooksbypressDTO.setBraillepressId(brailleData.getBraillpressId());
		   		    		
		    	DistributionBooksByPressDTO saveAll=distbooksbypressService.saveForm(distributionbooksbypressDTO);
		    	
				if(saveAll !=null) {
					redirect.addFlashAttribute("message"," Successfully Data saved " );
					//model.addAttribute("message", "Data saved successfully");
				}
				return "redirect:/braille/individualuser";
				
			}
			
			@GetMapping("braille/individualuser/reportoption")
		    public String reportOption(@ModelAttribute("finalDTo")FinalReportDTO finalreportDTO,  BindingResult result, Model model) {
		       
		  
			   model.addAttribute("schoolList", schoolappService.findAll());
		       model.addAttribute("brailleList", braillepressappService.findAll());
		        return "user/reportoption";
		    }
			

			@RequestMapping(value = "braille/individualuser/finalreport", method = RequestMethod.POST)
		    public String finalReport(@ModelAttribute("finalDTo")FinalReportDTO finalreportDTO,RedirectAttributes redirectAttributes,Model model, BindingResult result, Authentication authentication, HttpServletRequest request,
					HttpServletResponse respose) {
		      
				
				String mobileNumber = authentication.getName();
				User userdata = userService.findUserByMobileNumber(mobileNumber);
				HttpSession session = request.getSession();
				
				//Finding spcial school by id 
				SpecialSchoolApp findByschoolId = schoolAppRepo.findByschoolId(finalreportDTO.getSchoolId());
				
				//finding braille press id by user id 
				BraillePressMaster findByUserId = brailleAppRepository.findByUserId(userdata.getUserId());
				
				
			   	List<DistributionByBPToSchoolOrder> findByBrailleIdAndSchoolId = bpToSchoolOrderRepository.findByBraillepressIdAndSchool(findByUserId.getBraillpressId(),findByschoolId);
			   	session.setAttribute("distList", findByBrailleIdAndSchoolId);
			   	redirectAttributes.addFlashAttribute("distList", findByBrailleIdAndSchoolId);
			   
				return "redirect:/individualuser/reportoption";
			
		    }
			
			
			@SuppressWarnings("unchecked")
			@GetMapping("braille/individualuser/viewDetails")
			public String studentDetails(@RequestParam("orderId") Long orderId,Model model, HttpSession session, HttpServletRequest request,
					HttpServletResponse respose) {

				List<DistributionByBPToSchoolOrder> findByBrailleIdAndSchoolId = (List<DistributionByBPToSchoolOrder>) session
						.getAttribute("distList");
				
				DistributionByBPToSchoolOrder data = findByBrailleIdAndSchoolId.stream()
                .filter(dist -> dist.getOrderId().equals(orderId))
                .findFirst().orElse(null);
				
				//finding order books details by order id
				List<DistributionByBPToSchool> getallformList = distributionBooks.getallformList(orderId);
				
				model.addAttribute("dist", data);
				model.addAttribute("dookDetails", getallformList);
				return "user/disBooksViewDetails";
			}
			
			
			
			@GetMapping("braille/individualuser/disdetails/{orderId}")
			public String distDetails(Model model, @PathVariable Long orderId, Authentication authentication)
			{
				  List<DistributionByBPToSchool> distdata = distbooksbypressService.getallformList(orderId);
				
				  model.addAttribute("distList", distdata);
				return "individualuser/detailsDisttoschool";
			}
			
			
		  // Updated by :- Kamal
		  // Date :-06-11-2024
		   @GetMapping("braille/individualuser/requestraise")
		   public String requestRaiseList(Model model, Authentication authentication) {

				String mobileNumber = authentication.getName();
				User userdata = userService.findUserByMobileNumber(mobileNumber);
	
				//finding braille press id by user id
				BraillePressMaster byUserId = braillepressappService.findByUserId(userdata.getUserId());

				// now fetching books request by school by braille press id 
				List<BooksRequestToBraillePress> listrequest = requestraisestobpadminService.findByBraillePressId(byUserId.getBraillpressId()).stream()
					    .filter(request -> !"completed".equals(request.getStatus()))
					    .collect(Collectors.toList());
				
				model.addAttribute("listrequest", listrequest);
				return "user/listrequest";
			}

		   	
		   // Updated by :- Kamal
		   // Date :-06-11-2024
			@GetMapping("braille/individualuser/request/")
			public String requestRaiseDetails(Model model, @RequestParam long requestid,
					Authentication authentication) {

				List<BooksRequestBySchoolToBraillePress> listrequestD = requestraisestobpadminService
						.getallDetails(requestid);

				distrequestitemDTO distrequestitemdto = new distrequestitemDTO();
				distrequestitemdto.setReleaserequesttoSchool(listrequestD);
				model.addAttribute("listrequestD", distrequestitemdto);

				return "user/detailsrequest";
			}
			
			
			// Updated by :- Kamal
			// Date :-06-11-2024
			@PostMapping("/braille/individualuser/save_requestd_item")
			String requestSave(@ModelAttribute("distrequestitemDTO") distrequestitemDTO distrequestitemdto,
					BindingResult result, RedirectAttributes redirect, Model model, HttpSession session,
					HttpServletRequest request, HttpServletResponse respose) throws Exception {

				//saving data into books release table 
				List<ReleaserequesttoSchool> saveAll = requestraisestobpadminService.saveDistForm(distrequestitemdto);
				
				redirect.addFlashAttribute("message", "Books Request Submitted Successfully");
				return "redirect:/braille/individualuser";

			}
				
			
			
}
