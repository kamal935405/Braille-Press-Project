package nationalfund.gov.in.admin.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import nationalfund.gov.in.admin.repository.BooksAppAdminRepository;
import nationalfund.gov.in.admin.service.BooksAppAdminService;

import nationalfund.gov.in.model.BooksMaster;
@Service
public class BooksAppAdminServiceImpl implements BooksAppAdminService {

	@Autowired
	private BooksAppAdminRepository booksappadminRepository;
	
//	@Override
//	public List<BooksMaster> findAll() {
//		// TODO Auto-generated method stub
//		return booksappadminRepository.findAll();
//	}

	@Override
	public Page<BooksMaster> getAllBooks(int pageNo, int pageSize) {
		// TODO Auto-generated method stub
		Pageable pageable = PageRequest.of(pageNo, pageSize);
        return booksappadminRepository.findAll(pageable);	
        }

	@Override
	public List<BooksMaster> findAll() {
		// TODO Auto-generated method stub
		return null;
	}

}
