package nationalfund.gov.in.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import jakarta.transaction.Transactional;
import nationalfund.gov.in.dto.OrganizationDTO;
import nationalfund.gov.in.model.BooksMaster;
import nationalfund.gov.in.model.StudentMaster;

@Repository
public interface IndividualAppRepository extends JpaRepository<StudentMaster, Long>{

//	StudentMaster findByapp3rddetailsId(Long app1stdetailsId);
//
//	List<StudentMaster> findByuserId(Long userId);
//
//	StudentMaster save(OrganizationDTO annexureform1stDTO);
//
//	
//	@Transactional
//	@Modifying
//	@Query("UPDATE IndividualApp SET inStatus = :reject WHERE id = :yourVariable")
//	BooksMaster changeStatusById( long yourVariable );
//	
//	
//	@Modifying
//	@Query("UPDATE IndividualApp SET inStatus = :reject WHERE id = :yourVariable")
//	BooksMaster changeStatusById1( long yourVariable );
//

	

}
