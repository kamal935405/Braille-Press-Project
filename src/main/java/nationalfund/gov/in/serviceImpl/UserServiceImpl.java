package nationalfund.gov.in.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import nationalfund.gov.in.dto.UserDto;
import nationalfund.gov.in.model.ConfirmationToken;
import nationalfund.gov.in.model.User;
import nationalfund.gov.in.repository.ConfirmationTokenRepository;
import nationalfund.gov.in.repository.UserRepository;
import nationalfund.gov.in.service.EmailService;
import nationalfund.gov.in.service.UserService;


@Service
public class UserServiceImpl implements UserService {

	 private UserRepository userRepository;
	 private PasswordEncoder passwordEncoder;
	 
	 @Autowired
     ConfirmationTokenRepository confirmationTokenRepository;
	 
	 @Autowired
     EmailService emailService;

	    public UserServiceImpl(UserRepository userRepository,
	                           PasswordEncoder passwordEncoder) {
	        this.userRepository = userRepository;
	        this.passwordEncoder = passwordEncoder;
	    }

	    @Override
	    public void saveUser(UserDto userDto) {
	        User user = new User();
	        user.setEmail(userDto.getEmail());
	        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
	        user.setNameofOrganisation(userDto.getNameofOrganisation() + " ");
	        user.setNameofApplicant(userDto.getNameofApplicant() + " ");
	        user.setRegistrationNumber(userDto.getRegistrationNumber() + " ");
	        user.setDisabilityType(userDto.getDisabilityType());
	        user.setDisabilityPercentage(userDto.getDisabilityPercentage());
	        user.setType(userDto.getType() + " ");
	       
	        // encrypt the password using spring security
	       

	        userRepository.save(user);
	    }

	    @Override
	    public User findUserByEmail(String email) {
	        
	    	return userRepository.findUserByEmail(email);
	    }

		@Override
		public List<UserDto> findAllUsers() {
			// TODO Auto-generated method stub
			return null;
		}

		
		 @Override
		    public ResponseEntity<?> saveUser2(User user) {

		        if (userRepository.existsByEmail(user.getEmail())) {
		            return ResponseEntity.badRequest().body("Error: Email is already in use!");
		        }

		        userRepository.save(user);

		        ConfirmationToken confirmationToken = new ConfirmationToken(user);

		        confirmationTokenRepository.save(confirmationToken);

		        SimpleMailMessage mailMessage = new SimpleMailMessage();
		        mailMessage.setTo(user.getEmail());
		        mailMessage.setSubject("Complete Registration!");
		        mailMessage.setText("To confirm your account, please click here : "
		                +"http://localhost:8082/confirm-account?token="+confirmationToken.getConfirmationToken());
		        emailService.sendEmail(mailMessage);

		        System.out.println("Confirmation Token: " + confirmationToken.getConfirmationToken());

		        return ResponseEntity.ok("Verify email by the link sent on your email address");
		    }
		
		
		
		@Override
		public ResponseEntity<?> confirmEmail(String confirmationToken) {
			// TODO Auto-generated method stub
			 ConfirmationToken token = confirmationTokenRepository.findByConfirmationToken(confirmationToken);

		        if(token != null)
		        {
		            User user = userRepository.findByEmailIgnoreCase(token.getUserEntity().getEmail());
		            user.setEnabled(false);
		            userRepository.save(user);
		            return ResponseEntity.ok("Email verified successfully!");
		        }
		        return ResponseEntity.badRequest().body("Error: Couldn't verify email");
		    }

		@Override
		public boolean checkUserExistByMobileNo(String mobileNumber) {
			 return userRepository.findByMobileNumber(mobileNumber) != null;	
		}

		@Override
		public User findUserByMobileNumber(String mobileNumber) {
			return userRepository.findUserByMobileNumber(mobileNumber);
		}
		
		
		
		
		}

		
