package nationalfund.gov.in.admin.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import nationalfund.gov.in.model.StudentMaster;

@Repository
public interface StudentAppAdminRepository extends JpaRepository<StudentMaster, Long>{

	

}
