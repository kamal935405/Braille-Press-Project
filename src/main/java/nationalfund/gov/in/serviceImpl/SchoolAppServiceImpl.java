package nationalfund.gov.in.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import nationalfund.gov.in.model.SpecialSchoolApp;
import nationalfund.gov.in.repository.SchoolAppRepository;
import nationalfund.gov.in.service.SchoolAppService;


@Service
public class SchoolAppServiceImpl  implements SchoolAppService{

	@Autowired SchoolAppRepository schoolappRepository;
	
	@Override
	public List<SpecialSchoolApp> findAll() {
		// TODO Auto-generated method stub
		return schoolappRepository.findAll();
	}

	@Override
	public SpecialSchoolApp findByUserId(Long userId) {
		// TODO Auto-generated method stub
		return schoolappRepository.findByUserId(userId);
	}

	

	@Override
	public SpecialSchoolApp findByschoolId(Long schoolId) {
		// TODO Auto-generated method stub
		return schoolappRepository.findBySchoolId(schoolId);
	}

	@Override
	public List<SpecialSchoolApp> findSchoolbyBP(Long userId) {
		// TODO Auto-generated method stub
		return schoolappRepository.findSchoolbyBP(userId);
	}

}
