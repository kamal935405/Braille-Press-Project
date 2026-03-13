package nationalfund.gov.in.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class UserDto {

	private Long UserId;
     
	@NotEmpty(message = "Orgnization")
	private String nameofOrganisation;
     
    @Email
    private String email;
  
    @NotEmpty(message = "Password should not be empty")
    private String password;
    
    private String registrationNumber;
	
    private String nameofApplicant;
	
    private String disabilityType;
	

    private String disabilityPercentage;
	
    
    private String Type;


	public Long getUserId() {
		return UserId;
	}


	public void setUserId(Long userId) {
		UserId = userId;
	}


	public String getNameofOrganisation() {
		return nameofOrganisation;
	}


	public void setNameofOrganisation(String nameofOrganisation) {
		this.nameofOrganisation = nameofOrganisation;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getPassword() {
		return password;
	}


	public void setPassword(String password) {
		this.password = password;
	}


	public String getRegistrationNumber() {
		return registrationNumber;
	}


	public void setRegistrationNumber(String registrationNumber) {
		this.registrationNumber = registrationNumber;
	}


	public String getNameofApplicant() {
		return nameofApplicant;
	}


	public void setNameofApplicant(String nameofApplicant) {
		this.nameofApplicant = nameofApplicant;
	}


	public String getDisabilityType() {
		return disabilityType;
	}


	public void setDisabilityType(String disabilityType) {
		this.disabilityType = disabilityType;
	}


	public String getDisabilityPercentage() {
		return disabilityPercentage;
	}


	public void setDisabilityPercentage(String disabilityPercentage) {
		this.disabilityPercentage = disabilityPercentage;
	}


	public String getType() {
		return Type;
	}


	public void setType(String type) {
		Type = type;
	}
    
    

}
