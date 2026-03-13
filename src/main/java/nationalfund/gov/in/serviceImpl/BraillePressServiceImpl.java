package nationalfund.gov.in.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import nationalfund.gov.in.dto.ApplicationRemkarksDTO;
import nationalfund.gov.in.model.BooksMaster;
import nationalfund.gov.in.model.BraillePressMaster;
import nationalfund.gov.in.repository.BraillePressAppRepository;
import nationalfund.gov.in.service.BraillePressAppService;

@Service
public class BraillePressServiceImpl implements BraillePressAppService {

	
	@Autowired 
	private BraillePressAppRepository braillepressappRepository;	
	
	
	
	@Override
	public BraillePressMaster getorgappID(Long orgappID) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public BooksMaster getListofapporgbyID(Long applicantID) {
		// TODO Auto-generated method stub
		return null;
	}

//	@Override
//	public List<BraillePressMaster> getallformList(Long userId) {
//		// TODO Auto-generated method stub
//		return braillepressappRepository.findByuserId(userId);
//	}

	@Override
	public List<BraillePressMaster> findAll() {
		// TODO Auto-generated method stub
		return braillepressappRepository.findAll();
	}

	

	@Override
	public BraillePressMaster findBybraillpressId(Long braillepressId) {
		// TODO Auto-generated method stub
		return braillepressappRepository.findByBraillpressId(braillepressId);
	}

	@Override
	public BraillePressMaster findByUserId(Long userId) {
		return braillepressappRepository.findByUserId(userId);
	}

	@Override
	public BraillePressMaster findBybraillpressEmailId(String email) {
		return braillepressappRepository.findBycontactmailId(email);
	}
	
	

	

}
