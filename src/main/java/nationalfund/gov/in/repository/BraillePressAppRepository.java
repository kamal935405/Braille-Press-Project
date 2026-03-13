package nationalfund.gov.in.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import jakarta.transaction.Transactional;
import nationalfund.gov.in.dto.OrganizationDTO;
import nationalfund.gov.in.dto.ApplicationRemkarksDTO;
import nationalfund.gov.in.model.BraillePressMaster;

@Repository
public interface BraillePressAppRepository extends JpaRepository<BraillePressMaster, Long>{

 //   BraillePressMaster findByorgappID(Long orgappID);
	
//	
//	@Transactional
//    @Modifying
//    @Query("UPDATE orgappID e SET e.Status = :newValue WHERE e.app1stdetailsId = :id")
//    void changeStatusById(Long id, String newValue);
//	
    
    
//    @Transactional
//    @Modifying
//    @Query("UPDATE BraillePressMaster e SET e.Status = :newValue WHERE e.orgappID = :id")
//    void changeStatusById(Long id, String newValue);
//    

	List<BraillePressMaster> findAll();

	@Query("Select bp from BraillePressMaster bp WHERE bp.braillpressId = :braillid")
	BraillePressMaster findByBraillpressId(@Param("braillid") Long braillid);

	BraillePressMaster findByUserId(Long userId);

	BraillePressMaster findBycontactmailId(String email);

//	List<BraillePressMaster> findByuserId(Long userId);
}
