package nationalfund.gov.in.service;

import org.springframework.stereotype.Service;

import nationalfund.gov.in.dto.BooksRequestToBraillePressDto;
import nationalfund.gov.in.model.SpecialSchoolApp;

@Service
public interface BooksRequestBySchoolToBraillePressService {

	BooksRequestToBraillePressDto saveForm(BooksRequestToBraillePressDto bookRequestToBraillePressDto,SpecialSchoolApp school );
	
	
	

}
