package nationalfund.gov.in.model;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="principals")
public class PrincipalMaster {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id")
	public Long principalId;

	@Column(name="principal_name")
	private String principalName;
	
	@Column(name="principal_school_id")
	private String principalschoolId;
	
	@Column(name="principal_mobile_number")
	private String principalmobileNumber;
	
	@Column(name="principal_email_id")
	private String principalemailId;
	
	@Column(name="created_at")
	private Date createdAt;
	
	@Column(name="updated_at")
	private Date updatedAt;

	public Long getPrincipalId() {
		return principalId;
	}

	public void setPrincipalId(Long principalId) {
		this.principalId = principalId;
	}

	public String getPrincipalName() {
		return principalName;
	}

	public void setPrincipalName(String principalName) {
		this.principalName = principalName;
	}

	public String getPrincipalschoolId() {
		return principalschoolId;
	}

	public void setPrincipalschoolId(String principalschoolId) {
		this.principalschoolId = principalschoolId;
	}

	public String getPrincipalmobileNumber() {
		return principalmobileNumber;
	}

	public void setPrincipalmobileNumber(String principalmobileNumber) {
		this.principalmobileNumber = principalmobileNumber;
	}

	public String getPrincipalemailId() {
		return principalemailId;
	}

	public void setPrincipalemailId(String principalemailId) {
		this.principalemailId = principalemailId;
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
	
}
