package nationalfund.gov.in.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name="student_class")
public class StudentClass {
	
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id")
	public Long studentDetailId;
	
	@ManyToOne
	@JoinColumn(name="studentId")
	private StudentMaster student;
	
	@ManyToOne
    @JoinColumn(name = "student_class")
    private ClassMaster studentClass;
	
	@Column(name="student_year")
	private String studentYear;
	
	private LocalDateTime createdAt;

	@PrePersist
	protected void onCreate() {
		createdAt = LocalDateTime.now();
	}

	@Column(name="updated_at")
	private Long updatedAt;

	public Long getStudentDetailId() {
		return studentDetailId;
	}

	public void setStudentDetailId(Long studentDetailId) {
		this.studentDetailId = studentDetailId;
	}

	public StudentMaster getStudent() {
		return student;
	}

	public void setStudent(StudentMaster student) {
		this.student = student;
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


	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public Long getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(Long updatedAt) {
		this.updatedAt = updatedAt;
	}
	

}
