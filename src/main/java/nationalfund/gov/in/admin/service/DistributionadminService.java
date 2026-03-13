package nationalfund.gov.in.admin.service;

import java.util.List;

import org.springframework.stereotype.Service;

import nationalfund.gov.in.dto.OrganizationDTO;
import nationalfund.gov.in.dto.ApplicationRemkarksDTO;
import nationalfund.gov.in.model.BraillePressMaster;
import nationalfund.gov.in.model.DistributionMaster;
import nationalfund.gov.in.service.BraillePressAppService;

@Service
public interface DistributionadminService {

	List<BraillePressMaster> findAll();
	
	BraillePressMaster findByorgappID(Long orgappID);



	 List<Object[]> findByDistId(Long braillepressId, Long schoolId);
	
//	void changeStatusById(Long orgappID, String statusa);




	
}
