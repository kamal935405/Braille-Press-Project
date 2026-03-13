package nationalfund.gov.in.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import nationalfund.gov.in.model.BooksMaster;
import nationalfund.gov.in.model.StudentMaster;

public interface BookAppRepository extends JpaRepository<BooksMaster, Long>{

	@Query("SELECT org FROM BooksMaster org WHERE org.bookClass = :classid")
	List<BooksMaster> findBookBystudentClass(@Param("classid") Long classid);

	@Query("SELECT org FROM BooksMaster org WHERE org.bookClass = :classid and org.bookLanguage = :language")
	List<BooksMaster> findBookBybookLanguage(@Param("language") String language, @Param("classid") String classid);

	Optional<BooksMaster> findByBookId(Long bookId);

}
