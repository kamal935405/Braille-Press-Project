package nationalfund.gov.in.admin.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;


import nationalfund.gov.in.model.SpecialSchoolApp;

@Service
public interface SchoolAppadminService {
	
	List<SpecialSchoolApp> findAll();
	
	SpecialSchoolApp findform2ById(Long applform2Id);

	void changeStatusById(Long applform2Id, String statusa);

	Page<SpecialSchoolApp> getAllSchool(int pageNo, int pageSize);

	SpecialSchoolApp findByschoolId(Long schoolId);

}
