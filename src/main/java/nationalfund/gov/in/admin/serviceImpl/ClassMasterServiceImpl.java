package nationalfund.gov.in.admin.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import nationalfund.gov.in.admin.service.ClassMasterService;
import nationalfund.gov.in.model.ClassMaster;
import nationalfund.gov.in.repository.ClassMasterRepository;

@Service
public class ClassMasterServiceImpl implements ClassMasterService{

	@Autowired
	ClassMasterRepository classmasterRepository;
	
	@Override
	public List<ClassMaster> findAll() {
		// TODO Auto-generated method stub
		return classmasterRepository.findAll();
	}

	@Override
	public ClassMaster findByClassId(Long classId) {
	    return classmasterRepository.findById(classId)
	            .orElseThrow(() -> new EntityNotFoundException("ClassMaster not found for id: " + classId));
	}


}
