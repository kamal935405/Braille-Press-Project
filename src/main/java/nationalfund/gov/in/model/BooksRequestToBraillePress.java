package nationalfund.gov.in.model;

import java.sql.Date;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name="BooksRequestToBraillePress")
public class BooksRequestToBraillePress {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	public Long requestId;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "special_school_id")
	private SpecialSchoolApp school;
	
	@Column(name="braille_press_id")
	private Long braillepressId;
	
	@Column(name="uploadedfile")
	private String uploadedFile;
	
	@Column(name="year")
	private String year;
	
	@Column(name="status")
	private String status;
	
	
	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Column(name="updated_at")
	private Date updatedAt;
	
	@Column(name="created_at")
	private LocalDate createdAt;
	
	@PrePersist
	 protected void onCreate() {
	     createdAt = LocalDate.now();
    }

	public Long getRequestId() {
		return requestId;
	}

	public void setRequestId(Long requestId) {
		this.requestId = requestId;
	}

	public SpecialSchoolApp getSchool() {
		return school;
	}

	public void setSchool(SpecialSchoolApp school) {
		this.school = school;
	}

	public Long getBraillepressId() {
		return braillepressId;
	}

	public void setBraillepressId(Long braillepressId) {
		this.braillepressId = braillepressId;
	}

	public String getUploadedFile() {
		return uploadedFile;
	}

	public void setUploadedFile(String uploadedFile) {
		this.uploadedFile = uploadedFile;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public Date getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(Date updatedAt) {
		this.updatedAt = updatedAt;
	}

	public LocalDate getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDate createdAt) {
		this.createdAt = createdAt;
	}
	
	
	
	

}
