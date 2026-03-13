package nationalfund.gov.in.service;

import java.util.List;

import org.springframework.stereotype.Service;

import nationalfund.gov.in.model.BooksMaster;
import nationalfund.gov.in.model.BraillePressMaster;

@Service
public interface BraillePressAppService {
	
	BraillePressMaster getorgappID(Long orgappID);

	BooksMaster getListofapporgbyID(Long applicantID);

	//List<BraillePressMaster> getallformList(Long userId);

	List<BraillePressMaster> findAll();

	BraillePressMaster findBybraillpressId(Long braillepressId);

	BraillePressMaster findByUserId(Long userId);

	BraillePressMaster findBybraillpressEmailId(String email);
	

}
