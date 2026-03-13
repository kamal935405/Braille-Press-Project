package nationalfund.gov.in.model;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="braille_press_master2")
public class BraillePressMaster {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id")
	public Long braillpressId;
	
	
	@Column(name="user_id")
	private Long userId;
	
	
	@Column(name="braille_press_name")
	private String braillepressName;
	
	@Column(name="address")
	private String Address;
	
	@Column(name="district_id")
	private String districtId;
	
	
	@Column(name="state_id")
	private String stateId;

	@Column(name="pin_code")
	private Long pinCode;
	
	@Column(name="contact_person")
	private String contactPerson;
	
	@Column(name="contact_emailid")
	private String contactmailId;
	
	@Column(name="contact_mobile")
	private String contactMobile;
	
	@Column(name="board_affilattion")
	private String boardAffilattion;
	
//	@Column(name="created_at")
//	private Date createdAt;
//	
//	@Column(name="updated_at")
//	private Date updateAt;

	
	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getBraillepressName() {
		return braillepressName;
	}

	public void setBraillepressName(String braillepressName) {
		this.braillepressName = braillepressName;
	}

	public String getAddress() {
		return Address;
	}

	public void setAddress(String address) {
		Address = address;
	}

	public String getDistrictId() {
		return districtId;
	}

	public void setDistrictId(String districtId) {
		this.districtId = districtId;
	}

	public String getStateId() {
		return stateId;
	}

	public void setStateId(String stateId) {
		this.stateId = stateId;
	}

	public Long getPinCode() {
		return pinCode;
	}

	public void setPinCode(Long pinCode) {
		this.pinCode = pinCode;
	}

	public String getContactPerson() {
		return contactPerson;
	}

	public void setContactPerson(String contactPerson) {
		this.contactPerson = contactPerson;
	}

	public String getContactmailId() {
		return contactmailId;
	}

	public void setContactmailId(String contactmailId) {
		this.contactmailId = contactmailId;
	}

	public String getContactMobile() {
		return contactMobile;
	}

	public void setContactMobile(String contactMobile) {
		this.contactMobile = contactMobile;
	}

	public String getBoardAffilattion() {
		return boardAffilattion;
	}

	public void setBoardAffilattion(String boardAffilattion) {
		this.boardAffilattion = boardAffilattion;
	}

	public Long getBraillpressId() {
		return braillpressId;
	}

	public void setBraillpressId(Long braillpressId) {
		this.braillpressId = braillpressId;
	}

	
	
	
//	public Date getCreatedAt() {
//		return createdAt;
//	}
//
//	public void setCreatedAt(Date createdAt) {
//		this.createdAt = createdAt;
//	}
//
//	public Date getUpdateAt() {
//		return updateAt;
//	}
//
//	public void setUpdateAt(Date updateAt) {
//		this.updateAt = updateAt;
//	}
	
}
