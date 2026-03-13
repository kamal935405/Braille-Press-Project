package nationalfund.gov.in.service;

import java.util.List;

import org.springframework.stereotype.Service;

import nationalfund.gov.in.model.BookInventory;

@Service
public interface BookInventoryService {

	List<BookInventory> getAllBookInventory();

	BookInventory saveBookInventory(BookInventory bookInventory);

}
