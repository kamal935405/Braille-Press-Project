package nationalfund.gov.in.service;

import java.util.List;

import org.springframework.stereotype.Service;

import nationalfund.gov.in.dto.DistributionBooksByPressDTO;
import nationalfund.gov.in.model.DistributionByBPToSchool;

@Service
public interface DistributionBooksByPressService {

	DistributionBooksByPressDTO saveForm(DistributionBooksByPressDTO distributionbooksbypressDTO);

	List<DistributionByBPToSchool> getallformList(Long userId);

}
