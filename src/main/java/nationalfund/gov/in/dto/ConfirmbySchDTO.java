package nationalfund.gov.in.dto;

import org.springframework.web.multipart.MultipartFile;

public class ConfirmbySchDTO {

	
	private String confirmbyschupload;
	
	private MultipartFile confirmbyschupload_path;

	public String getConfirmbyschupload() {
		return confirmbyschupload;
	}

	public void setConfirmbyschupload(String confirmbyschupload) {
		this.confirmbyschupload = confirmbyschupload;
	}

	public MultipartFile getConfirmbyschupload_path() {
		return confirmbyschupload_path;
	}

	public void setConfirmbyschupload_path(MultipartFile confirmbyschupload_path) {
		this.confirmbyschupload_path = confirmbyschupload_path;
	}
	
}
