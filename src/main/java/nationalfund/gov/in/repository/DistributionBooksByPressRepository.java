package nationalfund.gov.in.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import nationalfund.gov.in.dto.DistributionBooksByPressDTO;
import nationalfund.gov.in.model.DistributionByBPToSchool;

@Repository
public interface DistributionBooksByPressRepository extends JpaRepository<DistributionByBPToSchool, Long>{

	void save(List<DistributionByBPToSchool> distbyBPList);

	
	@Query("SELECT org FROM DistributionByBPToSchool org WHERE org.orderId = :orderId")
	List<DistributionByBPToSchool> getallformList(Long orderId);

	

	
}