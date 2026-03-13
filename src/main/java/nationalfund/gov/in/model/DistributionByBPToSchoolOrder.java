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
@Table(name="distributionby_bp_toschool_order")
public class DistributionByBPToSchoolOrder {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id")
	public Long orderId;
	
	 @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "special_school_id")
	    private SpecialSchoolApp school;
	
	@Column(name="braille_press_id")
	private Long braillepressId;
	
	
	@Column(name="uploadedfile")
	private String uploadedFile;
	
	
	@Column(name="uploadbyschool")
	private String uploadbySchool;
	
	
	@Column(name="year")
	private String year;
	
	
	@Column(name="updated_at")
	private Date updatedAt;
	
	 private LocalDate createdAt;
	 
	 private String disOrderEncryptedId;

	 @PrePersist
	 protected void onCreate() {
	     createdAt = LocalDate.now();
     }

	public Long getOrderId() {
		return orderId;
	}

	public void setOrderId(Long orderId) {
		this.orderId = orderId;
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

	public String getUploadedFile() {
		return uploadedFile;
	}

	public void setUploadedFile(String uploadedFile) {
		this.uploadedFile = uploadedFile;
	}

	public String getUploadbySchool() {
		return uploadbySchool;
	}

	public void setUploadbySchool(String uploadbySchool) {
		this.uploadbySchool = uploadbySchool;
	}

	public String getDisOrderEncryptedId() {
		return disOrderEncryptedId;
	}

	public void setDisOrderEncryptedId(String disOrderEncryptedId) {
		this.disOrderEncryptedId = disOrderEncryptedId;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	
  
	
	
}
