package nationalfund.gov.in.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.security.access.method.P;
import org.springframework.stereotype.Repository;

import nationalfund.gov.in.model.DistributionMaster;
import nationalfund.gov.in.model.StudentMaster;

@Repository
public interface DistributionRepository extends JpaRepository<DistributionMaster, Long>{

    @Query("SELECT bp FROM DistributionMaster bp JOIN bp.studentId s JOIN bp.bookmaster b WHERE s.id = :studentId")
	List<DistributionMaster> findbookBystudentId(Long studentId);

    @Query(value = "SELECT dm.id AS distributionId, dm.special_school_id AS specialschoolId, " +
            "s.student_name AS studentName, dm.book_id AS bookId, bm.book_name AS bookName, bm.book_noofpage AS booknoofPage " +
            "FROM distribution dm " +
            "JOIN student s ON dm.student_id = s.id " +
            "JOIN book_master bm ON dm.book_id = bm.id " +
            "WHERE dm.braille_press_id = :userId AND dm.special_school_id = :schoolId", nativeQuery = true)
     List<Object[]>  findbookBystudentId( Long userId,Long schoolId);



	//List<DistributionMaster> findByStudentIdAndSpecialschoolId(Long studentId, Long specialschoolId);

	@Query("SELECT d FROM DistributionMaster d WHERE d.studentId.id = :studentId AND d.specialschoolId = :specialschoolId")
    List<DistributionMaster> findByStudentIdAndSpecialschoolId(@Param("studentId") Long studentId, @Param("specialschoolId") Long specialschoolId);
     
	
//	@Query(value="Select dist.*, bm.book_name as bookName from distribution dist LEFT JOIN book_master bm on dist.book_id=bm.id WHERE dist.student_id = ?", nativeQuery=true)
//	List<DistributionMaster> findbookBystudentId(Long studentId);

}
