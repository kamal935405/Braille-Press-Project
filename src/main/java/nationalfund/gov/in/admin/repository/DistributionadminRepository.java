package nationalfund.gov.in.admin.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import nationalfund.gov.in.model.DistributionMaster;

@Repository
public interface DistributionadminRepository extends JpaRepository<DistributionMaster, Long>{

	
	
//	@Query("SELECT org FROM DistributionMaster org WHERE org.specialschoolId = :schoolId and org.braillepressId = :braillepressId ")
//	DistributionMaster findByDistId(@Param("braillepressId") Long braillepressId,@Param("schoolId") Long schoolId);

     @Query(value="SELECT bm.book_class, st.student_name, bm.book_name, bm.book_noofpage, dm.* FROM distribution dm "
     		+ "LEFT JOIN student st ON dm.student_id = st.id "
     		+ "LEFT JOIN book_master bm ON dm.book_id = bm.id "
     		+ "group by bm.book_class, st.id, dm.id "
     		+ "having dm.braille_press_id=? AND dm.special_school_id=? ", nativeQuery = true)
     List<Object[]>  findByDistId( Long braillepressId,Long schoolId);

	
}
