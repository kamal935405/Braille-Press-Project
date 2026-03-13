package nationalfund.gov.in.service;

import java.util.List;

import org.springframework.stereotype.Service;

import nationalfund.gov.in.model.SpecialSchoolApp;

@Service
public interface SchoolAppService {

	SpecialSchoolApp findByUserId(Long userId);

	List<SpecialSchoolApp> findAll();


	SpecialSchoolApp findByschoolId(Long schoolId);

	List<SpecialSchoolApp> findSchoolbyBP(Long userId);

}
