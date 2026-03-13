package nationalfund.gov.in.admin.dto;

public class DistributionDataDTO {
	
	private String bookClass;
    private String studentName;
    private String bookName;
    private Long bookNoOfPage;
    private Long distributionId;
    private Long studentId;
    private Long bookId;
    private Long braillePressId;
    private Long specialSchoolId;
    
      
    
	public DistributionDataDTO(String bookClass, String studentName, String bookName, Long bookNoOfPage,
			Long distributionId, Long studentId, Long bookId, Long braillePressId, Long specialSchoolId) {
		super();
		this.bookClass = bookClass;
		this.studentName = studentName;
		this.bookName = bookName;
		this.bookNoOfPage = bookNoOfPage;
		this.distributionId = distributionId;
		this.studentId = studentId;
		this.bookId = bookId;
		this.braillePressId = braillePressId;
		this.specialSchoolId = specialSchoolId;
	}
	
	
	public String getBookClass() {
		return bookClass;
	}
	public void setBookClass(String bookClass) {
		this.bookClass = bookClass;
	}
	public String getStudentName() {
		return studentName;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public String getBookName() {
		return bookName;
	}
	public void setBookName(String bookName) {
		this.bookName = bookName;
	}
	public Long getBookNoOfPage() {
		return bookNoOfPage;
	}
	public void setBookNoOfPage(Long bookNoOfPage) {
		this.bookNoOfPage = bookNoOfPage;
	}
	public Long getDistributionId() {
		return distributionId;
	}
	public void setDistributionId(Long distributionId) {
		this.distributionId = distributionId;
	}
	public Long getStudentId() {
		return studentId;
	}
	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}
	public Long getBookId() {
		return bookId;
	}
	public void setBookId(Long bookId) {
		this.bookId = bookId;
	}
	public Long getBraillePressId() {
		return braillePressId;
	}
	public void setBraillePressId(Long braillePressId) {
		this.braillePressId = braillePressId;
	}
	public Long getSpecialSchoolId() {
		return specialSchoolId;
	}
	public void setSpecialSchoolId(Long specialSchoolId) {
		this.specialSchoolId = specialSchoolId;
	}
    
   
}
