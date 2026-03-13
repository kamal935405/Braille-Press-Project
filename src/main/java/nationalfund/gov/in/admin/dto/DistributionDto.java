package nationalfund.gov.in.admin.dto;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class DistributionDto {


	public Long distId;

	private Long bookId;
	
	private String specialschoolId;
	
	private Long studentId;
	
	
	private String Year;
	
	
	private Date createdAt;

	
	private Date updatedAt;


}
