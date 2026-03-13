package nationalfund.gov.in.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import nationalfund.gov.in.model.BooksRequestBySchoolToBraillePress;
import nationalfund.gov.in.model.BooksRequestToBraillePress;
import nationalfund.gov.in.model.SpecialSchoolApp;


@Repository
public interface BooksRequestToBraillePressRepository extends JpaRepository<BooksRequestToBraillePress, Long>{


	BooksRequestToBraillePress findByRequestId(long requestId);



	List<BooksRequestToBraillePress> findBybraillepressId(Long braillpressId);



	



}
