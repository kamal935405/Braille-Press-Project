package nationalfund.gov.in.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import nationalfund.gov.in.model.BooksRequestBySchoolToBraillePress;
import nationalfund.gov.in.model.BooksRequestToBraillePress;

public interface BooksRequestBySchoolToBraillePressRepository extends JpaRepository<BooksRequestBySchoolToBraillePress, Long>{

	List<BooksRequestBySchoolToBraillePress> findByspecialSchoolId(Long schoolId);

}
