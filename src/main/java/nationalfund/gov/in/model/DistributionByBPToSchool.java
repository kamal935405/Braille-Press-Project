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
import lombok.Data;

@Entity
@Table(name="distributionby_bp_toschool")

public class DistributionByBPToSchool {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	public Long distId;

	@Column(name = "order_id")
	private long orderId;

	@Column(name = "braille_press_id")
	private Long braillepressId;

	@Column(name = "quantity")
	private Long Quantity;

	@Column(name = "year")
	private String Year;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "book_id")
	private BooksMaster bookmaster;
		
	
	 private LocalDate createdAt;

	 @PrePersist
	 protected void onCreate() {
	     createdAt = LocalDate.now();
     }
	 
	@Column(name="updated_at")
	private Date updatedAt;

	public Long getDistId() {
		return distId;
	}

	public void setDistId(Long distId) {
		this.distId = distId;
	}

	

	

	
	public Long getBraillepressId() {
		return braillepressId;
	}

	public void setBraillepressId(Long braillepressId) {
		this.braillepressId = braillepressId;
	}

	public Long getQuantity() {
		return Quantity;
	}

	public void setQuantity(Long quantity) {
		Quantity = quantity;
	}

	

	
	public LocalDate getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDate createdAt) {
		this.createdAt = createdAt;
	}

	public Date getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(Date updatedAt) {
		this.updatedAt = updatedAt;
	}

	
	public String getYear() {
		return Year;
	}

	public void setYear(String year) {
		Year = year;
	}

	public BooksMaster getBookmaster() {
		return bookmaster;
	}

	public void setBookmaster(BooksMaster bookmaster) {
		this.bookmaster = bookmaster;
	}

	public void setBookId() {
		// TODO Auto-generated method stub
		
	}

	public long getOrderId() {
		return orderId;
	}

	public void setOrderId(long orderId) {
		this.orderId = orderId;
	}


	

}
