package nationalfund.gov.in.admin.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import nationalfund.gov.in.model.BooksMaster;
import nationalfund.gov.in.model.DistributionByBPToSchool;

@Repository
public interface DistributionByBPToSchooladminRepository extends JpaRepository<DistributionByBPToSchool, Long>{

//	DistributionByBPToSchool findByDistId(Long braillepressId, Long schoolId);
	
	
//	@Query("SELECT org FROM DistributionByBPToSchool org WHERE org.school.schoolId = :schoolId and org.braillepressId = :braillepressId ")
//	
//	DistributionByBPToSchool findByDistId(@Param("braillepressId") Long braillepressId, @Param("schoolId") Long schoolId);
//	
	
	
}
