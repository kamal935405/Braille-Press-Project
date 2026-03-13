package nationalfund.gov.in.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import nationalfund.gov.in.model.ClassMaster;
import nationalfund.gov.in.repository.ClassAppRepository;
import nationalfund.gov.in.service.ClassAppService;

@Service
public class ClassAppServiceImpl implements ClassAppService{

	@Autowired
	private ClassAppRepository classappRepository;
	
	@Override
	public List<ClassMaster> findAll() {
		// TODO Auto-generated method stub
		return classappRepository.findAll();
	}

}
