package nationalfund.gov.in.model;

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
@Table(name="releaserequest_bp_toschool")
public class ReleaserequesttoSchool {
	
		
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		@Column(name = "id")
		public Long booksRequestId;
		
		@Column(name = "request_id")
		private long requestId;

		@Column(name = "braille_press_id")
		private Long braillepressId;
		
		@Column(name="special_school_id")
		private Long specialSchoolId;
		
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

		public Long getBooksRequestId() {
			return booksRequestId;
		}

		public void setBooksRequestId(Long booksRequestId) {
			this.booksRequestId = booksRequestId;
		}

		public long getRequestId() {
			return requestId;
		}

		public void setRequestId(long requestId) {
			this.requestId = requestId;
		}

		public Long getBraillepressId() {
			return braillepressId;
		}

		public void setBraillepressId(Long braillepressId) {
			this.braillepressId = braillepressId;
		}

		public Long getSpecialSchoolId() {
			return specialSchoolId;
		}

		public void setSpecialSchoolId(Long specialSchoolId) {
			this.specialSchoolId = specialSchoolId;
		}

		public Long getQuantity() {
			return Quantity;
		}

		public void setQuantity(Long quantity) {
			Quantity = quantity;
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

		public LocalDate getCreatedAt() {
			return createdAt;
		}

		public void setCreatedAt(LocalDate createdAt) {
			this.createdAt = createdAt;
		}
	}