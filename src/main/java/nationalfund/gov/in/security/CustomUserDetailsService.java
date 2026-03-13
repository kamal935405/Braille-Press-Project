package nationalfund.gov.in.security;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import nationalfund.gov.in.model.Otp;
import nationalfund.gov.in.model.Role;
import nationalfund.gov.in.model.User;
import nationalfund.gov.in.repository.OtpRepository;
import nationalfund.gov.in.repository.UserRepository;

import java.util.Collection;
import java.util.stream.Collectors;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private UserRepository userRepository;

    private OtpRepository otpRepository;
    
    public CustomUserDetailsService(UserRepository userRepository,OtpRepository otpRepository) {
        this.userRepository = userRepository;
        this.otpRepository=otpRepository;
    }

    @SuppressWarnings("unused")
	@Override
    public UserDetails loadUserByUsername(String mobileNumber) throws UsernameNotFoundException {
        User user = userRepository.findUserByMobileNumber(mobileNumber);
        
        //finding otp by user mobile no 
        Otp otp = otpRepository.findOtpByMobileNumber(user.getMobileNumber());
        
        if (user != null) {
            return new org.springframework.security.core.userdetails.User(user.getMobileNumber(),
            		 String.valueOf(otp.getOtp()),
                    mapRolesToAuthorities(user.getRoles()));
        }else{
            throw new UsernameNotFoundException("Invalid username or password.");
        }
    }

    private Collection < ? extends GrantedAuthority> mapRolesToAuthorities(Collection <Role> roles) {
        Collection < ? extends GrantedAuthority> mapRoles = roles.stream()
                .map(role -> new SimpleGrantedAuthority(role.getName()))
                .collect(Collectors.toList());
        return mapRoles;
    }
}

