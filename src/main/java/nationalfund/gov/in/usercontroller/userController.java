package nationalfund.gov.in.usercontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import nationalfund.gov.in.admin.service.DistributionadminService;
import nationalfund.gov.in.dto.SpecialSchoolDTO;
import nationalfund.gov.in.dto.IndividualDTO;
import nationalfund.gov.in.dto.EmailDTO;
import nationalfund.gov.in.dto.OrganizationDTO;

import nationalfund.gov.in.model.BooksMaster;
import nationalfund.gov.in.model.SpecialSchoolApp;
import nationalfund.gov.in.model.StudentMaster;
import nationalfund.gov.in.model.BraillePressMaster;
import nationalfund.gov.in.model.User;
//import nationalfund.gov.in.service.AnnexureForm1stDTOService;
//import nationalfund.gov.in.service.AnnexureForm1stService;
//import nationalfund.gov.in.service.AnnexureForm2ndService;
//import nationalfund.gov.in.service.AnnexureForm3rdDTOService;
//import nationalfund.gov.in.service.AnnexureForm3rdService;
import nationalfund.gov.in.service.EmailService;
import nationalfund.gov.in.service.BraillePressAppService;
import nationalfund.gov.in.service.SpecialschoolDTOService;
import nationalfund.gov.in.service.UserService;


@Controller
public class userController {

	
//	@Autowired
//	private AnnexureForm1stService annexureForm1stService;
	
	
	@Autowired
	private UserService userService;
	
//	@Autowired 
//	private AnnexureForm1stDTOService annexureForm1stDTOService;
	
	@Autowired 
	private BraillePressAppService organizationappService;

		
	@Autowired 
	private SpecialschoolDTOService specialschoolDTOService;
	
	@Autowired 
	private DistributionadminService organizationadminService;
	
	
	
	@Autowired
    private EmailService emailService;
	
//	@Autowired 
//	private AnnexureForm3rdDTOService annexureform3rdDTOService;
	
	@GetMapping("braille/user/annexureform1st")
	public String AnnexureForm1stPage(RedirectAttributes redirect, Model model, HttpSession session, HttpServletRequest request,
			HttpServletResponse respose)
	{
		
//		model.addAttribute("listState", stateService.findAll());
//		model.addAttribute("listDistrict", districtService.findAll());
		Long Applicantid = 108L;
		try {
		//	BooksMaster form1stDetails = annexureForm1stService.getApp1stdetailsId(Applicantid);
//			 System.out.println(form1stDetails);
	//		 model.addAttribute("form1stDetails", form1stDetails);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
//		System.out.println(formAdto);
		
		
		
		return "user/annexureform1st";
	}
	
	@GetMapping("braille/user/annexureform2nd")
	public String AnnexureForm2ndPage()
	{
		
//		model.addAttribute("listState", stateService.findAll());
//		model.addAttribute("listDistrict", districtService.findAll());
//		Long DdrsngodetailsId = 1L;
//		NgoDetails formAdto = ngoDetailsService.getDdrsngodetailsId(DdrsngodetailsId);
	//	System.out.println(formAdto);
//		model.addAttribute("formAdto", formAdto);
//		 System.out.println(formAdto);
		return "user/listof2ndform";
	}
	@GetMapping("braille/user/annexureform3rd")
	public String AnnexureForm3rdPage()
	{
		
//		model.addAttribute("listState", stateService.findAll());
//		model.addAttribute("listDistrict", districtService.findAll());
//		Long DdrsngodetailsId = 1L;
//		NgoDetails formAdto = ngoDetailsService.getDdrsngodetailsId(DdrsngodetailsId);
	//	System.out.println(formAdto);
//		model.addAttribute("formAdto", formAdto);
//		 System.out.println(formAdto);
		return "user/annexureform3rd";
	} 
	
	
//	@RequestMapping(value = "/user/save1stform", method = RequestMethod.POST)
//	String saveForm1stform(@ModelAttribute("form1stDetailsSave")BooksMaster annexureForm1st, RedirectAttributes redirect, Model model, HttpSession session, HttpServletRequest request,
//			HttpServletResponse respose)throws Exception {
//		
//		//System.out.println(annexureForm1st);
//		
//		
//		
////		BooksMaster savedAll = annexureForm1stDTOService.saveForm1stdetails(annexureForm1st);
////		if(savedAll !=null) {
////			redirect.addFlashAttribute("message"," Successfully Data saved Proposal No is : and form is " );
////			//model.addAttribute("message", "Data saved successfully");
//////			System.out.println("hello");	
////			
////	
////		}
//	//	System.out.println(savedAll);
//
//		return	"user/dashboard";
//	}
	
	
	
//	@RequestMapping(value = "/user/createNewform1st", method = RequestMethod.POST)
//	String createForm1st(@ModelAttribute("annexureform1stDTO")@Valid OrganizationDTO organizationDTO, BindingResult result,RedirectAttributes redirect, Model model, HttpSession session, HttpServletRequest request,
//			HttpServletResponse respose)throws Exception {
//		
//		if (result.hasErrors()) {
//            return "user/createannexureform1st";
//        }
//        else {
//		
//		//System.out.println(annexureForm1st);
//		
//		
//		MultipartFile f1=annexureform1stDTO.getRegistrationcertificateunderrPwd_act_2016_1();
//		MultipartFile f2=annexureform1stDTO.getMemorandumofAssociation_path1();
//		MultipartFile f3=annexureform1stDTO.getSupportingdocumentsofExperience_path1();
//		MultipartFile f4=annexureform1stDTO.getPantangstNumber_path1();
//		MultipartFile f5=annexureform1stDTO.getFileaadharenrollRec_path1();
//		MultipartFile f6=annexureform1stDTO.getFinancialassistencetoEscort_path1();
//		MultipartFile f7=annexureform1stDTO.getAnyotherDoc_path1();
//		
//		
//		
//		
//		
//		Date currentDate = Calendar.getInstance().getTime();
//		SimpleDateFormat sf = new SimpleDateFormat("yyMMddhhmmss");
//		String dateMonth = sf.format(currentDate);
//		String fileNo = "FRH-".concat(dateMonth);
//		
//		System.out.println("fileNo::::"+fileNo);
//		
//		String fileName1 = StringUtils.cleanPath(fileNo+"_"+f1.getOriginalFilename().trim().replaceAll(" ", "_"));
//		String fileName2=StringUtils.cleanPath(fileNo+"_"+f2.getOriginalFilename().trim().replaceAll(" ", "_"));
//		String fileName3=StringUtils.cleanPath(fileNo+"_"+f3.getOriginalFilename().trim().replaceAll(" ", "_"));
//		String fileName4=StringUtils.cleanPath(fileNo+"_"+f4.getOriginalFilename().trim().replaceAll(" ", "_"));
//		String fileName5=StringUtils.cleanPath(fileNo+"_"+f5.getOriginalFilename().trim().replaceAll(" ", "_"));
//		String fileName6=StringUtils.cleanPath(fileNo+"_"+f6.getOriginalFilename().trim().replaceAll(" ", "_"));
//		String fileName7=StringUtils.cleanPath(fileNo+"_"+f7.getOriginalFilename().trim().replaceAll(" ", "_"));
//		
//		
//		annexureform1stDTO.setRegistrationcertificateunderrPwd_act_2016(fileName1);
//		annexureform1stDTO.setMemorandumofAssociation(fileName2);
//		annexureform1stDTO.setSupportingdocumentsofExperience(fileName3);
//		annexureform1stDTO.setPantangstNumber(fileName4);
//		annexureform1stDTO.setFileaadharenrollRec(fileName5);
//		annexureform1stDTO.setFinancialassistencetoEscort(fileName6);
//		annexureform1stDTO.setAnyotherDoc(fileName7);
//		
//		
//		
//		
//		
//		String uploadDir = "E://Workspace/Fresh/uploadFiles/";
//		//System.out.println("institutesName:::"+institutesName);
//		AnnexureForm1stDTO savedAll=annexureForm1stDTOService.saveForm1(annexureform1stDTO);
//		
//		FileUploadUtil.saveFile(uploadDir, fileName1, f1);
//		FileUploadUtil.saveFile(uploadDir, fileName2, f2);
//		FileUploadUtil.saveFile(uploadDir, fileName3, f3);
//		FileUploadUtil.saveFile(uploadDir, fileName4, f4);
//		FileUploadUtil.saveFile(uploadDir, fileName5, f5);
//		FileUploadUtil.saveFile(uploadDir, fileName6, f6);
//		FileUploadUtil.saveFile(uploadDir, fileName7, f7);
//		
//		if(savedAll !=null) {
//			redirect.addFlashAttribute("message"," Successfully Data saved Proposal No is : and form is " );
//			//model.addAttribute("message", "Data saved successfully");
////			System.out.println("hello");	
//		}
//		System.out.println(savedAll);
//		}
//	
//
//		return	"user/dashboard";
//	}
	
	
	@RequestMapping(value = "braille/user/savePwdforms", method = RequestMethod.POST)
	String savePwdForm(@ModelAttribute("form1stDetailsSave")  RedirectAttributes redirect, Model model, HttpSession session, HttpServletRequest request,
			HttpServletResponse respose)throws Exception {
		
		return "user/createformforpwds";
	}
	
	@PostMapping("/save-form-pwd")
    public String processUserForm(@Valid IndividualDTO annexureform3rdDTO, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "user-form";
        }

        // Process the valid userDTO
        // ...

        return "redirect:/success";
    }
	
	
	
	
	@RequestMapping(value = "/braille/user/save-form-speicalschool", method = RequestMethod.POST)
    public String processUserForm(@ModelAttribute("annexureform2ndDTO") @Valid  SpecialSchoolDTO annexureform2ndDTO, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "user/createspecialschool";
        }

        // Process the valid userDTO
        // ...

        return "redirect:/user/listof3rdform";
    }
	
	
	
	
	@GetMapping("/brailleuser/listofss")
	public String SpecialSchoolUserList(Model model, Authentication	authentication)
	{
		
		String mobileNumber = authentication.getName();
		User userdata = userService.findUserByMobileNumber(mobileNumber);
    	
//    	annexureform3rdDTO.setUserId(userdata.getUserId());
  //  	List<SpecialSchoolApp> result = annexureform2ndService.getallformList(userdata.getUserId());
    	
		
		
//		model.addAttribute("listState", stateService.findAll());
//		model.addAttribute("listDistrict", districtService.findAll());
//		Long DdrsngodetailsId = 1L;
//		Long applicantID = 1L;
//		AnnexureForm2nd result = annexureform2ndService.getFormDetailsId(applicantID);
//		System.out.println(formAdto);
//		model.addAttribute("listofss", result);
//	 System.out.println(result2);
		
		return "user/listof2ndform";
	}
	
	@GetMapping("braille/user/listofapporg")
	public String OrganizationAppList(Model model, Authentication authenication)
	{
		
		String mobileNumber = authenication.getName();
		User userdata = userService.findUserByMobileNumber(mobileNumber);
    	
//    	annexureform3rdDTO.setUserId(userdata.getUserId());
//    	List<BraillePressMaster> result = organizationappService.getallformList(userdata.getUserId());
    	
    	
		
//		model.addAttribute("listState", stateService.findAll());
//		model.addAttribute("listDistrict", districtService.findAll());
//		Long DdrsngodetailsId = 1L;
//		Long applicantID = 108L;
//		AnnexureForm1st result = annexureform1stService.getListofapporgbyID(applicantID);
//		System.out.println(formAdto);
	//	model.addAttribute("listofapporg", result);
//	 System.out.println(result2);
		
		return "user/listof1stform";
	}
	
	
	
	@GetMapping("braille/user/createspecialschool")
	public String createformForSpecialSchool(@ModelAttribute("annexureform2ndDTO") SpecialSchoolDTO form,
            BindingResult result )  {

		
//		model.addAttribute("listState", stateService.findAll());
//		model.addAttribute("listDistrict", districtService.findAll());
//		Long applicantID = 1L;
//		NgoDetails formAdto = ngoDetailsService.getFormDetailsId(applicantID);
////		System.out.println(formAdto);
//		model.addAttribute("formAdto", formAdto);
//		 System.out.println(formAdto);
		 
		 
		return "user/createspecialschool";
	}
	
		
		@GetMapping("/braille/user/send-email")
	    public String sendEmail() {
	        emailService.sendSimpleMessage("jeetu2009@gmail.com", "Test Subject", "Test Message");
	        return "Email sent successfully!";
	    }

//	    @GetMapping("/user/send-email")
//	    public String sendEmail(EmailDTO emailDTO) {
//	    	emailDTO.setTo("jeetu2009@gmail.com");
//	    	emailDTO.setSubject("jsdkfljdsl");
//	    	emailDTO.setText("fkjdshjkf");
//	    	
//	        emailService.sendSimpleMessage(emailDTO.getTo(), emailDTO.getSubject(), emailDTO.getText());
//	        return "Email sent successfully!";
//	    }
		
}