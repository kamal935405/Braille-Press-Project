package nationalfund.gov.in.dto;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import jakarta.mail.Multipart;
import nationalfund.gov.in.model.DistributionByBPToSchool;
import nationalfund.gov.in.model.DistributionMaster;

public class DistributionBooksByPressDTO {

	
	
	private Long specialschoolId;
	
    private Long braillepressId;
    
    private String year;
    
    private String disupload;
    
    private MultipartFile disupload_path1;
	
	List<DistributionByBPToSchool> distributionbybpToSchoollist;

	public Long getSpecialschoolId() {
		return specialschoolId;
	}

	public void setSpecialschoolId(Long specialschoolId) {
		this.specialschoolId = specialschoolId;
	}

	public List<DistributionByBPToSchool> getDistributionbybpToSchoollist() {
		return distributionbybpToSchoollist;
	}

	public void setDistributionbybpToSchoollist(List<DistributionByBPToSchool> distributionbybpToSchoollist) {
		this.distributionbybpToSchoollist = distributionbybpToSchoollist;
	}

	public Long getBraillepressId() {
		return braillepressId;
	}

	public void setBraillepressId(Long braillepressId) {
		this.braillepressId = braillepressId;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public String getDisupload() {
		return disupload;
	}

	public void setDisupload(String disupload) {
		this.disupload = disupload;
	}

	public MultipartFile getDisupload_path1() {
		return disupload_path1;
	}

	public void setDisupload_path1(MultipartFile disupload_path1) {
		this.disupload_path1 = disupload_path1;
	}


	


}
