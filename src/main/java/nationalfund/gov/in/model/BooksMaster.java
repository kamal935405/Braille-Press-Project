package nationalfund.gov.in.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;


@Entity
@Table(name="book_master")
@Data
public class BooksMaster {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id")
	public Long bookId;
	
	@Column(name="user_id")
	private Long userId;
	
	@Column(name="book_name")
	private String bookName;
	
	@Column(name="book_category")
	private String bookCategory;
	
	@Column(name="book_noofpage")
	private Long booknoofPage;
	
	@Column(name="book_class")
	private String bookClass;
	
	@Column(name="book_pdffile")
	private String bookpdfFile;
	
	@Column(name="book_language")
	private String bookLanguage;
	
	@Column(name="created_at")
	private Date createdAt;
	
	
	@Column(name="updated_at")
	private Date updatedAt;


	public Long getUserId() {
		return userId;
	}


	public void setUserId(Long userId) {
		this.userId = userId;
	}


	public String getBookName() {
		return bookName;
	}


	public void setBookName(String bookName) {
		this.bookName = bookName;
	}


	public String getBookCategory() {
		return bookCategory;
	}


	public void setBookCategory(String bookCategory) {
		this.bookCategory = bookCategory;
	}


	

	public Long getBooknoofPage() {
		return booknoofPage;
	}


	public void setBooknoofPage(Long booknoofPage) {
		this.booknoofPage = booknoofPage;
	}


	public Date getCreatedAt() {
		return createdAt;
	}


	public void setCreatedAt(Date createdAt) {
		this.createdAt = createdAt;
	}


	public Date getUpdatedAt() {
		return updatedAt;
	}


	public void setUpdatedAt(Date updatedAt) {
		this.updatedAt = updatedAt;
	}


	public String getBookClass() {
		return bookClass;
	}


	public void setBookClass(String bookClass) {
		this.bookClass = bookClass;
	}


	public String getBookpdfFile() {
		return bookpdfFile;
	}


	public void setBookpdfFile(String bookpdfFile) {
		this.bookpdfFile = bookpdfFile;
	}


	public String getBookLanguage() {
		return bookLanguage;
	}


	public void setBookLanguage(String bookLanguage) {
		this.bookLanguage = bookLanguage;
	}


	

	public Long getBookId() {
		return bookId;
	}


	public void setBookId(Long bookId) {
		this.bookId = bookId;
	}

		
}
