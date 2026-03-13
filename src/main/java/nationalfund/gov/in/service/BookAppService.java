package nationalfund.gov.in.service;

import java.util.List;

import org.springframework.data.domain.Page;

import nationalfund.gov.in.model.BooksMaster;

public interface BookAppService {

	List<BooksMaster> findAll();

	Page<BooksMaster> getAllBooks(int pageNo, int pageSize);
}
