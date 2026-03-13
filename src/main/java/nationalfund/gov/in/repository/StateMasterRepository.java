package nationalfund.gov.in.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import nationalfund.gov.in.model.StateMaster;

@Repository
public interface StateMasterRepository extends JpaRepository<StateMaster, Long>{
	
	StateMaster findBylgdCodeState (Long lgdCodeState);

}
