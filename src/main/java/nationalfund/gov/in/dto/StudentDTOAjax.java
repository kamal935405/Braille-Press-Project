package nationalfund.gov.in.dto;

public class StudentDTOAjax {

	
	public Long studentId;
	private String studentName;
	
	
	
	public Long getStudentId() {
		return studentId;
	}
	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}
	public String getStudentName() {
		return studentName;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	
	public StudentDTOAjax(Long studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
    }
	
	
}
