package nationalfund.gov.in.admin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import nationalfund.gov.in.model.BooksRequestToBraillePress;

@Repository
public interface BooksRequestToBPAdminRepository extends JpaRepository<BooksRequestToBraillePress, Long> {
	

}
