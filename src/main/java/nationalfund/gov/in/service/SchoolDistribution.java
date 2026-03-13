package nationalfund.gov.in.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import nationalfund.gov.in.dto.ConfirmbySchDTO;
import nationalfund.gov.in.model.DistributionByBPToSchool;
import nationalfund.gov.in.model.DistributionByBPToSchoolOrder;

@Service
public interface SchoolDistribution {

	List<DistributionByBPToSchoolOrder> getAllBookAllocation(Long userId);

	List<Map<String, Object>> getAllBookAllocationByOrderId(Long orderId);

	ConfirmbySchDTO savePDFSchoolForm(ConfirmbySchDTO confirmbyschDTO,String OrderId);

	Boolean isFileUploadedBySchool(Long orderId);
	
	
}
