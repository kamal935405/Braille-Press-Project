package nationalfund.gov.in.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import nationalfund.gov.in.model.ClassMaster;

@Repository
public interface ClassMasterRepository extends JpaRepository<ClassMaster, Long>{

	ClassMaster findByClassId(Long classId);

	
}
