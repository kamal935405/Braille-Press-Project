package nationalfund.gov.in.dto;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;


@Data
public class IndividualDTO {

public Long app3rddetailsId;
	
	private Long userId;
	
	private String fundrequriedFor;
	
	private String finYear;

	@NotBlank(message = "")
	@Pattern(regexp = "^([a-zA-Z]+)(\\\\s[a-zA-Z]+)*", message = "Not blank/only characters are allowed")
    private String nameApplicant;
	
	@NotBlank(message = "")
	@Pattern(regexp = "^([a-zA-Z]+)(\\\\s[a-zA-Z]+)*", message = "Not blank/only characters are allowed")
	private String fatherName;
	
	@NotBlank(message = "")
	@Pattern(regexp = "^([a-zA-Z]+)(\\\\s[a-zA-Z]+)*", message = "Not blank/only characters are allowed")
	private String motherName;
	
	@NotBlank(message = "")
	@Pattern(regexp = "^([a-zA-Z]+)(\\\\s[a-zA-Z]+)*", message = "Not blank/only characters are allowed")
	private String Address;
	
	private Long stateId;
	
	private Long districtId;
	
	@Pattern(regexp = "^[6-9]\\d{9}$", message = "Not blank/only Numeric are allowed")
	private String mobileNumber;
	
		
    @Email
	private String Email;
	
   @NotBlank(message="Gender is Not select")
	private String Gender;
	
   @NotBlank(message="Dob is Not select")
	private String Dob;
	
   @Min(1)
   @Max(100)
    private String disabilityPercentage;
    
    private String proposedoftheEvent;
    
	private String aadharNumber;
	
	
    private String udidNumber;


    @Pattern(regexp = "^([a-zA-Z]+)(\\\\s[a-zA-Z]+)*", message = "Not blank/only characters are allowed")
	private String typeofDisability;
	 

	private String purposequantumfinanceAssistace;
	
	private String durationoftheEvent;
	
	private String gradecertifyingAgency;
	
	private String medalswonSporting;

	private String specificationcustomizedEquipment;
	
	private String educationQualification;
	
	private String leveloftheEvent;
	
	private String quotationsrespectequipmentServices;
	
	
	
	private String incomeCertificate;
	
	
	private String pancardIimage;
	

	private String udidcertificateDisabilitycertificate;
	
	
	private String recomassttBoard; 
	
	private String copyofInvitation;
	
	private String aadharnumberFile;  
	
	private String medalSporting;
	
	
	private String education_qualification;
	
	private String quotationsEquipmentServices;
	private String anyotherDoc;
	
	private String certificatestatingFa;
	
	
	private MultipartFile udidcertificateDisabilitycertificate_path1;
	
	private MultipartFile recomassttBoard_path1;
		

    private MultipartFile incomeCertificate_path1;
	

	private MultipartFile pancardIimage_path1;
	
	private MultipartFile aadharnumberFile_path1;
	
	private MultipartFile copyofInvitation_path1;
	
	private MultipartFile medalSporting_path1;
	private MultipartFile quotationsEquipmentServices_path1;
	
	private MultipartFile certificatestatingFa_path1;

	private MultipartFile anyotherDoc_path1;
	
	private String submitType;
	
	private String inStatus;
	
	private Long individualuserID;
	
	
	public Long getApp3rddetailsId() {
		return app3rddetailsId;
	}

	public void setApp3rddetailsId(Long app3rddetailsId) {
		this.app3rddetailsId = app3rddetailsId;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getFundrequriedFor() {
		return fundrequriedFor;
	}

	public void setFundrequriedFor(String fundrequriedFor) {
		this.fundrequriedFor = fundrequriedFor;
	}

	public String getFinYear() {
		return finYear;
	}

	public void setFinYear(String finYear) {
		this.finYear = finYear;
	}

	public String getNameApplicant() {
		return nameApplicant;
	}

	public void setNameApplicant(String nameApplicant) {
		this.nameApplicant = nameApplicant;
	}

	public String getFatherName() {
		return fatherName;
	}

	public void setFatherName(String fatherName) {
		this.fatherName = fatherName;
	}

	public String getMotherName() {
		return motherName;
	}

	public void setMotherName(String motherName) {
		this.motherName = motherName;
	}

	public String getAddress() {
		return Address;
	}

	public void setAddress(String address) {
		Address = address;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getEmail() {
		return Email;
	}

	public void setEmail(String email) {
		Email = email;
	}

	public String getGender() {
		return Gender;
	}

	public void setGender(String gender) {
		Gender = gender;
	}

	public String getDob() {
		return Dob;
	}

	public void setDob(String dob) {
		Dob = dob;
	}

	public String getDisabilityPercentage() {
		return disabilityPercentage;
	}

	public void setDisabilityPercentage(String disabilityPercentage) {
		this.disabilityPercentage = disabilityPercentage;
	}

	public String getProposedoftheEvent() {
		return proposedoftheEvent;
	}

	public void setProposedoftheEvent(String proposedoftheEvent) {
		this.proposedoftheEvent = proposedoftheEvent;
	}

	public String getAadharNumber() {
		return aadharNumber;
	}

	public void setAadharNumber(String aadharNumber) {
		this.aadharNumber = aadharNumber;
	}

	public String getUdidNumber() {
		return udidNumber;
	}

	public void setUdidNumber(String udidNumber) {
		this.udidNumber = udidNumber;
	}

	public String getTypeofDisability() {
		return typeofDisability;
	}

	public void setTypeofDisability(String typeofDisability) {
		this.typeofDisability = typeofDisability;
	}

	public String getPurposequantumfinanceAssistace() {
		return purposequantumfinanceAssistace;
	}

	public void setPurposequantumfinanceAssistace(String purposequantumfinanceAssistace) {
		this.purposequantumfinanceAssistace = purposequantumfinanceAssistace;
	}

	public String getDurationoftheEvent() {
		return durationoftheEvent;
	}

	public void setDurationoftheEvent(String durationoftheEvent) {
		this.durationoftheEvent = durationoftheEvent;
	}

	public String getGradecertifyingAgency() {
		return gradecertifyingAgency;
	}

	public void setGradecertifyingAgency(String gradecertifyingAgency) {
		this.gradecertifyingAgency = gradecertifyingAgency;
	}

	public String getMedalswonSporting() {
		return medalswonSporting;
	}

	public void setMedalswonSporting(String medalswonSporting) {
		this.medalswonSporting = medalswonSporting;
	}

	public String getSpecificationcustomizedEquipment() {
		return specificationcustomizedEquipment;
	}

	public void setSpecificationcustomizedEquipment(String specificationcustomizedEquipment) {
		this.specificationcustomizedEquipment = specificationcustomizedEquipment;
	}

	public String getEducationQualification() {
		return educationQualification;
	}

	public void setEducationQualification(String educationQualification) {
		this.educationQualification = educationQualification;
	}

	public String getLeveloftheEvent() {
		return leveloftheEvent;
	}

	public void setLeveloftheEvent(String leveloftheEvent) {
		this.leveloftheEvent = leveloftheEvent;
	}

	public String getQuotationsrespectequipmentServices() {
		return quotationsrespectequipmentServices;
	}

	public void setQuotationsrespectequipmentServices(String quotationsrespectequipmentServices) {
		this.quotationsrespectequipmentServices = quotationsrespectequipmentServices;
	}

	public String getIncomeCertificate() {
		return incomeCertificate;
	}

	public void setIncomeCertificate(String incomeCertificate) {
		this.incomeCertificate = incomeCertificate;
	}

	public String getPancardIimage() {
		return pancardIimage;
	}

	public void setPancardIimage(String pancardIimage) {
		this.pancardIimage = pancardIimage;
	}

	public String getUdidcertificateDisabilitycertificate() {
		return udidcertificateDisabilitycertificate;
	}

	public void setUdidcertificateDisabilitycertificate(String udidcertificateDisabilitycertificate) {
		this.udidcertificateDisabilitycertificate = udidcertificateDisabilitycertificate;
	}

	public String getRecomassttBoard() {
		return recomassttBoard;
	}

	public void setRecomassttBoard(String recomassttBoard) {
		this.recomassttBoard = recomassttBoard;
	}

	public String getCopyofInvitation() {
		return copyofInvitation;
	}

	public void setCopyofInvitation(String copyofInvitation) {
		this.copyofInvitation = copyofInvitation;
	}

	public String getAadharnumberFile() {
		return aadharnumberFile;
	}

	public void setAadharnumberFile(String aadharnumberFile) {
		this.aadharnumberFile = aadharnumberFile;
	}

	public String getMedalSporting() {
		return medalSporting;
	}

	public void setMedalSporting(String medalSporting) {
		this.medalSporting = medalSporting;
	}

	public String getEducation_qualification() {
		return education_qualification;
	}

	public void setEducation_qualification(String education_qualification) {
		this.education_qualification = education_qualification;
	}

	public String getQuotationsEquipmentServices() {
		return quotationsEquipmentServices;
	}

	public void setQuotationsEquipmentServices(String quotationsEquipmentServices) {
		this.quotationsEquipmentServices = quotationsEquipmentServices;
	}

	public String getAnyotherDoc() {
		return anyotherDoc;
	}

	public void setAnyotherDoc(String anyotherDoc) {
		this.anyotherDoc = anyotherDoc;
	}

	public String getCertificatestatingFa() {
		return certificatestatingFa;
	}

	public void setCertificatestatingFa(String certificatestatingFa) {
		this.certificatestatingFa = certificatestatingFa;
	}

	public MultipartFile getUdidcertificateDisabilitycertificate_path1() {
		return udidcertificateDisabilitycertificate_path1;
	}

	public void setUdidcertificateDisabilitycertificate_path1(MultipartFile udidcertificateDisabilitycertificate_path1) {
		this.udidcertificateDisabilitycertificate_path1 = udidcertificateDisabilitycertificate_path1;
	}

	public MultipartFile getRecomassttBoard_path1() {
		return recomassttBoard_path1;
	}

	public void setRecomassttBoard_path1(MultipartFile recomassttBoard_path1) {
		this.recomassttBoard_path1 = recomassttBoard_path1;
	}

	public MultipartFile getIncomeCertificate_path1() {
		return incomeCertificate_path1;
	}

	public void setIncomeCertificate_path1(MultipartFile incomeCertificate_path1) {
		this.incomeCertificate_path1 = incomeCertificate_path1;
	}

	public MultipartFile getPancardIimage_path1() {
		return pancardIimage_path1;
	}

	public void setPancardIimage_path1(MultipartFile pancardIimage_path1) {
		this.pancardIimage_path1 = pancardIimage_path1;
	}

	public MultipartFile getAadharnumberFile_path1() {
		return aadharnumberFile_path1;
	}

	public void setAadharnumberFile_path1(MultipartFile aadharnumberFile_path1) {
		this.aadharnumberFile_path1 = aadharnumberFile_path1;
	}

	public MultipartFile getCopyofInvitation_path1() {
		return copyofInvitation_path1;
	}

	public void setCopyofInvitation_path1(MultipartFile copyofInvitation_path1) {
		this.copyofInvitation_path1 = copyofInvitation_path1;
	}

	public MultipartFile getMedalSporting_path1() {
		return medalSporting_path1;
	}

	public void setMedalSporting_path1(MultipartFile medalSporting_path1) {
		this.medalSporting_path1 = medalSporting_path1;
	}

	public MultipartFile getQuotationsEquipmentServices_path1() {
		return quotationsEquipmentServices_path1;
	}

	public void setQuotationsEquipmentServices_path1(MultipartFile quotationsEquipmentServices_path1) {
		this.quotationsEquipmentServices_path1 = quotationsEquipmentServices_path1;
	}

	public MultipartFile getCertificatestatingFa_path1() {
		return certificatestatingFa_path1;
	}

	public void setCertificatestatingFa_path1(MultipartFile certificatestatingFa_path1) {
		this.certificatestatingFa_path1 = certificatestatingFa_path1;
	}

	public MultipartFile getAnyotherDoc_path1() {
		return anyotherDoc_path1;
	}

	public void setAnyotherDoc_path1(MultipartFile anyotherDoc_path1) {
		this.anyotherDoc_path1 = anyotherDoc_path1;
	}

	public String getSubmitType() {
		return submitType;
	}

	public void setSubmitType(String submitType) {
		this.submitType = submitType;
	}

	public String getInStatus() {
		return inStatus;
	}

	public void setInStatus(String inStatus) {
		this.inStatus = inStatus;
	}

	public Long getIndividualuserID() {
		return individualuserID;
	}

	public void setIndividualuserID(Long individualuserID) {
		this.individualuserID = individualuserID;
	}

	
	
	
	
}
