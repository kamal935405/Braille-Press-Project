package nationalfund.gov.in.service;

import nationalfund.gov.in.dto.UserDto;
import nationalfund.gov.in.model.User;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public interface UserService {

	 void saveUser(UserDto userDto);

	    User findUserByEmail(String email);

	    List<UserDto> findAllUsers();

	    ResponseEntity<?> confirmEmail(String confirmationToken);

		ResponseEntity<?> saveUser2(User user);

		boolean checkUserExistByMobileNo(String mobileNo);

		User findUserByMobileNumber(String mobileNumber);

		
}
