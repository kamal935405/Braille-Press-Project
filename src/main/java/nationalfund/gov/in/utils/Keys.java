package nationalfund.gov.in.utils;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Keys {
	
	@Value("${fileUploadSchool}")
	private String fileUploadSchool;

	public String getFileUploadSchool() {
		return fileUploadSchool;
	}

	public void setFileUploadSchool(String fileUploadSchool) {
		this.fileUploadSchool = fileUploadSchool;
	}
	
}
