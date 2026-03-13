package nationalfund.gov.in.admin.service;

import java.util.List;

import nationalfund.gov.in.model.StudentMaster;


public interface annform4thService {
	
	List<StudentMaster> findAll();
	
	StudentMaster findform4ById(Long app1stdetailsId);
}
