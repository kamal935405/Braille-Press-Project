package nationalfund.gov.in.model;

import java.time.LocalDate;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name="BookInventory")
public class BookInventory {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id")
	public Long bookInventoryId;
	
	@Column(name="order_id")
	private long orderId;
	
	@Column(name="book_id")
	private Long bookId;
	
	@Column(name="special_school_id")
	private Long specialschoolId;
	
	@Column(name="allocation_inventory")
	private Long allocationInventory;
	
	@Column(name="balance_inventory")
	private Long balanceInventory;
	
	@Column(name="years")
	private String years;
	
	@Column(name="created_at")
	private LocalDate createdAt;
	
	@Column(name="updated_at")
	private LocalDate updatedAt;
	
	
	
	@PrePersist
    protected void onCreate() {
	  createdAt = LocalDate.now();
    }

	public Long getBookInventoryId() {
		return bookInventoryId;
	}

	public void setBookInventoryId(Long bookInventoryId) {
		this.bookInventoryId = bookInventoryId;
	}

	public long getOrderId() {
		return orderId;
	}

	public void setOrderId(long orderId) {
		this.orderId = orderId;
	}

	public Long getBookId() {
		return bookId;
	}

	public void setBookId(Long bookId) {
		this.bookId = bookId;
	}

	

	

	public LocalDate getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDate createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDate getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDate updatedAt) {
		this.updatedAt = updatedAt;
	}

	public Long getAllocationInventory() {
		return allocationInventory;
	}

	public void setAllocationInventory(Long allocationInventory) {
		this.allocationInventory = allocationInventory;
	}

	public Long getBalanceInventory() {
		return balanceInventory;
	}

	public void setBalanceInventory(Long balanceInventory) {
		this.balanceInventory = balanceInventory;
	}

	public String getYears() {
		return years;
	}

	public void setYears(String years) {
		this.years = years;
	}

	public Long getSpecialschoolId() {
		return specialschoolId;
	}

	public void setSpecialschoolId(Long specialschoolId) {
		this.specialschoolId = specialschoolId;
	}

	
	
}
