package nationalfund.gov.in.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import nationalfund.gov.in.model.BookInventory;

@Repository
public interface BookInventoryRepository extends JpaRepository<BookInventory, Long>{

	
	BookInventory findByBookIdAndSpecialschoolId(Long bookId, Long specialschoolId);

	List<BookInventory> findBySpecialschoolId(Long schoolId);

}
