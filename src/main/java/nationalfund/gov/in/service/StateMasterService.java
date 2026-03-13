package nationalfund.gov.in.service;

import java.util.List;

import org.springframework.stereotype.Service;

import nationalfund.gov.in.model.DistrictMaster;
import nationalfund.gov.in.model.StateMaster;

@Service
public interface StateMasterService {
	List<StateMaster> findAll();
	List<DistrictMaster> getListBylgdCodeState(Long lgdCodeState);
}
