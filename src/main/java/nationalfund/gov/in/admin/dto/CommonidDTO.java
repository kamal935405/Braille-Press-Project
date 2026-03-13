package nationalfund.gov.in.admin.dto;

import org.springframework.stereotype.Component;

@Component
public class CommonidDTO {
	
	private String encryptedId;

	public String getEncryptedId() {
		return encryptedId;
	}

	public void setEncryptedId(String encryptedId) {
		this.encryptedId = encryptedId;
	}
	

}
