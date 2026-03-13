package nationalfund.gov.in.admin.service;

import java.util.List;

import org.springframework.stereotype.Service;

import nationalfund.gov.in.model.ClassMaster;

@Service
public interface ClassMasterService {
	
	List<ClassMaster> findAll();
//
//	StudentMaster findform3ById(Long app3rddetailsId);
//
//	void changeStatusById(Long app3rddetailsId);
//
//	void changeStatusById1(Long app3rddetailsId);

	ClassMaster findByClassId(Long classId);

	
}
