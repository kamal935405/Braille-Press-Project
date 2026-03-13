package nationalfund.gov.in.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import jakarta.validation.Valid;
import nationalfund.gov.in.dto.DistributionStudentDTO;
import nationalfund.gov.in.model.DistributionByBPToSchool;
import nationalfund.gov.in.model.DistributionMaster;
import nationalfund.gov.in.model.SpecialSchoolApp;

@Service
public interface DistStudentService {

	DistributionStudentDTO save(@Valid DistributionStudentDTO distributionStudentDTO, SpecialSchoolApp school);

	List<DistributionMaster> findbookBystudentId(Long studentId);

	List<Map<String, Object>> findbookBystudentId(Long userId, Long schoolId);

	List<DistributionMaster> findbookBystudentIdAndspecialschoolId(Long studentId, Long schoolId);

}
