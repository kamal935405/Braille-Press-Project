package nationalfund.gov.in.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import jakarta.transaction.Transactional;

import nationalfund.gov.in.dto.SpecialSchoolDTO;
import nationalfund.gov.in.model.DistrictMaster;
import nationalfund.gov.in.model.SpecialSchoolApp;

@Repository
public interface SchoolAppRepository extends JpaRepository<SpecialSchoolApp, Long>{

	
	SpecialSchoolApp findByschoolId(Long schoolId);
	

	SpecialSchoolApp save(SpecialSchoolDTO specialschoolDTO);


	
	List<SpecialSchoolApp> findAll();


	SpecialSchoolApp findByUserId(Long userId);


	SpecialSchoolApp findBySchoolId(Long schoolId);

	@Query("SELECT org FROM SpecialSchoolApp org WHERE org.userId = :userId")
	List<SpecialSchoolApp> findSchoolbyBP(Long userId);

	
	

	@Query("SELECT org FROM SpecialSchoolApp org WHERE org.districtId = :districtid")
	List<SpecialSchoolApp> getListBySchoolDistrictId2(Long districtid);


//	@Transactional
//    @Modifying
//    @Query("UPDATE SpecialSchoolApp e SET e.status = :newValue WHERE e.specialsID = :id")
//    void changeStatusById(Long id, String newValue);
}
