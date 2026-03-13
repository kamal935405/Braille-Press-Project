package nationalfund.gov.in.admin.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import nationalfund.gov.in.model.BooksMaster;

@Service
public interface BooksAppAdminService {

	List<BooksMaster> findAll();

	Page<BooksMaster> getAllBooks(int pageNo, int pageSize);
}
