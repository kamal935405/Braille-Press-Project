package nationalfund.gov.in.usercontroller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import jakarta.servlet.http.HttpSession;
import jakarta.transaction.Transactional;
import nationalfund.gov.in.dto.StudentDTO;
import nationalfund.gov.in.dto.StudentDTOAjax;
import nationalfund.gov.in.model.AjaxResponse;
import nationalfund.gov.in.model.BookInventory;
import nationalfund.gov.in.model.BooksMaster;
import nationalfund.gov.in.model.BooksRequestBySchoolToBraillePress;
import nationalfund.gov.in.model.DistributionMaster;
import nationalfund.gov.in.model.DistrictMaster;
import nationalfund.gov.in.model.SpecialSchoolApp;
import nationalfund.gov.in.model.StudentMaster;
import nationalfund.gov.in.model.User;
import nationalfund.gov.in.repository.BookAppRepository;
import nationalfund.gov.in.repository.BookInventoryRepository;
import nationalfund.gov.in.repository.BooksRequestBySchoolToBraillePressRepository;
import nationalfund.gov.in.repository.BooksRequestToBraillePressRepository;
import nationalfund.gov.in.repository.DistrictMasterRepository;
import nationalfund.gov.in.repository.SchoolAppRepository;
import nationalfund.gov.in.repository.StudentRepository;
import nationalfund.gov.in.service.DistStudentService;
import nationalfund.gov.in.service.SchoolAppService;
import nationalfund.gov.in.service.StudentAppService;
import nationalfund.gov.in.service.UserService;
import nationalfund.gov.in.utils.CaptchaService;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;



@RestController
@RequestMapping("/braille")
public class userAjaxController {
	
	@Autowired StudentRepository studentRepository;
	
	@Autowired SchoolAppService schoolappService;
	
	@Autowired BooksRequestToBraillePressRepository booksRequestToBraillePressRepository;
	
	
	@Autowired
	private BookInventoryRepository bookInventoryRepository;
	
	
	@Autowired
	private DistrictMasterRepository districtmasterRepository;
	
	@Autowired
	private UserService userService;
	
	@Autowired
	private StudentAppService studentappService;
	
	@Autowired
	private SchoolAppRepository schoolappRepository;
	
	@Autowired
	private BookAppRepository bookappRepository;
	
	@Autowired
    private RestTemplate restTemplate;
	
	@Autowired
	private DistStudentService distStudentService;
	
	@Autowired
	private CaptchaService captchaService;
	
	
	    @GetMapping("/braille/user/updateBooksByStudent/{studentId}")
	    public int[] updateBooksByStudent(@PathVariable Long studentId,Authentication authentication) {
	    	
	    	//finding school id 
	    	String mobileNumber = authentication.getName();
			User userdata = userService.findUserByMobileNumber(mobileNumber);		
	    	Long userId=userdata.getUserId();    	
	    	SpecialSchoolApp school = schoolappService.findByUserId(userId);
	    	
	    	//now finding distribution books details by special school id and student id 
	    	List<DistributionMaster> data= distStudentService.findbookBystudentIdAndspecialschoolId(studentId, school.getSchoolId());
	    	return  data.stream().map(e->e.getBookmaster()).map(e->e.getBookId()).mapToInt(Long::intValue).toArray();
	    	
	    }
	

	
	@GetMapping("/braille/user/userbyclass/{classid}")
	  public AjaxResponse fetchArrays(@PathVariable Long classid, Model model, Authentication authentication)
	{
		    
		String mobileNumber = authentication.getName();
		User userdata = userService.findUserByMobileNumber(mobileNumber);
	
    	Long userId=userdata.getUserId();    	
    	SpecialSchoolApp school = schoolappService.findByUserId(userId);
    	 List<Object[]> rawResults = studentRepository.findStudentBystudentClass(classid,  school.getSchoolId());
    	    List<StudentDTOAjax> students = new ArrayList<>();
            for (Object[] result : rawResults) {
            	StudentDTOAjax studentDTOajax = new StudentDTOAjax(
                    (Long) result[0],
                    (String) result[1]
                );
                students.add(studentDTOajax);
            }
            
   	    
    	List<StudentDTOAjax> array1= students;
  
    	List<BookInventory> bySpecialschoolId = bookInventoryRepository.findBySpecialschoolId(school.getSchoolId());  
    	    
    	
    	List<Long> bookIds = bySpecialschoolId.stream()
    		    .filter(bookInventory -> bookInventory.getBalanceInventory() > 0)  
    		    .map(BookInventory::getBookId)  
    		    .collect(Collectors.toList());


    	List<BooksMaster> array2 = bookappRepository.findBookBystudentClass(classid).stream()
    		    .filter(book -> bookIds.contains(book.getBookId()))  
    		    .collect(Collectors.toList()); 
		
		return new AjaxResponse(array1, array2);
		
	}
	
	@GetMapping("/braille/braille/user/userbyclass/{classid}")
	  public AjaxResponse fetchArray2s(@PathVariable Long classid, Model model, Authentication authentication)
	{
		    
		String mobileNumber = authentication.getName();
		User userdata = userService.findUserByMobileNumber(mobileNumber);
  	    Long userId=userdata.getUserId();
  	
  	    SpecialSchoolApp school = schoolappService.findByUserId(userId);

  	   List<Object[]> rawResults = studentRepository.findStudentBystudentClass(classid,  school.getSchoolId());
  	    
  	    List<StudentDTOAjax> students = new ArrayList<>();
          for (Object[] result : rawResults) {
          	StudentDTOAjax studentDTOajax = new StudentDTOAjax(
                  (Long) result[0],
                  (String) result[1]
              );
              students.add(studentDTOajax);
          }
 
  	    List<StudentDTOAjax> array1= students;

  
  	 List<BooksMaster> array2 = bookappRepository.findBookBystudentClass(classid);
       
		
		return new AjaxResponse(array1, array2);
		
	}
	
	@GetMapping("/braille/individualuser/bookbyLanaguage/{language}/{classid}")
	List<BooksMaster> distfind(@PathVariable String language, @PathVariable String classid, Model model)
	{
			return  bookappRepository.findBookBybookLanguage(language, classid);	
	}
	
	@GetMapping("/braille/individualuser/byState/{stateid}")
	List<DistrictMaster> distfind(@PathVariable Long stateid, Model model)
	{
			return districtmasterRepository.getListBystatelgdCode(stateid);
		
	}
	
	@GetMapping("/braille/braille/api/byState/{stateid}")
	List<DistrictMaster> distfind2(@PathVariable Long stateid, Model model)
	{
			return districtmasterRepository.getListBystatelgdCode(stateid);
		
	}

	
	
	@GetMapping("/braille/individualuser/bydistrictCode/{districtid}")
	List<SpecialSchoolApp> schoolFind(@PathVariable Long districtid, Model model)
	{
			
			return schoolappRepository.getListBySchoolDistrictId2(districtid);
		
	}
	
	
	
	// creating method to handle student
	@PostMapping("braille/user/getStudentDataByUdidNoAndDod")
	public ResponseEntity<?> getStudentDataByUdidNoAndDod(@RequestBody StudentDTO studentRequest) {

		// Extract UDID and DOB from the request
					String udid = studentRequest.getStudentUDID();
				

					String dob = studentRequest.getStudentDob();
					
				    StudentMaster studentudid = studentRepository.findBystudentUDID(udid);
		            if (studentudid == null) {

					 // Initialize OkHttpClient
			        OkHttpClient client = new OkHttpClient.Builder().build();

			        // Prepare request body using Multipart Form data
			        MultipartBody body = new MultipartBody.Builder()
			                .setType(MultipartBody.FORM)
			                .addFormDataPart("udid", udid)
			                .addFormDataPart("dob", dob) 
			                .build();

			        // Build the request with headers and URL
			        Request request = new Request.Builder()
			        		  .url("https://www.swavlambancard.gov.in/api/getApplicationInformation/")
			        		  .method("POST", body)
			        		  .build();
			   
			        try {
			        	
			            // Execute the request and get the response
			          
			            	Response response = client.newCall(request).execute();
			            	

			            // Check if the response is successful
			            if (response.isSuccessful()) {
			            	
			                // Convert response body to String
			                String responseBody = response.body().string();

			                // Return success response
			                return ResponseEntity.ok(responseBody);
			            } else {
			                // Return error response based on response code
			                return ResponseEntity.status(response.code()).body("Error fetching data: " + response.message());
			            }
			            }
			       
			            catch (IOException e) {
			            // Handle exceptions
			            return ResponseEntity.status(500).body("An error occurred: " + e.getMessage());
			        }
				} else
		        {
		        	 // replace 200 with desired HTTP status code
					 

					Map<String, String> responseBody = new HashMap<>();
				    responseBody.put("message", "already exist");

				    return ResponseEntity.ok(responseBody);
		        }

	}
	// creating method to handle student
		@PostMapping("braille/braille/user/getStudentDataByUdidNoAndDod")
		public ResponseEntity<?> getStudentDataByUdidNoAndDod2(@RequestBody StudentDTO studentRequest) {

			// Extract UDID and DOB from the request
			String udid = studentRequest.getStudentUDID();
		

			String dob = studentRequest.getStudentDob();
			
		    StudentMaster studentudid = studentRepository.findBystudentUDID(udid);
            if (studentudid == null) {

			 // Initialize OkHttpClient
	        OkHttpClient client = new OkHttpClient.Builder().build();

	        // Prepare request body using Multipart Form data
	        MultipartBody body = new MultipartBody.Builder()
	                .setType(MultipartBody.FORM)
	                .addFormDataPart("udid", udid)
	                .addFormDataPart("dob", dob) 
	                .build();

	        // Build the request with headers and URL
	        Request request = new Request.Builder()
	        		  .url("https://www.swavlambancard.gov.in/api/getApplicationInformation/")
	        		  .method("POST", body)
	        		  .build();
	   
	        try {
	        	
	            // Execute the request and get the response
	          
	            	Response response = client.newCall(request).execute();
	            	

	            // Check if the response is successful
	            if (response.isSuccessful()) {
	            	
	                // Convert response body to String
	                String responseBody = response.body().string();

	                // Return success response
	                return ResponseEntity.ok(responseBody);
	            } else {
	                // Return error response based on response code
	                return ResponseEntity.status(response.code()).body("Error fetching data: " + response.message());
	            }
	            }
	       
	            catch (IOException e) {
	            // Handle exceptions
	            return ResponseEntity.status(500).body("An error occurred: " + e.getMessage());
	        }
		} else
        {
        	 // replace 200 with desired HTTP status code
			 

			Map<String, String> responseBody = new HashMap<>();
		    responseBody.put("message", "already exist");

		    return ResponseEntity.ok(responseBody);
        }

		}
	

	
	@GetMapping("/braille/braille/individualuser/bookbyLanaguage/{language}/{classid}")
	List<BooksMaster> distfind2(@PathVariable String language, @PathVariable String classid, Model model)
	{
		    List<BooksMaster> bookBybookLanguage = bookappRepository.findBookBybookLanguage(language, classid);
			return  bookBybookLanguage;	
	}
	
	
	
	@GetMapping("/braille/checkMobileNumberAndOtpAnswer/{mobileNumber}/{otpAnswer}")
	public String checkMobileNumberAndOtpAnswer(HttpSession session,@PathVariable String mobileNumber, @PathVariable String otpAnswer, Model model)
	{
		int correctAnswer = (int) session.getAttribute("captchaAnswer");
		int providedAnswer= Integer.parseInt(otpAnswer);
		
		//validating otp
		if (!captchaService.validateCaptcha(providedAnswer, correctAnswer)) {
			return "Captcha Invalid";
		}
		
		//checking mobileNumber
		if(!userService.checkUserExistByMobileNo(mobileNumber)) {
			return "mobile number not register";
		}
		
		return "true";
	}
        
}
