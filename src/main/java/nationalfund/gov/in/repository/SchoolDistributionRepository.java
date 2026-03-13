package nationalfund.gov.in.repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import nationalfund.gov.in.model.DistributionByBPToSchool;
import nationalfund.gov.in.model.DistributionByBPToSchoolOrder;
import nationalfund.gov.in.model.DistrictMaster;

@Repository
public interface SchoolDistributionRepository  extends JpaRepository<DistributionByBPToSchoolOrder, Long>{


	@Query("SELECT bp FROM DistributionByBPToSchoolOrder bp WHERE bp.school.schoolId = :specialschoolId")
	List<DistributionByBPToSchoolOrder> findByspecialschoolId(Long specialschoolId);

	@Query(value="SELECT dsm.id as id, bm.book_name as bookName, dbto.quantity as Quantity FROM distributionby_bp_toschool_order dsm "
	     		+ "LEFT JOIN distributionby_bp_toschool dbto ON dsm.id = dbto.order_id "
	     		+ "LEFT JOIN book_master bm ON dbto.book_id = bm.id "
	     		+ "where dsm.id=?", nativeQuery = true)
       List<Map<String, Object>> getAllBookAllocationByOrderId(Long orderId);

	Optional<DistributionByBPToSchoolOrder> findByOrderId(long parseLong);

	

	

	

	
}
	