package nationalfund.gov.in.admin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import nationalfund.gov.in.model.SpecialSchoolApp;

@Repository
public interface SchoolAppAdminRepository extends JpaRepository<SpecialSchoolApp, Long> {

	SpecialSchoolApp findBySchoolId(Long schoolId);

	

//	@Query("Select ss from SpecialSchoolApp ss WHERE ss.schoolId = :schoolId")
//	SpecialSchoolApp findBySchoolId(@Param("schoolId") Long schoolId);

}
