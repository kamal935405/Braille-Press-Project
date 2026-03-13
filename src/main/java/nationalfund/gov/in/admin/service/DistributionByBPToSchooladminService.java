package nationalfund.gov.in.admin.service;

import org.springframework.stereotype.Service;
import nationalfund.gov.in.admin.dto.DistributionDTObybptoSchool;
import nationalfund.gov.in.model.DistributionByBPToSchool;

@Service
public interface DistributionByBPToSchooladminService {

	DistributionByBPToSchool findByDistId(Long braillepressId, Long schoolId);

	DistributionDTObybptoSchool save(DistributionDTObybptoSchool distdtobybptoSchool);

	



	
}
