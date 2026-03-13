package nationalfund.gov.in.admin.dto;

import java.sql.Date;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import nationalfund.gov.in.model.DistributionByBPToSchool;
import nationalfund.gov.in.model.DistributionMaster;

public class DistributionDTObybptoSchool {
	
	public Long distId;

	private Long bookId;
	
	private Long specialschoolId;
	
	private Long quantity;
	
	private Long classId;
	
	private String medium;
	
	private String Year;
	
	
	private Date createdAt;

	
	private Date updatedAt;


	List<DistributionMaster> distributiontoBPList;
	
	
	


	public List<DistributionMaster> getDistributiontoBPList() {
		return distributiontoBPList;
	}


	public void setDistributiontoBPList(List<DistributionMaster> distributiontoBPList) {
		this.distributiontoBPList = distributiontoBPList;
	}


	public Long getDistId() {
		return distId;
	}


	public void setDistId(Long distId) {
		this.distId = distId;
	}


	public Long getBookId() {
		return bookId;
	}


	public void setBookId(Long bookId) {
		this.bookId = bookId;
	}


	public Long getSpecialschoolId() {
		return specialschoolId;
	}


	public void setSpecialschoolId(Long specialschoolId) {
		this.specialschoolId = specialschoolId;
	}


	public String getYear() {
		return Year;
	}


	public void setYear(String year) {
		Year = year;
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


	public Long getQuantity() {
		return quantity;
	}


	public void setQuantity(Long quantity) {
		this.quantity = quantity;
	}


	public Long getClassId() {
		return classId;
	}


	public void setClassId(Long classId) {
		this.classId = classId;
	}


	public String getMedium() {
		return medium;
	}


	public void setMedium(String medium) {
		this.medium = medium;
	}

}
