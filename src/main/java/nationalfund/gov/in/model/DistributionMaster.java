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
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="distribution")
public class DistributionMaster {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id")
	public Long distId;


	@Column(name="order_id")
	private Long orderId;
	
	@Column(name="special_school_id")
	private Long specialschoolId;
	
	
	@Column(name="year")
	private String Year;
	
	@Column(name="braille_press_id")
	private Long braillepressId;

	 @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "student_id")
	    private StudentMaster studentId;

	 
   @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "book_id")
    private BooksMaster bookmaster;
	
	
	@Column(name="created_at")
	private LocalDate createdAt;

	@Column(name="updated_at")
	private Date updatedAt;
	
	@ManyToOne
    private StudentMaster studentMaster;

	public Long getDistId() {
		return distId;
	}

	public void setDistId(Long distId) {
		this.distId = distId;
	}

	
	

	public Long getSpecialschoolId() {
		return specialschoolId;
	}

	public void setSpecialschoolId(Long specialschoolId) {
		this.specialschoolId = specialschoolId;
	}

	public Long getBraillepressId() {
		return braillepressId;
	}

	public void setBraillepressId(Long braillepressId) {
		this.braillepressId = braillepressId;
	}

	

	public String getYear() {
		return Year;
	}

	public void setYear(String year) {
		Year = year;
	}

	public LocalDate getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDate localDate) {
		this.createdAt = localDate;
	}

	public Date getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(Date updatedAt) {
		this.updatedAt = updatedAt;
	}

	public StudentMaster getStudentId() {
		return studentId;
	}

	public void setStudentId(StudentMaster studentId) {
		this.studentId = studentId;
	}

	public BooksMaster getBookmaster() {
		return bookmaster;
	}

	public void setBookmaster(BooksMaster bookmaster) {
		this.bookmaster = bookmaster;
	}

	public Long getOrderId() {
		return orderId;
	}

	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}

	public StudentMaster getStudentMaster() {
		return studentMaster;
	}

	public void setStudentMaster(StudentMaster studentMaster) {
		this.studentMaster = studentMaster;
	}

	
}
