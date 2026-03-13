package nationalfund.gov.in.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import nationalfund.gov.in.model.DistributionByBPToSchool;
import nationalfund.gov.in.model.DistributionByBPToSchoolOrder;
import nationalfund.gov.in.model.SpecialSchoolApp;

@Repository
public interface DistributionByBPToSchoolOrderRepository extends JpaRepository<DistributionByBPToSchoolOrder, Long>{
	
	@Query("SELECT dporder FROM DistributionByBPToSchoolOrder dporder WHERE dporder.braillepressId=:braillepressId")
	List<DistributionByBPToSchoolOrder> findDistList(Long braillepressId);

	DistributionByBPToSchoolOrder findBySchool(SpecialSchoolApp specialSchoolApp);

	List<DistributionByBPToSchoolOrder> findByBraillepressIdAndSchool(Long braillepressId, SpecialSchoolApp findByschoolId);
	
	
	


}
