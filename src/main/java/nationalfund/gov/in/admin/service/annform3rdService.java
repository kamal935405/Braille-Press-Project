package nationalfund.gov.in.admin.service;

import java.util.List;

import nationalfund.gov.in.model.StudentMaster;

public interface annform3rdService {
	
	List<StudentMaster> findAll();

	StudentMaster findform3ById(Long app3rddetailsId);

	void changeStatusById(Long app3rddetailsId);

	void changeStatusById1(Long app3rddetailsId);

	
}
