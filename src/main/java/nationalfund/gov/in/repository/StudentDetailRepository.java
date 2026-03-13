package nationalfund.gov.in.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import nationalfund.gov.in.model.StudentClass;

@Repository
public interface StudentDetailRepository extends JpaRepository<StudentClass, Long>{
	
	
}
