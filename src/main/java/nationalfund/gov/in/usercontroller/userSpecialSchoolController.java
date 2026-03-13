package nationalfund.gov.in.usercontroller;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.*;
import java.util.stream.Stream;

import java.time.LocalDate; // For the `createdAt` type in StudentClass
import java.util.Comparator; // For comparing the `createdAt` property


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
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
import nationalfund.gov.in.admin.dto.CommonidDTO;
import nationalfund.gov.in.admin.service.ClassMasterService;
import nationalfund.gov.in.dto.BooksRequestToBraillePressDto;
import nationalfund.gov.in.dto.ConfirmbySchDTO;
import nationalfund.gov.in.dto.DistributionStudentDTO;
import nationalfund.gov.in.dto.StudentDTO;
import nationalfund.gov.in.model.BookInventory;
import nationalfund.gov.in.model.BooksMaster;
import nationalfund.gov.in.model.BraillePressMaster;
import nationalfund.gov.in.model.ClassMaster;
import nationalfund.gov.in.model.DistributionByBPToSchoolOrder;
import nationalfund.gov.in.model.DistributionMaster;
import nationalfund.gov.in.model.SpecialSchoolApp;
import nationalfund.gov.in.model.StudentClass;
import nationalfund.gov.in.model.StudentMaster;
import nationalfund.gov.in.model.User;
import nationalfund.gov.in.repository.BookAppRepository;
import nationalfund.gov.in.service.BookInventoryService;
import nationalfund.gov.in.service.BooksRequestBySchoolToBraillePressService;
import nationalfund.gov.in.service.BraillePressAppService;
import nationalfund.gov.in.service.ClassAppService;
import nationalfund.gov.in.service.DistStudentService;
import nationalfund.gov.in.service.DistributionBooksByPressService;
import nationalfund.gov.in.service.SchoolAppService;
import nationalfund.gov.in.service.SchoolDistribution;
import nationalfund.gov.in.service.StateMasterService;
import nationalfund.gov.in.service.StudentAppService;
import nationalfund.gov.in.service.UserService;
import nationalfund.gov.in.utils.EncryptionUtil;
import nationalfund.gov.in.utils.FileUploadUtil;
import nationalfund.gov.in.utils.Keys;

@Controller
public class userSpecialSchoolController {

//	@Autowired 
//	private OrganizationDTOservice organizationDTOservice;
//	
	@Autowired
	private UserService userService;

	@Autowired
	private BraillePressAppService braillePressAppService;

	@Autowired
	private StudentAppService studentappService;

	@Autowired
	private ClassMasterService classmasterService;

	@Autowired
	private SchoolAppService schoolappService;

	@Autowired
	private DistStudentService distStudentService;

	@Autowired
	private DistributionBooksByPressService distributionbooksbypressService;

	@Autowired
	private SchoolDistribution schoolDistribution;
	
	
	@Autowired
	private BookInventoryService bookInventoryService;
	
	@Autowired 
	private StateMasterService stateMasterService;
	
	@Autowired
	private ClassAppService appService;
	
	
	@Autowired
	private BooksRequestBySchoolToBraillePressService booksRequestBySchoolToBraillePressService;
	

	@Autowired
	private Keys keys;
	
	@Autowired
	private BookAppRepository booksRepo;

	private final ResourceLoader resourceLoader;
	
	@Autowired
	private ClassAppService classappService;

	public userSpecialSchoolController(ResourceLoader resourceLoader) {
		this.resourceLoader = resourceLoader;
	}

//	
//	@Autowired 
//	private DistributionadminService organizationadminService;

	@GetMapping("braille/user/disttostudent")
	public String createformFororg(@ModelAttribute("distsDTO") DistributionStudentDTO distributionStudentDTO,
			BindingResult result, Model model, Authentication authenication) {

		String mobileNumber = authenication.getName();
		User userdata = userService.findUserByMobileNumber(mobileNumber);
		SpecialSchoolApp school = schoolappService.findByUserId(userdata.getUserId());

		List<StudentMaster> studList = studentappService.findByschoolId(userdata.getUserId());

		model.addAttribute("studentlist", studentappService.findAll());
		model.addAttribute("classlist", classmasterService.findAll());
		model.addAttribute("studList", studList);

		return "user/distbooktostudent";
	}

	@RequestMapping(value = "/braille/user/save-studentdis-form", method = RequestMethod.POST)
	public String processUserForm2d(@ModelAttribute("distsDTO") @Valid DistributionStudentDTO distributionStudentDTO,
			BindingResult result, Model model, RedirectAttributes redirect, Authentication authentication)
			throws Exception {
		if (result.hasErrors()) {

			return "user/createannexureform1st";
		} else {
			String mobileNumber = authentication.getName();
			User userdata = userService.findUserByMobileNumber(mobileNumber);
			
			
			if (distributionStudentDTO.getDistStudentList().size() > 1) {
				distributionStudentDTO.getDistStudentList().remove(1); 
			}
			
			//update set special school rather than user id 
			SpecialSchoolApp school = schoolappService.findByUserId(userdata.getUserId());	
			distributionStudentDTO.setSpecialschoolId(school.getUserId());

			DistributionStudentDTO diststudent = distStudentService.save(distributionStudentDTO,school);

			if (diststudent != null) {
				redirect.addFlashAttribute("message", " Successfully Data saved ");
				model.addAttribute("message", "Data saved successfully");
				
			}

		}
		return "redirect:/braille/user/dashboard";
	}

	@GetMapping("/braille/user/dashboard")
	public String UserDashboardPage(Model model, Authentication authenication) {

		String mobileNumber = authenication.getName();
		User userdata = userService.findUserByMobileNumber(mobileNumber);

		Long totalStudent = studentappService.totalStudent(userdata.getUserId());
		
		
		SpecialSchoolApp school = schoolappService.findByUserId(userdata.getUserId());	
		List<StudentMaster> listStudent = studentappService.getallformList(school.getSchoolId());
		
		
		List<Map<String, Object>> data=listStudent.stream()
        .filter(student -> student.getStdClass() != null) 
        .flatMap(student -> student.getStdClass().stream()) 
        .collect(Collectors.groupingBy(sc -> sc.getStudent().getStudentId())) 
        .entrySet()
        .stream()
        .map(entry -> {
            StudentClass latestClass = entry.getValue().stream()
                    .max(Comparator.comparing(StudentClass::getCreatedAt)) 
                    .orElseThrow(); 

            
            Map<String, Object> studentData = new HashMap<>();
            studentData.put("studentId", latestClass.getStudent().getStudentId());
            studentData.put("studentName", latestClass.getStudent().getStudentName());
            studentData.put("classType", latestClass.getStudentClass().getClassType());
            studentData.put("mobileNumber", latestClass.getStudent().getStudentmobileNo());
            studentData.put("studentYear", latestClass.getStudentYear());
            studentData.put("studentDisabilityType", latestClass.getStudent().getTypeofDisability());
            studentData.put("createdAt", latestClass.getCreatedAt());
            return studentData;
        })
        .collect(Collectors.toList());
	           
		model.addAttribute("students",data);	
		model.addAttribute("totalStudent", totalStudent);
		model.addAttribute("listStudent", listStudent);

		return "user/dashboard";
	}

	@GetMapping("/braille/user/createStudent")
	public String createStudent(@ModelAttribute("studentDTO") StudentDTO studentDTO, Model model,
			Authentication authentication, BindingResult result) {

		model.addAttribute("classList", classmasterService.findAll());
		return "user/createStudent";
	}

	@RequestMapping(value = "braille/user/saveStudent", method = RequestMethod.POST)
	public String saveStudent(@ModelAttribute("studentDTO") @Valid StudentDTO studentDTO, BindingResult result,
			Model model, RedirectAttributes redirect, Authentication authentication) throws Exception {
		if (result.hasErrors()) {

			return "redirect:/user/createStudent";
		} else {

			String mobileNumber = authentication.getName();
			User userdata = userService.findUserByMobileNumber(mobileNumber);

			//update set special school id here rather than user id 
			SpecialSchoolApp school = schoolappService.findByUserId(userdata.getUserId());							
			studentDTO.setSchoolId(school.getSchoolId());
			
			StudentDTO saveAll = studentappService.save(studentDTO);

			if (saveAll != null) {
				redirect.addFlashAttribute("message", " Successfully Data saved");
				model.addAttribute("message", "Data saved successfully");
				return "redirect:/braille/user/studentList";

			}
		}
		return "redirect:/braille/user/studentList";
	}

	@GetMapping("/braille/user/studentList")
	public String listStudent(Model model, Authentication authentication) {
		String mobileNumber = authentication.getName();
		User userdata = userService.findUserByMobileNumber(mobileNumber);

		SpecialSchoolApp school = schoolappService.findByUserId(userdata.getUserId());
		List<StudentMaster> studentList = studentappService.getAllStudent(school.getSchoolId());
		
		
		List<Map<String, Object>> data=studentList.stream()
		        .filter(student -> student.getStdClass() != null) 
		        .flatMap(student -> student.getStdClass().stream()) 
		        .collect(Collectors.groupingBy(sc -> sc.getStudent().getStudentId())) 
		        .entrySet()
		        .stream()
		        .map(entry -> {
		            StudentClass latestClass = entry.getValue().stream()
		                    .max(Comparator.comparing(StudentClass::getCreatedAt)) 
		                    .orElseThrow(); 

		            
		            Map<String, Object> studentData = new HashMap<>();
		            studentData.put("studentId", latestClass.getStudent().getStudentId());
		            studentData.put("studentName", latestClass.getStudent().getStudentName());
		            studentData.put("classType", latestClass.getStudentClass().getClassType());
		            studentData.put("mobileNumber", latestClass.getStudent().getStudentmobileNo());
		            studentData.put("studentYear", latestClass.getStudentYear());
		            studentData.put("studentDisabilityType", latestClass.getStudent().getTypeofDisability());
		            studentData.put("createdAt", latestClass.getCreatedAt());
		            return studentData;
		        })
		        .collect(Collectors.toList());
		
		model.addAttribute("students",data);
		return "user/studentList";
	}

//				@GetMapping("/user/studentDetails")
//				public String detailsStudent(Model model, Authentication authentication, @PathVariable Long studentId)
//				{
//					
//					List<StudentMaster> studentDetails = studentappService.getStudentById(studentId);
//				    
//					model.addAttribute("studentDetails", studentDetails);
//					
//					return "user/studentList";
//				}
//				

	@GetMapping("/braille/user/schoolBookAllocation")
	public String schoolBookAllocation(Model model, Authentication authentication) {
		String mobileNumber = authentication.getName();
		User userdata = userService.findUserByMobileNumber(mobileNumber);
		
		SpecialSchoolApp school = schoolappService.findByUserId(userdata.getUserId());
		
		List<DistributionByBPToSchoolOrder> distList = schoolDistribution.getAllBookAllocation(school.getSchoolId());

		List<Map<String, Object>> combinedData = new ArrayList<>();
		for (int i = 0; i < distList.size(); i++) {
			DistributionByBPToSchoolOrder item = distList.get(i);

			BraillePressMaster pressMaster = braillePressAppService.findBybraillpressId(item.getBraillepressId());
			Map<String, Object> data = new HashMap<>();
			data.put("orderId", item.getOrderId());
			data.put("createdAt", item.getCreatedAt());
			data.put("braillepressName", pressMaster.getBraillepressName());
			data.put("fileUploadBySchool", item.getUploadbySchool());
			data.put("disOrderEncryptedId", item.getDisOrderEncryptedId());
			combinedData.add(data);
		}

		model.addAttribute("combinedData", combinedData);

		return "user/distList";
	}

	@GetMapping("/braille/user/order/")
	public String orderInventory(Model model,CommonidDTO commonidDTO, Authentication authentication) throws Exception {
			
		
		  if (!EncryptionUtil.isValidEncryptedData(commonidDTO.getEncryptedId())) {
	            throw new IllegalArgumentException("Invalid encrypted ID");
	        }
		  else
		  {
			    Long decryptedId = EncryptionUtil.decrypt(commonidDTO.getEncryptedId());			   				
			    List<Map<String, Object>> orderList = schoolDistribution.getAllBookAllocationByOrderId(decryptedId);

				// checking file upload or not
				Boolean fileUpload = schoolDistribution.isFileUploadedBySchool(decryptedId);

				// updated by kamal
				ConfirmbySchDTO schoolconfDTO = new ConfirmbySchDTO();
				model.addAttribute("schoolconfDTO", schoolconfDTO);
				model.addAttribute("orderId", decryptedId);
				model.addAttribute("orderList", orderList);
				model.addAttribute("schoolFileUpload", fileUpload);
		  }
		
		return "user/allocationDetails";
	}

//	@GetMapping("/user/studentDetails/")
//  public String studentDetails(@RequestParam Long studentId, Model model) {
//      // Your controller logic
//    //  model.addAttribute("receivedVariable", app1stdetailsId);
//     System.out.println("Character = " + studentId);
//      
//	 model.addAttribute("studentdetails", distStudentService.findbookBystudentId(studentId));
//		
//		
//
//      return "user/studentdetails";
//  }

	@GetMapping("/braille/user/allocated/")
	public String studentDetails(@RequestParam Long studentId, Model model,Authentication authentication) {
		
		String mobileNumber = authentication.getName();
		User userdata = userService.findUserByMobileNumber(mobileNumber);
		SpecialSchoolApp school = schoolappService.findByUserId(userdata.getUserId());
		
		Map<String, Object> detailsStud = studentappService.findBystudentId(studentId);
		
		//finding distributed books to the student 
		
		List<DistributionMaster> data= distStudentService.findbookBystudentIdAndspecialschoolId(studentId, school.getSchoolId());
		List<BooksMaster> books = data.stream().map(e->e.getBookmaster()).collect(Collectors.toList());
		
		model.addAttribute("distributionBooks",books);
		model.addAttribute("studentdetails", detailsStud);

		return "user/studentdetails";
	}
	
	
	@GetMapping("/braille/user/edit/")
	public String studentDetailsEdit(@RequestParam Long studentId,@ModelAttribute("studentDTO") StudentDTO dto, Model model,Authentication authentication) {
		
		String mobileNumber = authentication.getName();
		User userdata = userService.findUserByMobileNumber(mobileNumber);
		SpecialSchoolApp school = schoolappService.findByUserId(userdata.getUserId());
		
		//finding student detail by student id and special school id 
		StudentMaster studentByschoolId = studentappService.findStudentByschoolId(studentId, school.getSchoolId());

		//converting studentDataIntoDto
		dto=convertStudentEntityToDto(studentByschoolId,dto);
		
		model.addAttribute("classList", classappService.findAll());
		model.addAttribute("studentDto", dto);
		return "user/studentdetailEdit";
	}
	
	
	@PostMapping("/braille/user/updateStudent")
	public String updateStudent(@ModelAttribute("studentDTO") StudentDTO dto,Authentication authentication,RedirectAttributes redirect) {
		
		String mobileNumber = authentication.getName();
		User userdata = userService.findUserByMobileNumber(mobileNumber);
		SpecialSchoolApp school = schoolappService.findByUserId(userdata.getUserId());
		
		//finding student detail by student id and special school id 
		StudentMaster student = studentappService.findStudentByschoolId(dto.getStudentId(), school.getSchoolId());
		
		//now putting dto data into entity 
		student=this.convertStudentDtoToEntity(dto,student);
		
		
		
		//now updating this data into database 
		StudentMaster saveAll = studentappService.updateStudentDetail(dto,student);
		
		if (saveAll != null) {
			redirect.addFlashAttribute("message", "Student Updated Successfully !!!!!!");
			return "redirect:/braille/user/studentList";
		}
		return "redirect:/braille/user/studentList";
	}
	
	
	private StudentMaster convertStudentDtoToEntity(StudentDTO dto, StudentMaster studentByschoolId) {
		
		studentByschoolId.setStudentaadhaarNo(dto.getStudentaadhaarNo());
		studentByschoolId.setStudentName(dto.getStudentName());
		studentByschoolId.setStudentmobileNo(dto.getStudentmobileNo());
		studentByschoolId.setTypeofDisability(dto.getTypeofDisability());
		studentByschoolId.setStudentDob(dto.getStudentDob());
		studentByschoolId.setStudentUDID(dto.getStudentUDID());
		//getting class master by class id
		//studentByschoolId.setStudentClass(classmasterService.findByClassId(dto.getClassId()));
		//studentByschoolId.setStudentYear(dto.getStudentYear());
		
		return studentByschoolId;
	}

	private StudentDTO convertStudentEntityToDto(StudentMaster student,StudentDTO dto) {
	
		dto.setStudentaadhaarNo(student.getStudentaadhaarNo());
		dto.setStudentName(student.getStudentName());
		dto.setStudentmobileNo(student.getStudentmobileNo());
		dto.setStudentspecialschoolId(student.getSchoolId());
		dto.setTypeofDisability(student.getTypeofDisability());
		dto.setStudentDob(student.getStudentDob());
		dto.setStudentUDID(student.getStudentUDID());
		
		//getting class master by class id
		ClassMaster latestClass = student.getStdClass().stream()
		            .max(Comparator.comparing(StudentClass::getCreatedAt)) 
		            .orElse(null).getStudentClass();

		dto.setClassId(latestClass.getClassId());
		dto.setStudentYear(student.getStudentYear());
		
      return dto;
	}

	@RequestMapping(value = "braille/user/save-dist-pdf", method = RequestMethod.POST)
	public String confirAllocation(@ModelAttribute("confirmbySchDTO") ConfirmbySchDTO confirmbyschDTO,
			@RequestParam("orderId") String orderId, RedirectAttributes redirect) throws IOException {

		MultipartFile f1 = confirmbyschDTO.getConfirmbyschupload_path();
		Date currentDate = Calendar.getInstance().getTime();
		SimpleDateFormat sf = new SimpleDateFormat("yyMMddhhmmss");
		String dateMonth = sf.format(currentDate);
		String fileNo = "FRH-".concat(dateMonth);

		String fileName1 = StringUtils.cleanPath(fileNo + "_" + f1.getOriginalFilename().trim().replaceAll(" ", "_"));

		confirmbyschDTO.setConfirmbyschupload(fileName1);

		String uploadDir=keys.getFileUploadSchool();
		
		FileUploadUtil.saveFile(uploadDir, fileName1, f1);

		ConfirmbySchDTO saveAll = schoolDistribution.savePDFSchoolForm(confirmbyschDTO, orderId);

		if (saveAll != null) {
			redirect.addFlashAttribute("message", " Successfully Data saved ");
			// model.addAttribute("message", "Data saved successfully");
		}
		return "user/dashboard";
	}

	// create by:- kamal
	// pdf file view code
	// date:- 07-08-2024
	@GetMapping("/braille/user/view/{filename}")
	public ResponseEntity<Resource> viewFile(@PathVariable String filename) throws IOException {

		//getting file uploading path form application file 
		String filePath=keys.getFileUploadSchool();
    
		File file = new File(filePath + filename);
		if (file.exists()) {

			Resource resource = new FileSystemResource(file);
			String contentType = "application/pdf";

			return ResponseEntity.ok().contentType(MediaType.parseMediaType(contentType))
					.header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + filename + "\"").body(resource);
		} else {
			return ResponseEntity.notFound().build();
		}
	}


	//handling request for school book inventory
	@GetMapping("/braille/user/schoolBookInventory")
	public String schoolBookInventory(Model model,Authentication authentication) {
		
		String mobileNumber = authentication.getName();
		User userdata = userService.findUserByMobileNumber(mobileNumber);
		Long userId=userdata.getUserId();    	
    	SpecialSchoolApp school = schoolappService.findByUserId(userId);
		
		//fetching data from database and filtering data by particular school
		List<BookInventory> collect = bookInventoryService.getAllBookInventory().stream().filter(e -> e.getSpecialschoolId() != null && e.getSpecialschoolId().equals(school.getSchoolId())).collect(Collectors.toList());
		
		//find books name by books id 
		//List<String> booksName=collect.stream().map(e->booksRepo.findByBookId(e.getBookId())).map(e->e.get().getBookName()).collect(Collectors.toList());
		
		Map<Long, String> bookNamesMap = collect.stream()
			    .collect(Collectors.toMap(
			        BookInventory::getBookId,  
			        e -> booksRepo.findByBookId(e.getBookId()).map(BooksMaster::getBookName).orElse("")  
			    ));
		
		Map<Long, String> bookClassMap = collect.stream()
			    .collect(Collectors.toMap(
			        BookInventory::getBookId,  
			        e -> booksRepo.findByBookId(e.getBookId()).map(BooksMaster::getBookClass).orElse("")  
			    ));
		
		model.addAttribute("bookInventory",collect);
		model.addAttribute("bookNamesMap",bookNamesMap);
		model.addAttribute("bookClassMap",bookClassMap);
		return "user/bookInventory";
	}
	
	
	//method to handle requests by school to braille press 
	@GetMapping("/braille/user/booksRequestToBraillePress")
	public String BooksRequestToBraillePress(Model model,Authentication authentication,@ModelAttribute("bookrequestbyschooldto")BooksRequestToBraillePressDto bookRequestToBraillePressDto, BindingResult result, RedirectAttributes redirect) {
		
		String mobileNumber = authentication.getName();
		User userdata = userService.findUserByMobileNumber(mobileNumber);
		
		model.addAttribute("brailleMaster", braillePressAppService.findAll());
		model.addAttribute("classList", appService.findAll());
		model.addAttribute("schoollist", schoolappService.findAll());
		

		return "user/booksRequestToBraillePress";
	}
	
	
	@RequestMapping(value = "/braille/user/save-booksRequestToBraille", method = RequestMethod.POST)
	public String savedistbookbyPress(@ModelAttribute("bookrequestbyschooldto")BooksRequestToBraillePressDto bookRequestToBraillePressDto, BindingResult result, RedirectAttributes redirect, Model model, HttpSession session, HttpServletRequest request,
			HttpServletResponse respose, Authentication authentication) throws IOException
	{
		
		String mobileNumber = authentication.getName();
		User userdata = userService.findUserByMobileNumber(mobileNumber);
		SpecialSchoolApp school = schoolappService.findByUserId(userdata.getUserId());

		MultipartFile f1 = bookRequestToBraillePressDto.getDisupload_path1();

		Date currentDate = Calendar.getInstance().getTime();
		SimpleDateFormat sf = new SimpleDateFormat("yyMMddhhmmss");
		String dateMonth = sf.format(currentDate);
		String fileNo = "FRH-".concat(dateMonth);

		String fileName1 = StringUtils.cleanPath(fileNo + "_" + f1.getOriginalFilename().trim().replaceAll(" ", "_"));
		bookRequestToBraillePressDto.setDisupload(fileName1);

		FileUploadUtil.saveFile(keys.getFileUploadSchool(), fileName1, f1);
		
		BooksRequestToBraillePressDto saveAll= booksRequestBySchoolToBraillePressService.saveForm(bookRequestToBraillePressDto,school);
		
		if (saveAll != null) {
			redirect.addFlashAttribute("message", " Books Request Send Successfully !!!!!!!!");
			return "redirect:/braille/user/dashboard";
		}
		
		return "redirect:/braille/user/dashboard";
	}
	
	
	
	

}
