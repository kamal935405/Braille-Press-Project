package nationalfund.gov.in.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="district")


public class DistrictMaster {
	

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id")
	private Long districtId;
	
	
	@Column(name="district_lgdcode")
	private Long lgddistrictCode;
	
	@Column(name="district_name")
	private String districtName;
	
	
	@Column(name="state_lgdcode")
	private Long statelgdCode;
	
		

	public Long getDistrictId() {
		return districtId;
	}

	public void setDistrictId(Long districtId) {
		this.districtId = districtId;
	}
	
	public String getDistrictName() {
		return districtName;
	}

	public void setDistrictName(String districtName) {
		this.districtName = districtName;
	}

	public Long getLgddistrictCode() {
		return lgddistrictCode;
	}

	public void setLgddistrictCode(Long lgddistrictCode) {
		this.lgddistrictCode = lgddistrictCode;
	}

	


}
