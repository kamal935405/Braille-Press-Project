package nationalfund.gov.in.dto;

import java.util.List;

import nationalfund.gov.in.model.DistributionByBPToSchool;
import nationalfund.gov.in.model.DistributionMaster;

public class DistributionStudentDTO {

	

	private Long bookId;
	private String year;
	private Long specialschoolId;
	private Long brailleId;
	private Long studentId ;
	
	List<DistributionMaster> distStudentList;


	
	public Long getBookId() {
		return bookId;
	}
	public void setBookId(Long bookId) {
		this.bookId = bookId;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public Long getSpecialschoolId() {
		return specialschoolId;
	}
	public void setSpecialschoolId(Long specialschoolId) {
		this.specialschoolId = specialschoolId;
	}
	public Long getBrailleId() {
		return brailleId;
	}
	public void setBrailleId(Long brailleId) {
		this.brailleId = brailleId;
	}
	public Long getStudentId() {
		return studentId;
	}
	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}
	public List<DistributionMaster> getDistStudentList() {
		return distStudentList;
	}
	public void setDistStudentList(List<DistributionMaster> distStudentList) {
		this.distStudentList = distStudentList;
	}
	
	
	
	
	
}
