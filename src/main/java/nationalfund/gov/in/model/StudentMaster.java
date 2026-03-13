package nationalfund.gov.in.model;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Set;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;



@Entity
@Table(name="student")
public class StudentMaster {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id")
	public Long studentId;

	@Column(name="school_id")
	private Long schoolId;
	
    @OneToMany(mappedBy = "student",cascade = CascadeType.ALL)
    private Set<StudentClass> stdClass;

	@Column(name="student_name")
	private String studentName;
	
	@ManyToOne
    @JoinColumn(name = "student_class")
    private ClassMaster studentClass;
	
	
	@Column(name="student_year")
	private String studentYear;
	
	@Column(name="type_of_disability")
	private String typeofDisability;
	
	@Column(name="student_UDID")
	private String studentUDID;
	
	@Column(name="student_aadhaar_no")
	private Long studentaadhaarNo;
		
	
	@Column(name="student_mobile_no")
	private Long studentmobileNo;
	
	
	@Column(name="student_dob")
	private String studentDob;

	 @OneToMany(mappedBy = "studentMaster")
     private Set<DistributionMaster> distributions;
	 
	
	 private LocalDate createdAt;

	 @PrePersist
	 protected void onCreate() {
	     createdAt = LocalDate.now();
     }

	@Column(name="updated_at")
	private Long updatedAt;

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

	
	

	

	public ClassMaster getStudentClass() {
		return studentClass;
	}

	public void setStudentClass(ClassMaster studentClass) {
		this.studentClass = studentClass;
	}

	
	
	
	public String getStudentYear() {
		return studentYear;
	}

	public void setStudentYear(String studentYear) {
		this.studentYear = studentYear;
	}

	public String getStudentUDID() {
		return studentUDID;
	}

	public String getTypeofDisability() {
		return typeofDisability;
	}

	public void setTypeofDisability(String typeofDisability) {
		this.typeofDisability = typeofDisability;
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



	public Long getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(Long updatedAt) {
		this.updatedAt = updatedAt;
	}

	public Long getSchoolId() {
		return schoolId;
	}

	public void setSchoolId(Long schoolId) {
		this.schoolId = schoolId;
	}

	public LocalDate getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDate createdAt) {
		this.createdAt = createdAt;
	}

	public Set<DistributionMaster> getDistributions() {
		return distributions;
	}

	public void setDistributions(Set<DistributionMaster> distributions) {
		this.distributions = distributions;
	}

	public String getStudentDob() {
		return studentDob;
	}

	public void setStudentDob(String studentDob) {
		this.studentDob = studentDob;
	}

	public Set<StudentClass> getStdClass() {
		return stdClass;
	}

	public void setStdClass(Set<StudentClass> stdClass) {
		this.stdClass = stdClass;
	}



}
