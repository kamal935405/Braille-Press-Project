package nationalfund.gov.in.dto;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class StudentDTO {

	public Long studentId;
	private Long schoolId;
	
	@NotBlank(message = "")
//	@Pattern(regexp = "^([a-zA-Z]+)(\\\\s[a-zA-Z]+)*", message = "Not blank/only characters are allowed")
	private String studentName;
	
	private String studentDob;
	
	private Long classId;
	private Long studentspecialschoolId;
	private String studentYear;
	
	@NotBlank(message = "Type of disability should not empty")
	private String typeofDisability;
	
	private String studentUDID;
	private Long studentaadhaarNo;
	
//	@Pattern(regexp = "^[6-9]\\d{9}$", message = "Not blank/only Numeric are allowed")
	private Long studentmobileNo;
	

	public Long getStudentId() {
		return studentId;
	}

	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}

	public Long getSchoolId() {
		return schoolId;
	}

	public void setSchoolId(Long schoolId) {
		this.schoolId = schoolId;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	
	public Long getClassId() {
		return classId;
	}

	public void setClassId(Long classId) {
		this.classId = classId;
	}

	public Long getStudentspecialschoolId() {
		return studentspecialschoolId;
	}

	public void setStudentspecialschoolId(Long studentspecialschoolId) {
		this.studentspecialschoolId = studentspecialschoolId;
	}

	
	

	public String getStudentYear() {
		return studentYear;
	}

	public void setStudentYear(String studentYear) {
		this.studentYear = studentYear;
	}

	public String getTypeofDisability() {
		return typeofDisability;
	}

	public void setTypeofDisability(String typeofDisability) {
		this.typeofDisability = typeofDisability;
	}

	public String getStudentUDID() {
		return studentUDID;
	}

	public void setStudentUDID(String studentUDID) {
		this.studentUDID = studentUDID;
	}

	public Long getStudentaadhaarNo() {
		return studentaadhaarNo;
	}

	public void setStudentaadhaarNo(Long studentaadhaarNo) {
		this.studentaadhaarNo = studentaadhaarNo;
	}

	public Long getStudentmobileNo() {
		return studentmobileNo;
	}

	public void setStudentmobileNo(Long studentmobileNo) {
		this.studentmobileNo = studentmobileNo;
	}

	public String getStudentDob() {
		return studentDob;
	}

	public void setStudentDob(String studentDob) {
		this.studentDob = studentDob;
	}

	
	
	
	
}
