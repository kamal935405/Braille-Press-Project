package nationalfund.gov.in.dto;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import nationalfund.gov.in.model.BooksRequestBySchoolToBraillePress;

public class BooksRequestToBraillePressDto {
	
	private Long braillepressId;
	
	private Long specialschoolId;

	private String year;

	private String disupload;

	private MultipartFile disupload_path1;

	private List<BooksRequestBySchoolToBraillePress> booksRequestList;

	public Long getBraillepressId() {
		return braillepressId;
	}

	public void setBraillepressId(Long braillepressId) {
		this.braillepressId = braillepressId;
	}

	

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public String getDisupload() {
		return disupload;
	}

	public void setDisupload(String disupload) {
		this.disupload = disupload;
	}

	public MultipartFile getDisupload_path1() {
		return disupload_path1;
	}

	public void setDisupload_path1(MultipartFile disupload_path1) {
		this.disupload_path1 = disupload_path1;
	}

	public List<BooksRequestBySchoolToBraillePress> getBooksRequestList() {
		return booksRequestList;
	}

	public void setBooksRequestList(List<BooksRequestBySchoolToBraillePress> booksRequestList) {
		this.booksRequestList = booksRequestList;
	}

	public Long getSpecialschoolId() {
		return specialschoolId;
	}

	public void setSpecialschoolId(Long specialschoolId) {
		this.specialschoolId = specialschoolId;
	}
	
}
