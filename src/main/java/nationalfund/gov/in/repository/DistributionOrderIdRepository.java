package nationalfund.gov.in.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import nationalfund.gov.in.model.DistributionOrderId;

@Repository
public interface DistributionOrderIdRepository extends JpaRepository<DistributionOrderId, Long>{

	
}
