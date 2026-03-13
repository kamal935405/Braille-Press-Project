package nationalfund.gov.in.model;

import java.sql.Date;
import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name="specialschool_app")

public class SpecialSchoolApp {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id")
	public Long schoolId;
	
	@Column(name="user_id")
	private Long userId;
	
	@Column(name="name_of_school")
	private String nameofSchool;
	
	@Column(name="no_of_disabilities_catered_for")
	private String noofdisabilitiescateredFor;
	
	
	@Column(name="details_of_disabilities")
	private String detailsofDisabilities;
	
	
	@Column(name="address")
	private String Address;
	
	
	@Column(name="district_name")
	private String districtName;
	
	
	@Column(name="state_name")
	private String stateName;
	
	@Column(name="district_id")
	private Long districtId;
	
	@Column(name="state_id")
	private Long stateId;
	
	@Column(name="pin_code")
	private String pinCode;
	
	 @Column(name="contact_person")
	 private String contactPerson;
			 
	 @Column(name="mobile_number")
	 private String mobileNumber;
	 
	 @Column(name="email_id")
	 private String emailId;
		 
	 @Column(name="type_of_school")
	 private String typeofSchool ;
	
	 @Column(name="board_affiliation")
	 private String boardAffiliation;
	 
	 @Column(name="If_other_please_specify")
	 private String IfotherpleaseSpecify;

		
	@Column(name="education_imparted_till")
	private String educationimpartedTill;
	
	
	@Column(name="intake")
	private String Intake;
	
	@Column(name="rci_nber_id")
	private String rcinberId;
	
	
	
//	@Column(name="created_at")
//	private Date createdAt;
//	
//	@Column(name="updated_at")
//	private Date updatedAt;

	

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	
	public String getNoofdisabilitiescateredFor() {
		return noofdisabilitiescateredFor;
	}

	public void setNoofdisabilitiescateredFor(String noofdisabilitiescateredFor) {
		this.noofdisabilitiescateredFor = noofdisabilitiescateredFor;
	}

	public String getDetailsofDisabilities() {
		return detailsofDisabilities;
	}

	public void setDetailsofDisabilities(String detailsofDisabilities) {
		this.detailsofDisabilities = detailsofDisabilities;
	}

	public String getAddress() {
		return Address;
	}

	public void setAddress(String address) {
		Address = address;
	}

	
	public String getPinCode() {
		return pinCode;
	}

	public void setPinCode(String pinCode) {
		this.pinCode = pinCode;
	}

	public String getContactPerson() {
		return contactPerson;
	}

	public void setContactPerson(String contactPerson) {
		this.contactPerson = contactPerson;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getTypeofSchool() {
		return typeofSchool;
	}

	public void setTypeofSchool(String typeofSchool) {
		this.typeofSchool = typeofSchool;
	}

	public String getBoardAffiliation() {
		return boardAffiliation;
	}

	public void setBoardAffiliation(String boardAffiliation) {
		this.boardAffiliation = boardAffiliation;
	}

	public String getIfotherpleaseSpecify() {
		return IfotherpleaseSpecify;
	}

	public void setIfotherpleaseSpecify(String ifotherpleaseSpecify) {
		IfotherpleaseSpecify = ifotherpleaseSpecify;
	}

	public String getEducationimpartedTill() {
		return educationimpartedTill;
	}

	public void setEducationimpartedTill(String educationimpartedTill) {
		this.educationimpartedTill = educationimpartedTill;
	}

	public String getIntake() {
		return Intake;
	}

	public void setIntake(String intake) {
		Intake = intake;
	}

	public String getRcinberId() {
		return rcinberId;
	}

	public void setRcinberId(String rcinberId) {
		this.rcinberId = rcinberId;
	}

	public Long getSchoolId() {
		return schoolId;
	}

	public void setSchoolId(Long schoolId) {
		this.schoolId = schoolId;
	}

	public String getDistrictName() {
		return districtName;
	}

	public void setDistrictName(String districtName) {
		this.districtName = districtName;
	}

	public String getStateName() {
		return stateName;
	}

	public void setStateName(String stateName) {
		this.stateName = stateName;
	}

	public Long getDistrictId() {
		return districtId;
	}

	public void setDistrictId(Long districtId) {
		this.districtId = districtId;
	}

	public Long getStateId() {
		return stateId;
	}

	public void setStateId(Long stateId) {
		this.stateId = stateId;
	}

	public String getNameofSchool() {
		return nameofSchool;
	}

	public void setNameofSchool(String nameofSchool) {
		this.nameofSchool = nameofSchool;
	}

	

	
	
		 
	

}
