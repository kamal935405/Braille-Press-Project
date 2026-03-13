package nationalfund.gov.in.model;


import java.util.ArrayList;
import java.util.List;

import nationalfund.gov.in.model.Role;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="users")
public class User {
	
	  private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Long UserId;

	@Column(name="email")
	private String email;
	

	@Column(name="password")
	private String Password;

	
	@Column(name="name_of_organisation")
	private String nameofOrganisation;

	@Column(name="name_of_applicant")
	private String nameofApplicant;
	
	@Column(name="registration_number")
	private String registrationNumber;

	
	@Column(name="disability_type")
	private String disabilityType;

	
	@Column(name="disability_percentage")
	private String disabilityPercentage;
	
	@Column(name = "type")
	private String Type;

	@Column(name = "mobile_number")
	private String mobileNumber;
	
	private boolean isEnabled;
	
	 public List<Role> getRoles() {
		return roles;
	}

	public void setRoles(List<Role> roles) {
		this.roles = roles;
	}

	 @ManyToMany(fetch = FetchType.EAGER, cascade=CascadeType.ALL)
	    @JoinTable(
	            name="users_roles",
	            joinColumns={@JoinColumn(name="USER_ID", referencedColumnName="ID")},
	            inverseJoinColumns={@JoinColumn(name="ROLE_ID", referencedColumnName="ID")})
	    private List<Role> roles = new ArrayList();

	public Long getUserId() {
		return UserId;
	}

	public void setUserId(Long userId) {
		UserId = userId;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return Password;
	}

	public void setPassword(String password) {
		Password = password;
	}

	public String getNameofOrganisation() {
		return nameofOrganisation;
	}

	public void setNameofOrganisation(String nameofOrganisation) {
		this.nameofOrganisation = nameofOrganisation;
	}

	public String getNameofApplicant() {
		return nameofApplicant;
	}

	public void setNameofApplicant(String nameofApplicant) {
		this.nameofApplicant = nameofApplicant;
	}

	public String getRegistrationNumber() {
		return registrationNumber;
	}

	public void setRegistrationNumber(String registrationNumber) {
		this.registrationNumber = registrationNumber;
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

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public boolean isEnabled() {
		return isEnabled;
	}

	public void setEnabled(boolean isEnabled) {
		this.isEnabled = isEnabled;
	}

	public static Object withEmail(String string) {
		// TODO Auto-generated method stub
		return null;
	}

	public static Object withDefaultPasswordEncoder() {
		// TODO Auto-generated method stub
		return null;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	
}
