package nationalfund.gov.in.admin.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import nationalfund.gov.in.admin.repository.SchoolAppAdminRepository;
import nationalfund.gov.in.admin.service.SchoolAppadminService;
import nationalfund.gov.in.model.BooksMaster;
import nationalfund.gov.in.model.SpecialSchoolApp;
import nationalfund.gov.in.repository.SchoolAppRepository;


@Service
public class SchoolAppadminServiceImpl implements SchoolAppadminService {
	
	@Autowired
	SchoolAppAdminRepository schoolappadminRepository;

	@Autowired
	SchoolAppRepository schoolappRepository;

	
	@Override
	public List<SpecialSchoolApp> findAll() {
		// TODO Auto-generated method stub
		return schoolappRepository.findAll();
	}

	@Override
	public SpecialSchoolApp findform2ById(Long applform2Id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void changeStatusById(Long applform2Id, String statusa) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Page<SpecialSchoolApp> getAllSchool(int pageNo, int pageSize) {
		// TODO Auto-generated method stub
			// TODO Auto-generated method stub
			Pageable pageable = PageRequest.of(pageNo, pageSize);
		return schoolappadminRepository.findAll(pageable);
	}

	@Override
	public SpecialSchoolApp findByschoolId(Long schoolId) {
		// TODO Auto-generated method stub
		
			return schoolappadminRepository.findBySchoolId(schoolId);
	}

//	@Override
//	public SpecialSchoolApp findform2ById(Long specialsID) {
//		// TODO Auto-generated method stub
//		return  specialschoolRepository.findByspecialsID(specialsID);
//	}
//
//	@Override
//	public void changeStatusById(Long applform2Id, String statusa) {
//		// TODO Auto-generated method stub
//		specialschoolRepository.changeStatusById(applform2Id, statusa);
//	}

}
