package nationalfund.gov.in.serviceImpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import nationalfund.gov.in.dto.BooksRequestToBraillePressDto;
import nationalfund.gov.in.model.BooksMaster;
import nationalfund.gov.in.model.BooksRequestBySchoolToBraillePress;
import nationalfund.gov.in.model.BooksRequestToBraillePress;
import nationalfund.gov.in.model.SpecialSchoolApp;
import nationalfund.gov.in.repository.BookAppRepository;
import nationalfund.gov.in.repository.BooksRequestBySchoolToBraillePressRepository;
import nationalfund.gov.in.repository.BooksRequestToBraillePressRepository;
import nationalfund.gov.in.repository.SchoolAppRepository;
import nationalfund.gov.in.service.BooksRequestBySchoolToBraillePressService;

@Component
public class BooksRequestBySchoolToBraillePressServiceImpl implements BooksRequestBySchoolToBraillePressService{
	
	@Autowired
	private SchoolAppRepository schoolAppRepository;
	
	@Autowired
	private BooksRequestToBraillePressRepository booksRequestToBraillePressRepository;
	
	@Autowired
	private BookAppRepository bookAppRepository;
	
	@Autowired
	private BooksRequestBySchoolToBraillePressRepository booksRequestBySchoolToBraillePressRepository;

	@SuppressWarnings("static-access")
	@Override
	public BooksRequestToBraillePressDto saveForm(BooksRequestToBraillePressDto bookRequestToBraillePressDto,SpecialSchoolApp school ) {
		 
	    BooksRequestToBraillePress request= new BooksRequestToBraillePress();
	    request.setSchool(school);
	    request.setBraillepressId(bookRequestToBraillePressDto.getBraillepressId());
	    request.setUploadedFile(bookRequestToBraillePressDto.getDisupload());
	    request.setYear(bookRequestToBraillePressDto.getYear());
	    BooksRequestToBraillePress saveAll= booksRequestToBraillePressRepository.save(request);
	    
	    
		if (saveAll != null) {
			List<BooksRequestBySchoolToBraillePress> booksRequest = new ArrayList<>();

			List<BooksRequestBySchoolToBraillePress> distributionList = bookRequestToBraillePressDto
					.getBooksRequestList();

			for (int i = 0; i < distributionList.size(); i++) {
				Long bookId = distributionList.get(i).getBookmaster().getBookId();
				BooksMaster bookMaster = bookAppRepository.findByBookId(bookId)
						.orElseThrow(() -> new IllegalArgumentException("Invalid book ID: " + bookId));

				BooksRequestBySchoolToBraillePress data = new BooksRequestBySchoolToBraillePress();
				data.setRequestId(saveAll.getRequestId());
				data.setBookmaster(bookMaster);
				data.setSpecialSchoolId(school.getSchoolId());
				data.setYear(bookRequestToBraillePressDto.getYear());
				data.setBraillepressId(bookRequestToBraillePressDto.getBraillepressId());
				data.setQuantity(bookRequestToBraillePressDto.getBooksRequestList().get(i).getQuantity());
				booksRequest.add(data);
			}

			booksRequestBySchoolToBraillePressRepository.saveAll(booksRequest);
		}

	    return bookRequestToBraillePressDto;
	}

}
