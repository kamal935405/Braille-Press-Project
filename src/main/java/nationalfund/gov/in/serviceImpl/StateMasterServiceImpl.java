package nationalfund.gov.in.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import nationalfund.gov.in.model.DistrictMaster;
import nationalfund.gov.in.model.StateMaster;
import nationalfund.gov.in.repository.DistrictMasterRepository;
import nationalfund.gov.in.repository.StateMasterRepository;
import nationalfund.gov.in.service.StateMasterService;

@Service
public class StateMasterServiceImpl implements StateMasterService{

	@Autowired 
	private StateMasterRepository stateRepo;
	
	@Autowired 
	private DistrictMasterRepository districtRepo;
	
	@Override
	public List<StateMaster> findAll() {
		return stateRepo.findAll();
	}

	@Override
	public List<DistrictMaster> getListBylgdCodeState(Long lgdstateCode) {
		// TODO Auto-generated method stub
		/* return districtRepo.findDistrictBylgddistrictCode(lgdstateCode); */
		return null;
	}

	
}

