package nationalfund.gov.in.admin.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import jakarta.transaction.Transactional;
import nationalfund.gov.in.model.BooksRequestBySchoolToBraillePress;
import nationalfund.gov.in.model.BooksRequestToBraillePress;
import nationalfund.gov.in.model.ReleaserequesttoSchool;

@Repository
public interface requestRaiseStoBPadminRepository extends JpaRepository<BooksRequestToBraillePress, Long>{

	@Query("SELECT bp FROM BooksRequestToBraillePress bp WHERE bp.braillepressId = :braillepressid AND status!='completed'")
	List<BooksRequestToBraillePress> getallList(Long braillepressid);

	
	@Query("SELECT bp FROM BooksRequestBySchoolToBraillePress bp WHERE bp.requestId = :requestid")
	List<BooksRequestBySchoolToBraillePress>  getallDetails(Long requestid);

	@Modifying
    @Transactional
    @Query("UPDATE BooksRequestToBraillePress r SET r.status ='completed' WHERE r.requestId = :requestId")
	void changeByRequestId(@Param("requestId") Long requestId);
	




}

