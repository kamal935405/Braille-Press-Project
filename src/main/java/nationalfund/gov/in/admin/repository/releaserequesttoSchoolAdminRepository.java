package nationalfund.gov.in.admin.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import nationalfund.gov.in.dto.distrequestitemDTO;
import nationalfund.gov.in.model.ReleaserequesttoSchool;

@Repository
public interface releaserequesttoSchoolAdminRepository extends JpaRepository<ReleaserequesttoSchool, Long>{
	

	List<ReleaserequesttoSchool> save(List<ReleaserequesttoSchool> distributedList);
}
