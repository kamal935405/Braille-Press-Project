package nationalfund.gov.in.admin.serviceImpl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import nationalfund.gov.in.admin.repository.releaserequesttoSchoolAdminRepository;
import nationalfund.gov.in.admin.repository.requestRaiseStoBPadminRepository;
import nationalfund.gov.in.admin.service.requestRaiseStoBPadminService;
import nationalfund.gov.in.dto.distrequestitemDTO;
import nationalfund.gov.in.model.BookInventory;
import nationalfund.gov.in.model.BooksMaster;
import nationalfund.gov.in.model.BooksRequestBySchoolToBraillePress;
import nationalfund.gov.in.model.BooksRequestToBraillePress;
import nationalfund.gov.in.model.ReleaserequesttoSchool;
import nationalfund.gov.in.repository.BookInventoryRepository;
import nationalfund.gov.in.repository.BookMasterRepository;
import nationalfund.gov.in.repository.BooksRequestToBraillePressRepository;

@Service
public class requestRaiseStoBPadminServiceImpl implements requestRaiseStoBPadminService{
	
	@Autowired
	requestRaiseStoBPadminRepository requestraisestobpadminRepository;
	
	@Autowired
	releaserequesttoSchoolAdminRepository releaserequesttoschooladminRepository;
	
	
	@Autowired
	BookMasterRepository bookmasterRepository; 
	
	
	@Autowired
	BookInventoryRepository bookInventoryRepository;
	
	@Autowired
	private BooksRequestToBraillePressRepository booksRequestToBraillePressRepository;
	

	@Override
	public List<BooksRequestToBraillePress> getallList(Long braillepressid) {
		return requestraisestobpadminRepository.getallList(braillepressid);
	}

	@Override
	public List<BooksRequestBySchoolToBraillePress> getallDetails(long requestid) {
		return requestraisestobpadminRepository.getallDetails(requestid);
	}

	
	
	// Updated by :- Kamal
	// Date :-06-11-2024
	@Override
	public List<ReleaserequesttoSchool> saveDistForm(distrequestitemDTO distrequestitemdto) {
		List<ReleaserequesttoSchool> distributedList = new ArrayList<>();
		List<BookInventory> booksInventory = new ArrayList<>();
		ReleaserequesttoSchool releaserequesttoSchool;

		for (int i = 0; i < distrequestitemdto.getReleaserequesttoSchool().size(); i++) {
			BooksMaster bookmaster = bookmasterRepository
					.findBybookId(distrequestitemdto.getReleaserequesttoSchool().get(i).getBookmaster().bookId)
					.orElseThrow(() -> new IllegalArgumentException("item not found"));

			releaserequesttoSchool = new ReleaserequesttoSchool();
			releaserequesttoSchool.setRequestId(distrequestitemdto.getReleaserequesttoSchool().get(i).getRequestId());
			releaserequesttoSchool.setBraillepressId(distrequestitemdto.getReleaserequesttoSchool().get(i).getBraillepressId());
			releaserequesttoSchool.setQuantity(distrequestitemdto.getReleaserequesttoSchool().get(i).getQuantity());
			releaserequesttoSchool.setYear(distrequestitemdto.getReleaserequesttoSchool().get(i).getYear());
			releaserequesttoSchool.setBookmaster(bookmaster);
			releaserequesttoSchool.setSpecialSchoolId(distrequestitemdto.getReleaserequesttoSchool().get(i).getSpecialSchoolId());
			releaserequesttoSchool.setCreatedAt(LocalDate.now());
			
			distributedList.add(releaserequesttoSchool);

			// managing books inventory
			// first finding existing books inventory if exist
			BookInventory byBookIdAndSpecialschoolId = bookInventoryRepository.findByBookIdAndSpecialschoolId(
					distrequestitemdto.getReleaserequesttoSchool().get(i).getBookmaster().bookId,
					distrequestitemdto.getReleaserequesttoSchool().get(i).getSpecialSchoolId());
			if (byBookIdAndSpecialschoolId != null) {

				// in case of books inventory exist then update only quantity
				byBookIdAndSpecialschoolId.setAllocationInventory(byBookIdAndSpecialschoolId.getAllocationInventory()
						+ distrequestitemdto.getReleaserequesttoSchool().get(i).getQuantity());
				byBookIdAndSpecialschoolId.setBalanceInventory(byBookIdAndSpecialschoolId.getBalanceInventory()
						+ distrequestitemdto.getReleaserequesttoSchool().get(i).getQuantity());
				
				byBookIdAndSpecialschoolId.setUpdatedAt(LocalDate.now());
				
				booksInventory.add(byBookIdAndSpecialschoolId);
			} else {
				BookInventory bookInventory = new BookInventory();
				bookInventory.setSpecialschoolId(distrequestitemdto.getReleaserequesttoSchool().get(i).getSpecialSchoolId());						
				bookInventory.setAllocationInventory(distrequestitemdto.getReleaserequesttoSchool().get(i).getQuantity());						
				bookInventory.setBalanceInventory(distrequestitemdto.getReleaserequesttoSchool().get(i).getQuantity());
				bookInventory.setBookId(distrequestitemdto.getReleaserequesttoSchool().get(i).getBookmaster().bookId);
				bookInventory.setYears(distrequestitemdto.getReleaserequesttoSchool().get(i).getYear());
				bookInventory.setOrderId(distrequestitemdto.getReleaserequesttoSchool().get(i).getRequestId());
				booksInventory.add(bookInventory);
			}

		}

		// saving data into books release request to school table
		List<ReleaserequesttoSchool> savedAll = releaserequesttoschooladminRepository.saveAll(distributedList);

		// managing books inventory table
		List<BookInventory> saveAll = bookInventoryRepository.saveAll(booksInventory);
		
		
		//updating status to complete after submitting the request  
		for(ReleaserequesttoSchool data:distributedList) {
			BooksRequestToBraillePress byBooksRequestId = booksRequestToBraillePressRepository.findByRequestId(data.getRequestId());
			byBooksRequestId.setStatus("completed");
			booksRequestToBraillePressRepository.save(byBooksRequestId);
			
		}

		return savedAll;
	}

	@Override
	public List<BooksRequestToBraillePress> findByBraillePressId(Long braillpressId) {
		
		return booksRequestToBraillePressRepository.findBybraillepressId(braillpressId);
	}
}