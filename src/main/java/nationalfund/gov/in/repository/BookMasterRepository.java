package nationalfund.gov.in.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import nationalfund.gov.in.model.BooksMaster;

public interface BookMasterRepository extends JpaRepository<BooksMaster, Long>{

	Optional<BooksMaster> findBybookId(Long bookId);

	

}
