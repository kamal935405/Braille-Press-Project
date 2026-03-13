package nationalfund.gov.in.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import jakarta.validation.Valid;
import nationalfund.gov.in.dto.StudentDTO;
import nationalfund.gov.in.model.StudentMaster;

@Repository
public interface StudentRepository extends JpaRepository<StudentMaster, Long>{

	List<StudentMaster> findByschoolId(Long schoolId);

	List<StudentMaster> findAll();
	
	@Query(value = "SELECT s.id, s.student_name " +
            "FROM student s " +
            "WHERE s.student_class = :classid AND s.school_id = :schoolId", 
    nativeQuery = true)
	List<Object[]> findStudentBystudentClass(@Param("classid") Long classid, @Param("schoolId") Long schoolId );

	
	@Query("SELECT COUNT(stu) FROM StudentMaster stu WHERE stu.schoolId = :userId")
	Long totalStudent(Long userId);

	@Query(value = "SELECT s.*, bm.book_name as bookName " +
            "FROM student s " +
			"left Join distribution dis on s.id = dis.student_id "+
            "left Join book_master bm on dis.book_id = bm.id "+
            "WHERE s.id = :studentId", 
    nativeQuery = true)
	List<Object[]> findbystudentId(Long studentId);

	@Query("SELECT s FROM StudentMaster s WHERE s.studentUDID = :udid")
	StudentMaster findBystudentUDID(String udid);

	StudentMaster findBystudentId(Long studentId);

	StudentMaster findBystudentIdAndSchoolId(Long studentId, Long schoolId);

	
}
