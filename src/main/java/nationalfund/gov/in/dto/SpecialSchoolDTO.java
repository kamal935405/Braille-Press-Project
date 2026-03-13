package nationalfund.gov.in.dto;


import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class SpecialSchoolDTO {

	public Long applform2Id;
	
	private Long userId;
	
//	@Pattern(regexp = "^([a-zA-Z]+)(\\\\s[a-zA-Z]+)*", message = "Only alphanumeric characters are allowed")
	@NotBlank(message = "Name of Speical school not blank")
	private String nameofSpecialschool;
	
//	@Pattern(regexp = "^([a-zA-Z]+)(\\\\s[a-zA-Z]+)*", message = "Only alphanumeric characters are allowed")
//	@NotBlank(message = "Type of school not blank")
	private String typeofSschool;
	
//	@NotBlank(message = "Board Affiliation not blank")
	private String boardAffiliation;
	
//	@NotBlank(message = "No of Student Disablities not blank")
	private String noofstudentDisabilities;
	
//	@NotBlank(message = "No of Student Passed 10th not blank")
	private String noofstudentPassed10;
	
//	@NotBlank(message = "Details Standard not blank")
	private String detailsstemlabStandard;
	
//	@NotBlank(message = "No of Student science Stream not blank")
	private String noofstudentsceienceStream;
	
//	@NotBlank(message = "Nodal Name is not blank")
//	@Pattern(regexp = "^([a-zA-Z]+)(\\s[a-zA-Z]+)*$", message = "Only alphanumeric characters are allowed")
	private String nodalName;
	
//	@NotBlank(message = "name of speical school not blank")
	private String nodalAddress;
	
//	@Pattern(regexp = "^[6-9]\\d{9}$", message = "Only Numeric characters are allowed")
	private String nodalMobile;
	
//	@Email
	private String nodalEmail;
	
	
	private String registrationcFile;
	
	private String memoassocFile;
	
	private String affiliationletterFile;
	
	private String udidcardFile;
	
	private String udidcard11th12thFile;
	
	private String copyboardFile;
	
	
    private MultipartFile registrationcFile_path1;
	
	
	private MultipartFile memoassocFile_path1;
	

	private MultipartFile affiliationletterFile_path1;
	
	
	private MultipartFile udidcardFile_path1;
	
	
	
	private MultipartFile udidcard11th12thFile_path1;
	
	
	private MultipartFile copyboardFile_path1;

	private String status;
	
	

	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}


	public Long getApplform2Id() {
		return applform2Id;
	}


	public void setApplform2Id(Long applform2Id) {
		this.applform2Id = applform2Id;
	}


	public String getNameofSpecialschool() {
		return nameofSpecialschool;
	}


	public void setNameofSpecialschool(String nameofSpecialschool) {
		this.nameofSpecialschool = nameofSpecialschool;
	}


	public String getTypeofSschool() {
		return typeofSschool;
	}


	public void setTypeofSschool(String typeofSschool) {
		this.typeofSschool = typeofSschool;
	}


	public String getBoardAffiliation() {
		return boardAffiliation;
	}


	public void setBoardAffiliation(String boardAffiliation) {
		this.boardAffiliation = boardAffiliation;
	}


	public String getNoofstudentDisabilities() {
		return noofstudentDisabilities;
	}


	public void setNoofstudentDisabilities(String noofstudentDisabilities) {
		this.noofstudentDisabilities = noofstudentDisabilities;
	}


	public String getNoofstudentPassed10() {
		return noofstudentPassed10;
	}


	public void setNoofstudentPassed10(String noofstudentPassed10) {
		this.noofstudentPassed10 = noofstudentPassed10;
	}


	public String getDetailsstemlabStandard() {
		return detailsstemlabStandard;
	}


	public void setDetailsstemlabStandard(String detailsstemlabStandard) {
		this.detailsstemlabStandard = detailsstemlabStandard;
	}


	public String getNoofstudentsceienceStream() {
		return noofstudentsceienceStream;
	}


	public void setNoofstudentsceienceStream(String noofstudentsceienceStream) {
		this.noofstudentsceienceStream = noofstudentsceienceStream;
	}


	public String getNodalName() {
		return nodalName;
	}


	public void setNodalName(String nodalName) {
		this.nodalName = nodalName;
	}


	public String getNodalAddress() {
		return nodalAddress;
	}


	public void setNodalAddress(String nodalAddress) {
		this.nodalAddress = nodalAddress;
	}


	public String getNodalMobile() {
		return nodalMobile;
	}


	public void setNodalMobile(String nodalMobile) {
		this.nodalMobile = nodalMobile;
	}


	public String getNodalEmail() {
		return nodalEmail;
	}


	public void setNodalEmail(String nodalEmail) {
		this.nodalEmail = nodalEmail;
	}


	public String getRegistrationcFile() {
		return registrationcFile;
	}


	public void setRegistrationcFile(String registrationcFile) {
		this.registrationcFile = registrationcFile;
	}


	public String getMemoassocFile() {
		return memoassocFile;
	}


	public void setMemoassocFile(String memoassocFile) {
		this.memoassocFile = memoassocFile;
	}


	public String getAffiliationletterFile() {
		return affiliationletterFile;
	}


	public void setAffiliationletterFile(String affiliationletterFile) {
		this.affiliationletterFile = affiliationletterFile;
	}


	public String getUdidcardFile() {
		return udidcardFile;
	}


	public void setUdidcardFile(String udidcardFile) {
		this.udidcardFile = udidcardFile;
	}


	public String getUdidcard11th12thFile() {
		return udidcard11th12thFile;
	}


	public void setUdidcard11th12thFile(String udidcard11th12thFile) {
		this.udidcard11th12thFile = udidcard11th12thFile;
	}


	public String getCopyboardFile() {
		return copyboardFile;
	}


	public void setCopyboardFile(String copyboardFile) {
		this.copyboardFile = copyboardFile;
	}


	public MultipartFile getRegistrationcFile_path1() {
		return registrationcFile_path1;
	}


	public void setRegistrationcFile_path1(MultipartFile registrationcFile_path1) {
		this.registrationcFile_path1 = registrationcFile_path1;
	}


	public MultipartFile getMemoassocFile_path1() {
		return memoassocFile_path1;
	}


	public void setMemoassocFile_path1(MultipartFile memoassocFile_path1) {
		this.memoassocFile_path1 = memoassocFile_path1;
	}


	public MultipartFile getAffiliationletterFile_path1() {
		return affiliationletterFile_path1;
	}


	public void setAffiliationletterFile_path1(MultipartFile affiliationletterFile_path1) {
		this.affiliationletterFile_path1 = affiliationletterFile_path1;
	}


	public MultipartFile getUdidcardFile_path1() {
		return udidcardFile_path1;
	}


	public void setUdidcardFile_path1(MultipartFile udidcardFile_path1) {
		this.udidcardFile_path1 = udidcardFile_path1;
	}


	public MultipartFile getUdidcard11th12thFile_path1() {
		return udidcard11th12thFile_path1;
	}


	public void setUdidcard11th12thFile_path1(MultipartFile udidcard11th12thFile_path1) {
		this.udidcard11th12thFile_path1 = udidcard11th12thFile_path1;
	}


	public MultipartFile getCopyboardFile_path1() {
		return copyboardFile_path1;
	}


	public void setCopyboardFile_path1(MultipartFile copyboardFile_path1) {
		this.copyboardFile_path1 = copyboardFile_path1;
	}


	public Long getUserId() {
		return userId;
	}


	public void setUserId(Long userId) {
		this.userId = userId;
	}


	
}
