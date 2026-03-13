package nationalfund.gov.in.model;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="publications")

public class Publication {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id")
	public Long pubId;
	
	
	@Column(name="book_id")
	private String bookId;
	
	@Column(name="braille_press_id")
	private String braillepressId;
	
	@Column(name="year")
	private String Year;
	
	@Column(name="no_of_books")
	private String noofBooks;
	
	@Column(name="no_of_pages")
	private String noofPages;
	
	@Column(name="created_at")
	private Date createdAt;

	@Column(name="update_at")
	private Date updateAt;

	public Long getPubId() {
		return pubId;
	}

	public void setPubId(Long pubId) {
		this.pubId = pubId;
	}

	public String getBookId() {
		return bookId;
	}

	public void setBookId(String bookId) {
		this.bookId = bookId;
	}

	public String getYear() {
		return Year;
	}

	public void setYear(String year) {
		Year = year;
	}

	public String getNoofBooks() {
		return noofBooks;
	}

	public void setNoofBooks(String noofBooks) {
		this.noofBooks = noofBooks;
	}

	public String getNoofPages() {
		return noofPages;
	}

	public void setNoofPages(String noofPages) {
		this.noofPages = noofPages;
	}

	public Date getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Date createdAt) {
		this.createdAt = createdAt;
	}

	public Date getUpdateAt() {
		return updateAt;
	}

	public void setUpdateAt(Date updateAt) {
		this.updateAt = updateAt;
	}

		
	
}
