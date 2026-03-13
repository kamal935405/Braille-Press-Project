package nationalfund.gov.in.admin.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import nationalfund.gov.in.model.BooksMaster;
import nationalfund.gov.in.model.SpecialSchoolApp;
import nationalfund.gov.in.model.StudentMaster;

@Service
public interface StudentAppAdminService {
	
	List<StudentMaster> findAll();

	Page<StudentMaster> getAllStudent(int pageNo, int pageSize);

	
//	StudentMaster findform2ById(Long applform2Id);

//	void changeStatusById(Long applform2Id, String statusa);

	

}
