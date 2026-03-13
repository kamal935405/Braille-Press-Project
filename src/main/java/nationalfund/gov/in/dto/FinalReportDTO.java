package nationalfund.gov.in.dto;

import lombok.Data;

@Data
public class FinalReportDTO {

	private String year;
	private Long braillepressId;
	private Long schoolId;
	
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public Long getBraillepressId() {
		return braillepressId;
	}
	public void setBraillepressId(Long braillepressId) {
		this.braillepressId = braillepressId;
	}
	public Long getSchoolId() {
		return schoolId;
	}
	public void setSchoolId(Long schoolId) {
		this.schoolId = schoolId;
	}
	
	
}
