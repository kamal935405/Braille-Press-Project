package nationalfund.gov.in.controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import nationalfund.gov.in.model.Otp;
import nationalfund.gov.in.model.User;
import nationalfund.gov.in.service.OtpService;
import nationalfund.gov.in.service.UserService;

@RestController
public class OtpController {
	
	 @Autowired
	 private UserService userService;
	 

	 @Autowired
	 private OtpService otpService;
	
	
		@GetMapping("/braille/generateOtp")
		public ResponseEntity<Map<String, String>> generateOtp(@RequestParam String mobileNo) throws IOException {
			Map<String, String> response = new HashMap<>();
			if (userService.checkUserExistByMobileNo(mobileNo)) {

				// Generating four-digit random OTP code
				int otpCode = this.generateFourDigitCode();

				// Storing OTP
				this.storeOtp(mobileNo, otpCode);

				String otpMessage = "Your OTP code is " + otpCode;

				try {
					/*
					 * // String baseURL //
					 * ="https://smsgw.sms.gov.in/failsafe/HttpLink?username=depwd.sms&pin=De%40Pw%23789&";
					 * String command =
					 * "curl -k https://164.100.14.211/failsafe/MLink?username=udipwd.sms&pin=K%21HguQA%252h&message="
					 * + otpCode + "+is+OTP+for+login/registration+in+DEPwD+scheme.&mnumber=91" +
					 * mobileNo +
					 * "&signature=DEPWDB&dlt_entity_id=1101430490000045360&dlt_template_id=1107172863880729885";
					 * Process process = Runtime.getRuntime().exec(command);
					 */
				} catch (Exception e) {
					e.printStackTrace();

				}

				response.put("message", "OTP generated and stored. Please check your mobile.");
				response.put("otp", String.valueOf(otpCode)); // Include OTP in the response
				return ResponseEntity.ok(response);
			} else {
				response.put("message", "This is not a registered number.");
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
			}

		}
		
			
			
			
//			  try {
//				  System.out.println("hello2");
//		            // Set up the URL and connection
//		            URL url = new URL("https://smsgw.sms.gov.in/failsafe/MLink");
//		            HttpURLConnection http = (HttpURLConnection) url.openConnection();
//		            http.setRequestMethod("POST");
//		            http.setDoOutput(true);
//		            http.setRequestProperty("Accept", "application/json");
//		            http.setRequestProperty("Content-Type", "application/x-www-form-urlencoded"); // Changed Content-Type to match form data
//
//		            // Data to send in the POST request
//		            String data = "username=udipwd.sms&pin=K%21HguQA%252h&message=5555+is+OTP+for+login/registration+in+DEPwD+scheme."
//		                        + "&mnumber=919211239950&signature=DEPWDB&dlt_entity_id=1101430490000045360"
//		                        + "&dlt_template_id=1107172863880729885";
//		            
//		            byte[] out = data.getBytes(StandardCharsets.UTF_8);
//
//		            // Write the request
//		            try (OutputStream stream = http.getOutputStream()) {
//		                stream.write(out);
//		            }
//
//		            // Capture the response code
//		            int responseCode = http.getResponseCode();
//		            String responseMessage = http.getResponseMessage();
//
//		            // Log the response code and message
//		            System.out.println(responseCode + " " + responseMessage);
//
//		            // Handle the response based on the response code
//		            if (responseCode >= 200 && responseCode < 300) {
//		                // Success: Read response body
//		                try (BufferedReader in = new BufferedReader(new InputStreamReader(http.getInputStream()))) {
//		                    String inputLine;
//		                    StringBuilder response = new StringBuilder();
//		                    while ((inputLine = in.readLine()) != null) {
//		                        response.append(inputLine);
//		                    }
//		                    // Print success response
//		                    System.out.println("Response: " + response.toString());
//		                }
//		            } else {
//		                // Error: Read error stream
//		                try (BufferedReader in = new BufferedReader(new InputStreamReader(http.getErrorStream()))) {
//		                    String inputLine;
//		                    StringBuilder errorResponse = new StringBuilder();
//		                    while ((inputLine = in.readLine()) != null) {
//		                        errorResponse.append(inputLine);
//		                    }
//		                    // Print error response
//		                    System.out.println("Error Response: " + errorResponse.toString());
//		                }
//		            }
//		        } catch (IOException e) {
//		            // Log any IO exceptions (e.g., issues with the connection)
//		            e.printStackTrace();
//		        }
			

	
	
	 public static int generateFourDigitCode() {
	        Random random = new Random();
	        return 1000 + random.nextInt(9000);
	    }
	 
	 
		public void storeOtp(String mobileNo, int otpCode) {
			
			 // Check if OTP already exists for the given mobile number
		    Otp otp = otpService.findOtpByMobileNumber(mobileNo);
		    System.out.println(otpCode);
		    
		    if (otp != null) {
		        // OTP exists, update the existing record
		        otp.setOtp(otpCode);
		        otp.setExpiryTime(LocalDateTime.now().plusMinutes(5));
		        otpService.saveOtp(otp);
		    } else {
		        // OTP does not exist, create a new record
		        Otp newOtp = new Otp();
		        newOtp.setMobileNumber(mobileNo);
		        newOtp.setOtp(otpCode);
		        newOtp.setExpiryTime(LocalDateTime.now().plusMinutes(5));
		        otpService.saveOtp(newOtp);
		    }		
			
		}
	
}