package nationalfund.gov.in.dto;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;


public class OrganizationDTO {
	
	public Long orgappID;
	
	private Long userId;
	
	@NotBlank(message = "nameofOrganization cannot be blank")
	private String orgName;
	
	private Long finYear;
	
	private String orgType;
	
	private String 	orgfinType;	

	@Pattern(regexp = "^[6-9]\\d{9}$", message = "Only Numeric characters are allowed")
	private String orgMobileNumber;
	
	
	private String emailId;
	
	
	private String orgRegistration;
	
	
	private String orgPurpose;
	
	private String orglevelofEvent;
	
	private String orgplaceofEvent;
	

	private String orgStartevent;
	

	private String orgeenddatEevent;
	
	private String orgDurationevent;

	private String orgExpectedevent;
	
	
	private String orgProducts;
	
	private String orgMarketing;
	
	private String orgExperience;
	
	private String orgCertificatestatingfile;
	
	private String orgCertificatefile;
	
	private String orgMemofile;
	
	private String orgSupportingfile;
	
	private String orgPanfile;
	
	private String orgAadharnumberfile;
	
	private String orgAnyotherfile;
	
	private String Status;
	
	private MultipartFile orgCertificatestatingfile_path1;
	private MultipartFile orgCertificatefile_path1;
	private MultipartFile orgMemofile_path1;
	private MultipartFile orgSupportingfile_path1;
	
	private MultipartFile orgPanfile_path1;
	
	private MultipartFile orgAadharnumberfile_path1;
	
	private MultipartFile orgAnyotherfile_path1;
	
	private String inPreview;
	
	private String submitType;
		
	private String orgfundDescription;
	private String orgfundSought;
	private Long orgfunduserID;
	private String ApplicationId;
	
	
	
	
	public Long getOrgappID() {
		return orgappID;
	}

	public void setOrgappID(Long orgappID) {
		this.orgappID = orgappID;
	}

	public String getOrgName() {
		return orgName;
	}

	public void setOrgName(String orgName) {
		this.orgName = orgName;
	}

	public String getOrgType() {
		return orgType;
	}

	public void setOrgType(String orgType) {
		this.orgType = orgType;
	}

	public String getOrgfinType() {
		return orgfinType;
	}

	public void setOrgfinType(String orgfinType) {
		this.orgfinType = orgfinType;
	}

	public String getOrgMobileNumber() {
		return orgMobileNumber;
	}

	public void setOrgMobileNumber(String orgMobileNumber) {
		this.orgMobileNumber = orgMobileNumber;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getOrgRegistration() {
		return orgRegistration;
	}

	public void setOrgRegistration(String orgRegistration) {
		this.orgRegistration = orgRegistration;
	}

	public String getOrgPurpose() {
		return orgPurpose;
	}

	public void setOrgPurpose(String orgPurpose) {
		this.orgPurpose = orgPurpose;
	}

	public String getOrglevelofEvent() {
		return orglevelofEvent;
	}

	public void setOrglevelofEvent(String orglevelofEvent) {
		this.orglevelofEvent = orglevelofEvent;
	}

	public String getOrgplaceofEvent() {
		return orgplaceofEvent;
	}

	public void setOrgplaceofEvent(String orgplaceofEvent) {
		this.orgplaceofEvent = orgplaceofEvent;
	}

	public String getOrgStartevent() {
		return orgStartevent;
	}

	public void setOrgStartevent(String orgStartevent) {
		this.orgStartevent = orgStartevent;
	}

	public String getOrgeenddatEevent() {
		return orgeenddatEevent;
	}

	public void setOrgeenddatEevent(String orgeenddatEevent) {
		this.orgeenddatEevent = orgeenddatEevent;
	}

	public String getOrgDurationevent() {
		return orgDurationevent;
	}

	public void setOrgDurationevent(String orgDurationevent) {
		this.orgDurationevent = orgDurationevent;
	}

	public String getOrgExpectedevent() {
		return orgExpectedevent;
	}

	public void setOrgExpectedevent(String orgExpectedevent) {
		this.orgExpectedevent = orgExpectedevent;
	}

	public String getOrgProducts() {
		return orgProducts;
	}

	public void setOrgProducts(String orgProducts) {
		this.orgProducts = orgProducts;
	}

	public String getOrgMarketing() {
		return orgMarketing;
	}

	public void setOrgMarketing(String orgMarketing) {
		this.orgMarketing = orgMarketing;
	}

	public String getOrgExperience() {
		return orgExperience;
	}

	public void setOrgExperience(String orgExperience) {
		this.orgExperience = orgExperience;
	}

	public String getOrgCertificatefile() {
		return orgCertificatefile;
	}

	public void setOrgCertificatefile(String orgCertificatefile) {
		this.orgCertificatefile = orgCertificatefile;
	}

	public String getOrgMemofile() {
		return orgMemofile;
	}

	public void setOrgMemofile(String orgMemofile) {
		this.orgMemofile = orgMemofile;
	}

	public String getOrgSupportingfile() {
		return orgSupportingfile;
	}

	public void setOrgSupportingfile(String orgSupportingfile) {
		this.orgSupportingfile = orgSupportingfile;
	}

	public String getOrgPanfile() {
		return orgPanfile;
	}

	public void setOrgPanfile(String orgPanfile) {
		this.orgPanfile = orgPanfile;
	}

	public String getOrgAadharnumberfile() {
		return orgAadharnumberfile;
	}

	public void setOrgAadharnumberfile(String orgAadharnumberfile) {
		this.orgAadharnumberfile = orgAadharnumberfile;
	}

	public String getOrgAnyotherfile() {
		return orgAnyotherfile;
	}

	public void setOrgAnyotherfile(String orgAnyotherfile) {
		this.orgAnyotherfile = orgAnyotherfile;
	}

	public String getStatus() {
		return Status;
	}

	public void setStatus(String status) {
		Status = status;
	}

	public MultipartFile getOrgCertificatestatingfile_path1() {
		return orgCertificatestatingfile_path1;
	}

	public void setOrgCertificatestatingfile_path1(MultipartFile orgCertificatestatingfile_path1) {
		this.orgCertificatestatingfile_path1 = orgCertificatestatingfile_path1;
	}

	public MultipartFile getOrgCertificatefile_path1() {
		return orgCertificatefile_path1;
	}

	public void setOrgCertificatefile_path1(MultipartFile orgCertificatefile_path1) {
		this.orgCertificatefile_path1 = orgCertificatefile_path1;
	}

	public MultipartFile getOrgMemofile_path1() {
		return orgMemofile_path1;
	}

	public void setOrgMemofile_path1(MultipartFile orgMemofile_path1) {
		this.orgMemofile_path1 = orgMemofile_path1;
	}

	public MultipartFile getOrgSupportingfile_path1() {
		return orgSupportingfile_path1;
	}

	public void setOrgSupportingfile_path1(MultipartFile orgSupportingfile_path1) {
		this.orgSupportingfile_path1 = orgSupportingfile_path1;
	}

	public MultipartFile getOrgPanfile_path1() {
		return orgPanfile_path1;
	}

	public void setOrgPanfile_path1(MultipartFile orgPanfile_path1) {
		this.orgPanfile_path1 = orgPanfile_path1;
	}

	public MultipartFile getOrgAadharnumberfile_path1() {
		return orgAadharnumberfile_path1;
	}

	public void setOrgAadharnumberfile_path1(MultipartFile orgAadharnumberfile_path1) {
		this.orgAadharnumberfile_path1 = orgAadharnumberfile_path1;
	}



	public MultipartFile getOrgAnyotherfile_path1() {
		return orgAnyotherfile_path1;
	}

	public void setOrgAnyotherfile_path1(MultipartFile orgAnyotherfile_path1) {
		this.orgAnyotherfile_path1 = orgAnyotherfile_path1;
	}

	public String getInPreview() {
		return inPreview;
	}

	public void setInPreview(String inPreview) {
		this.inPreview = inPreview;
	}

	public String getSubmitType() {
		return submitType;
	}

	public void setSubmitType(String submitType) {
		this.submitType = submitType;
	}

	public String getOrgCertificatestatingfile() {
		return orgCertificatestatingfile;
	}

	public void setOrgCertificatestatingfile(String orgCertificatestatingfile) {
		this.orgCertificatestatingfile = orgCertificatestatingfile;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public Long getOrgfunduserID() {
		return orgfunduserID;
	}

	public void setOrgfunduserID(Long orgfunduserID) {
		this.orgfunduserID = orgfunduserID;
	}

	public String getOrgfundDescription() {
		return orgfundDescription;
	}

	public void setOrgfundDescription(String orgfundDescription) {
		this.orgfundDescription = orgfundDescription;
	}

	
	
	

}

