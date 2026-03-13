package nationalfund.gov.in.admin.service;

import java.util.List;

import org.springframework.stereotype.Service;

import nationalfund.gov.in.dto.distrequestitemDTO;
import nationalfund.gov.in.model.BooksRequestBySchoolToBraillePress;
import nationalfund.gov.in.model.BooksRequestToBraillePress;
import nationalfund.gov.in.model.ReleaserequesttoSchool;

@Service
public interface requestRaiseStoBPadminService {

	List<BooksRequestToBraillePress> getallList(Long braillepressid);

	List<BooksRequestBySchoolToBraillePress> getallDetails(long requestid);

	List<ReleaserequesttoSchool> saveDistForm(distrequestitemDTO distrequestitemdto);

	List<BooksRequestToBraillePress> findByBraillePressId(Long braillpressId);

}
