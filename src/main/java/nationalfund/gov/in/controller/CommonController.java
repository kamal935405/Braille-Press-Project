package nationalfund.gov.in.controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import nationalfund.gov.in.dto.UserDto;
import nationalfund.gov.in.model.User;

import nationalfund.gov.in.service.UserService;
import nationalfund.gov.in.utils.CaptchaService;
import nationalfund.gov.in.utils.CaptchaService.Captcha;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;


@Controller
public class CommonController {
	
	@Autowired
	private UserService userService;
	
	@Autowired
	private CaptchaService captchaService;
	
	 
	 
	@GetMapping("/")
	public String HomePage(HttpSession session,Model model)
	{
		Captcha captcha = captchaService.generateCaptcha();
		model.addAttribute("captchaQuestion", captcha.getQuestion());
		session.setAttribute("captchaAnswer", captcha.getAnswer());
		return "index";
	}
	
	
	@GetMapping("/login")
	public String login() {
		return "page-login";
	}
	 
	
	@GetMapping("/admindashboard")
	public String DashboardPage()
	{
		return "index";
	}
	
	
	@GetMapping("/user/createspecialschool#finish")
	public String UserDashboardPagdde()
	{
		return "indexdd";
	}
	
	@GetMapping("/aboutus")
	public String HomeAboutus()
	{
		return "aboutus";
	}
	
	@GetMapping("/instrcution")
	public String Homeinstruction()
	{
		return "instruction";
	}
	
    
	@GetMapping("/registration")
	public String Userregisteration(Model model)
	{
		 UserDto user = new UserDto();
         model.addAttribute("user", user);	
         model.addAttribute("type1", "sdfd");	
		return "page-register";
	}
	
	@GetMapping("/registrationind")
	public String Userregisterationind(Model model)
	{
		 UserDto user = new UserDto();
         model.addAttribute("user", user);	
         model.addAttribute("type1", "sdfd");	
		return "regiration_individual";
	}
	
	@GetMapping("/forget-password")
	public String UserForgetPassword(Model model)
	{
		 UserDto user = new UserDto();
         model.addAttribute("user", user);	
         model.addAttribute("type1", "sdfd");	
		return "user/forget-password";
	}
	
	
	@PostMapping("/registration/save")
    public String registration(@Valid @ModelAttribute("user") UserDto userDto,
                               BindingResult result,
                               Model model){
		
		 
        User existingUser = userService.findUserByEmail(userDto.getEmail());
        
        
        if(existingUser != null && existingUser.getEmail() != null && !existingUser.getEmail().isEmpty()){
            result.rejectValue("email", null,
                    "There is already an account registered with the same email");
            return "redirect:/registration?error";
        }

       
        userService.saveUser(userDto);
        return "redirect:/registration?success";
    }
	
	
	 @RequestMapping(value="/confirm-account", method= {RequestMethod.GET, RequestMethod.POST})
	    public ResponseEntity<?> confirmUserAccount(@RequestParam("token")String confirmationToken) {
	        return userService.confirmEmail(confirmationToken);
	    }
	 
//	 @GetMapping("/generateOTp2")
//	 public void generateOtp2() throws IOException
//	 {
//		 
//		 
//		 OkHttpClient client = new OkHttpClient();
//
//	        String url = "https://smsgw.sms.gov.in/failsafe/MLink";
//
//	        String data = "username=udipwd.sms&pin=K%21HguQA%252h&mnumber=919211239950&message=5555+is+OTP+for+login/registration+in+DEPwD+scheme.&signature=DEPWDB&dlt_entity_id=1101430490000045360&dlt_template_id=1107172863880729885";
//
//	        RequestBody body = RequestBody.create(
//	            data, MediaType.parse("text/plain; charset=utf-8")
//	        );
//
//	        Request request = new Request.Builder()
//	            .url(url)
//	            .post(body)
//	            .addHeader("Accept", "application/json")
//	            .addHeader("Content-Type", "text/plain")
//	            .build();
//
//	        try (Response response = client.newCall(request).execute()) {
//	            if (response.isSuccessful()) {
//	                System.out.println("Response Code: " + response.code());
//	                System.out.println("Response Body: " + response.body().string());
//	            } else {
//	                System.out.println("Error: " + response.code() + " " + response.message());
//	            }
//	        }
//	    }
//		 String username="udipwd.sms";
//		 String pin="K!HguQA%2h";
////		 String pin="K%21HguQA%252h";
//		 String message="5555+is+OTP+for+login/registration+in+DEPwD+scheme.";
//		 String mnumber="919211239950";
//		 String signature="DEPWDB";
//		 String dlt_entity_id="1101430490000045360";
//		 String dlt_template_id="1107172863880729885";
//		 
//		 
//		 // Initialize OkHttpClient
//	        OkHttpClient client = new OkHttpClient.Builder().build();
//
//	        // Prepare request body using Multipart Form data
//	        MultipartBody body = new MultipartBody.Builder()
//	                .setType(MultipartBody.FORM)
//	                .addFormDataPart("username", username)
//	                .addFormDataPart("pin", pin) 
//	                .addFormDataPart("message", message) 
//	                .addFormDataPart("mnumber", mnumber) 
//	                .addFormDataPart("signature", signature) 
//	                .addFormDataPart("dlt_entity_id", dlt_entity_id) 
//	                .addFormDataPart("dlt_template_id", dlt_template_id) 
//	                .build();
//
//	        // Build the request with headers and URL
//	        Request request = new Request.Builder()
//	        		  .url("https://smsgw.sms.gov.in/failsafe/MLink")
//	        		  .method("POST", body)
//	        		  .build();
//	        	        
//	        try {
//	            // Execute the request and get the response
//	            Response response = client.newCall(request).execute();
//
//	            // Check if the response is successful
//	            if (response.isSuccessful()) {
//	                // Convert response body to String
//	                String responseBody = response.body().string();
//
//	                // Return success response
//	                return ResponseEntity.ok(responseBody);
//	            } else {
//	                // Return error response based on response code
//	                return ResponseEntity.status(response.code()).body("Error fetching data: " + response.message());
//	            }
//	        } catch (IOException e) {
//	            // Handle exceptions
//	            return ResponseEntity.status(500).body("An error occurred: " + e.getMessage());
//	        }
	 
		
			 
//		 }
//	        URL url = new URL("https://smsgw.sms.gov.in/failsafe/MLink");
//	        HttpURLConnection http = (HttpURLConnection) url.openConnection();
//	        http.setRequestMethod("POST");
//	        http.setDoOutput(true);
//	        http.setRequestProperty("Accept", "application/json");
//	        http.setRequestProperty("Content-Type", "application/x-www-form-urlencoded"); // Updated
//	        
//	        // Prepare data
//	        String data = "username=udipwd.sms&pin=K%21HguQA%252h&mnumber=919211239950&message=5555+is+OTP+for+login/registration+in+DEPwD+scheme.&signature=DEPWDB&dlt_entity_id=1101430490000045360&dlt_template_id=1107172863880729885";
//	       
//	        byte[] out = data.getBytes(StandardCharsets.UTF_8);
//	        
//	        // Send request
//	        try (OutputStream stream = http.getOutputStream()) {
//	            stream.write(out);
//	        }
//
//	        // Read the response
//	        int responseCode = http.getResponseCode();
//	        String responseMessage = http.getResponseMessage();
//	        System.out.println(responseCode + " " + responseMessage);
//
//	        // Optional: Read response body
//	        try (BufferedReader in = new BufferedReader(new InputStreamReader(http.getInputStream()))) {
//	            String line;
//	            StringBuilder content = new StringBuilder();
//	            while ((line = in.readLine()) != null) {
//	                content.append(line);
//	            }
//	            System.out.println("Response Body: " + content.toString());
//	        }
//
//	        http.disconnect();
//	    }
	 
	 @ResponseBody
	 @GetMapping("/braille/generateOtp2")
		public ResponseEntity<String> generateOtp(@RequestParam String mobileNo) throws IOException {
		
			// checking mobile no exist in user table
			if (userService.checkUserExistByMobileNo(mobileNo)) {
				// generating four digit random otp code
		
			    
				 String username="udipwd.sms";
				 String pin="K%21HguQA%252h";
				 String message="5555+is+OTP+for+login/registration+in+DEPwD+scheme.";
				 String mnumber="919211239950";
				 String signature="DEPWDB";
				 String dlt_entity_id="1101430490000045360";
				 String dlt_template_id="1107172863880729885";
				 
				 
				 // Initialize OkHttpClient
			        OkHttpClient client = new OkHttpClient.Builder().build();
		
			        // Prepare request body using Multipart Form data
			        MultipartBody body = new MultipartBody.Builder()
			                .setType(MultipartBody.FORM)
			                .addFormDataPart("username", username)
			                .addFormDataPart("pin", pin) 
			                .addFormDataPart("message", message) 
			                .addFormDataPart("mnumber", mnumber) 
			                .addFormDataPart("signature", signature) 
			                .addFormDataPart("dlt_entity_id", dlt_entity_id) 
			                .addFormDataPart("dlt_template_id", dlt_template_id) 
			                .build();
		
			        // Build the request with headers and URL
			        Request request = new Request.Builder()
			        		  .url("https://smsgw.sms.gov.in/failsafe/MLink")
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
			        } catch (IOException e) {
			            // Handle exceptions
			            return ResponseEntity.status(500).body("An error occurred: " + e.getMessage());
			        }
			 
			
				
				
				
//				  try {
//					  System.out.println("hello2");
//			            // Set up the URL and connection
//			            URL url = new URL("https://smsgw.sms.gov.in/failsafe/MLink");
//			            HttpURLConnection http = (HttpURLConnection) url.openConnection();
//			            http.setRequestMethod("POST");
//			            http.setDoOutput(true);
//			            http.setRequestProperty("Accept", "application/json");
//			            http.setRequestProperty("Content-Type", "application/x-www-form-urlencoded"); // Changed Content-Type to match form data
	//
//			            // Data to send in the POST request
//			            String data = "username=udipwd.sms&pin=K%21HguQA%252h&message=5555+is+OTP+for+login/registration+in+DEPwD+scheme."
//			                        + "&mnumber=919211239950&signature=DEPWDB&dlt_entity_id=1101430490000045360"
//			                        + "&dlt_template_id=1107172863880729885";
//			            
//			            byte[] out = data.getBytes(StandardCharsets.UTF_8);
	//
//			            // Write the request
//			            try (OutputStream stream = http.getOutputStream()) {
//			                stream.write(out);
//			            }
	//
//			            // Capture the response code
//			            int responseCode = http.getResponseCode();
//			            String responseMessage = http.getResponseMessage();
	//
//			            // Log the response code and message
//			            System.out.println(responseCode + " " + responseMessage);
	//
//			            // Handle the response based on the response code
//			            if (responseCode >= 200 && responseCode < 300) {
//			                // Success: Read response body
//			                try (BufferedReader in = new BufferedReader(new InputStreamReader(http.getInputStream()))) {
//			                    String inputLine;
//			                    StringBuilder response = new StringBuilder();
//			                    while ((inputLine = in.readLine()) != null) {
//			                        response.append(inputLine);
//			                    }
//			                    // Print success response
//			                    System.out.println("Response: " + response.toString());
//			                }
//			            } else {
//			                // Error: Read error stream
//			                try (BufferedReader in = new BufferedReader(new InputStreamReader(http.getErrorStream()))) {
//			                    String inputLine;
//			                    StringBuilder errorResponse = new StringBuilder();
//			                    while ((inputLine = in.readLine()) != null) {
//			                        errorResponse.append(inputLine);
//			                    }
//			                    // Print error response
//			                    System.out.println("Error Response: " + errorResponse.toString());
//			                }
//			            }
//			        } catch (IOException e) {
//			            // Log any IO exceptions (e.g., issues with the connection)
//			            e.printStackTrace();
//			        }
				
		}	
		 else {
				
			}
			return null;

		}
	 }
	 
	 

