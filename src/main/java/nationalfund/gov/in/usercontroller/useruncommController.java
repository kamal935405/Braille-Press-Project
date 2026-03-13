package nationalfund.gov.in.usercontroller;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;
import nationalfund.gov.in.dto.IndividualDTO;
import nationalfund.gov.in.dto.SpecialSchoolDTO;

import nationalfund.gov.in.service.SpecialschoolDTOService;

@Controller
public class useruncommController {
	
	
	
	@Autowired 
	private SpecialschoolDTOService specialschoolDTOService;
	
//	@Autowired 
//	private AnnexureForm2ndService annexureform2ndService;
//	
	MultipartFile f1, f2, f3, f4, f5, f6;
	String fileName1,fileName2, fileName3, fileName4, fileName5, fileName6;
	

	@RequestMapping(value = "/user/savessform", method = RequestMethod.POST)
    public String processUserForm2(@ModelAttribute("annexureform2ndDTO") @Valid  SpecialSchoolDTO annexureform2ndDTO, BindingResult result, Model model, RedirectAttributes redirect) {
        if (result.hasErrors()) {
            return "user/createspecialschool";
        }
		else {
			
			switch(annexureform2ndDTO.getStatus())
			{
			case "preview":
				 f1=annexureform2ndDTO.getRegistrationcFile_path1();
				 f2=annexureform2ndDTO.getMemoassocFile_path1();
				 f3=annexureform2ndDTO.getAffiliationletterFile_path1();
				 f4=annexureform2ndDTO.getUdidcardFile_path1();
				 f5=annexureform2ndDTO.getUdidcard11th12thFile_path1();
				 f6=annexureform2ndDTO.getCopyboardFile_path1();
				
					
				Date currentDate = Calendar.getInstance().getTime();
				SimpleDateFormat sf = new SimpleDateFormat("yyMMddhhmmss");
				String dateMonth = sf.format(currentDate);
				String fileNo = "FRH-".concat(dateMonth);
				
				System.out.println("fileNo::::"+fileNo);
				
				 fileName1 = StringUtils.cleanPath(fileNo+"_"+f1.getOriginalFilename().trim().replaceAll(" ", "_"));
				 fileName2=StringUtils.cleanPath(fileNo+"_"+f2.getOriginalFilename().trim().replaceAll(" ", "_"));
				 fileName3=StringUtils.cleanPath(fileNo+"_"+f3.getOriginalFilename().trim().replaceAll(" ", "_"));
				 fileName4=StringUtils.cleanPath(fileNo+"_"+f4.getOriginalFilename().trim().replaceAll(" ", "_"));
				 fileName5=StringUtils.cleanPath(fileNo+"_"+f5.getOriginalFilename().trim().replaceAll(" ", "_"));
				 fileName6=StringUtils.cleanPath(fileNo+"_"+f6.getOriginalFilename().trim().replaceAll(" ", "_"));
				
				
				
				annexureform2ndDTO.setRegistrationcFile(fileName1);
				annexureform2ndDTO.setMemoassocFile(fileName2);
				annexureform2ndDTO.setAffiliationletterFile(fileName3);
				annexureform2ndDTO.setUdidcardFile(fileName4);
				annexureform2ndDTO.setUdidcard11th12thFile(fileName5);
				annexureform2ndDTO.setCopyboardFile(fileName6);
				
				
				String uploadDir = "D://Workspace/Fresh/uploadFiles/specialschool";
				//System.out.println("institutesName:::"+institutesName);
				
				
				
				return "user/previewSpecial";
			case "edit":
				return "user/createspecialschool";
	         case "previewfinal":
	        		SpecialSchoolDTO savedAll=specialschoolDTOService.saveForm1(annexureform2ndDTO);    		
	                if(savedAll !=null) {
						redirect.addFlashAttribute("message"," Successfully Data saved Proposal No is : and form is " );
						//model.addAttribute("message", "Data saved successfully");
//						System.out.println("hello");	
						
				
					}
					System.out.println(savedAll);
					System.out.println(annexureform2ndDTO.getStatus());
	       
		    		return	"user/dashboard";
		    		
			default: 
//				System.out.println("hello");
				 f1=annexureform2ndDTO.getRegistrationcFile_path1();
				 f2=annexureform2ndDTO.getMemoassocFile_path1();
				 f3=annexureform2ndDTO.getAffiliationletterFile_path1();
				 f4=annexureform2ndDTO.getUdidcardFile_path1();
				 f5=annexureform2ndDTO.getUdidcard11th12thFile_path1();
				 f6=annexureform2ndDTO.getCopyboardFile_path1();
				
					
				Date currentDate1 = Calendar.getInstance().getTime();
				SimpleDateFormat sf1 = new SimpleDateFormat("yyMMddhhmmss");
				String dateMonth1 = sf1.format(currentDate1);
				String fileNo1 = "FRH-".concat(dateMonth1);
				
				System.out.println("fileNo::::"+fileNo1);
				
				 fileName1 = StringUtils.cleanPath(fileNo1+"_"+f1.getOriginalFilename().trim().replaceAll(" ", "_"));
				 fileName2=StringUtils.cleanPath(fileNo1+"_"+f2.getOriginalFilename().trim().replaceAll(" ", "_"));
				 fileName3=StringUtils.cleanPath(fileNo1+"_"+f3.getOriginalFilename().trim().replaceAll(" ", "_"));
				 fileName4=StringUtils.cleanPath(fileNo1+"_"+f4.getOriginalFilename().trim().replaceAll(" ", "_"));
				 fileName5=StringUtils.cleanPath(fileNo1+"_"+f5.getOriginalFilename().trim().replaceAll(" ", "_"));
				 fileName6=StringUtils.cleanPath(fileNo1+"_"+f6.getOriginalFilename().trim().replaceAll(" ", "_"));
				
				
				
				annexureform2ndDTO.setRegistrationcFile(fileName1);
				annexureform2ndDTO.setMemoassocFile(fileName2);
				annexureform2ndDTO.setAffiliationletterFile(fileName3);
				annexureform2ndDTO.setUdidcardFile(fileName4);
				annexureform2ndDTO.setUdidcard11th12thFile(fileName5);
				annexureform2ndDTO.setCopyboardFile(fileName6);
				
				
				String uploadDir1 = "D://Workspace/Fresh/uploadFiles/specialschool";
				//System.out.println("institutesName:::"+institutesName);
				SpecialSchoolDTO savedAll2=specialschoolDTOService.saveForm1(annexureform2ndDTO);
				
				
				
				if(savedAll2 !=null) {
					redirect.addFlashAttribute("message"," Successfully Data saved Proposal No is : and form is " );
					//model.addAttribute("message", "Data saved successfully");
//					System.out.println("hello");	
					
			
				}
				System.out.println(savedAll2);
				System.out.println(annexureform2ndDTO.getStatus());
				return	"user/dashboard";
				}
				
			}
		
	}
	
//	@GetMapping("/user/specialformdetails/")
//    public String yourpwddetaiMethod(@RequestParam Long specialsID, Model model) {
//        // Your controller logic
//      //  model.addAttribute("receivedVariable", app1stdetailsId);
//       System.out.println("Character = " + specialsID);
//        
//		AnnexureForm2ndService annexureform2ndService2 = annexureform2ndService;
//		System.out.println("Character = " + annexureform2ndService2);
//		model.addAttribute("specialdetails", annexureform2ndService2.findform2ById(specialsID));
//
//        return "user/detailspecialschool";
//    }
//	@GetMapping("/user/downloadletter/")
//    public String DownloadLetter(@RequestParam Long specialsID, Model model) {
//        // Your controller logic
//      //  model.addAttribute("receivedVariable", app1stdetailsId);
//       System.out.println("Character = " + specialsID);
//        
//		AnnexureForm2ndService annexureform2ndService2 = annexureform2ndService;
//		System.out.println("Character = " + annexureform2ndService2);
//		model.addAttribute("specialdetails", annexureform2ndService2.findform2ById(specialsID));
//
//        return "user/downloadspecialletter";
//    }
	
	
}
