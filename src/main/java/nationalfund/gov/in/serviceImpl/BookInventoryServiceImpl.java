package nationalfund.gov.in.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import nationalfund.gov.in.model.BookInventory;
import nationalfund.gov.in.repository.BookInventoryRepository;
import nationalfund.gov.in.service.BookInventoryService;

@Component
public class BookInventoryServiceImpl implements BookInventoryService{
	
	@Autowired
	private BookInventoryRepository bookInventoryRepository;

	@Override
	public List<BookInventory> getAllBookInventory() {
		return bookInventoryRepository.findAll();
	}

	@Override
	public BookInventory saveBookInventory(BookInventory bookInventory) {
		return bookInventoryRepository.save(bookInventory);
	}

}
