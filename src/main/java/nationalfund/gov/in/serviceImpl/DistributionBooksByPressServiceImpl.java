package nationalfund.gov.in.serviceImpl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import nationalfund.gov.in.dto.DistributionBooksByPressDTO;
import nationalfund.gov.in.model.BookInventory;
import nationalfund.gov.in.model.BooksMaster;
import nationalfund.gov.in.model.DistributionByBPToSchool;
import nationalfund.gov.in.model.DistributionByBPToSchoolOrder;
import nationalfund.gov.in.model.SpecialSchoolApp;
import nationalfund.gov.in.repository.BookAppRepository;
import nationalfund.gov.in.repository.BookInventoryRepository;
import nationalfund.gov.in.repository.DistributionBooksByPressRepository;
import nationalfund.gov.in.repository.DistributionByBPToSchoolOrderRepository;
import nationalfund.gov.in.repository.SchoolAppRepository;
import nationalfund.gov.in.service.DistributionBooksByPressService;

@Service
public class DistributionBooksByPressServiceImpl implements DistributionBooksByPressService {

	@Autowired
	DistributionBooksByPressRepository distributionbooksbypressRepository;

	@Autowired
	BookAppRepository bookappRepository;

	@Autowired
	SchoolAppRepository schoolappRepository;

	@Autowired
	DistributionByBPToSchoolOrderRepository distributionlorderRepository;
	
	@Autowired
	private BookInventoryRepository bookInventoryRepository;

	@Override
	public DistributionBooksByPressDTO saveForm(DistributionBooksByPressDTO distributionbooksbypressDTO) {
		// TODO Auto-generated method stub

		Long schoolId = distributionbooksbypressDTO.getSpecialschoolId(); // Assuming bookId is Long
		SpecialSchoolApp school = schoolappRepository.findBySchoolId(schoolId);

		DistributionByBPToSchoolOrder distbporder = new DistributionByBPToSchoolOrder();
		distbporder.setSchool(school);
		distbporder.setBraillepressId(distributionbooksbypressDTO.getBraillepressId());
		distbporder.setUploadedFile(distributionbooksbypressDTO.getDisupload());
		distbporder.setYear(distributionbooksbypressDTO.getYear());
		DistributionByBPToSchoolOrder saveAll = distributionlorderRepository.save(distbporder);

		if (saveAll != null) {

			List<DistributionByBPToSchool> distbyBPList = new ArrayList<>();
			List<BookInventory> bookInventoryData = new ArrayList<>();
			LocalDate localDate = LocalDate.now();

			List<DistributionByBPToSchool> distributionList = distributionbooksbypressDTO
					.getDistributionbybpToSchoollist();

			for (int i = 0; i < distributionList.size(); i++) {

				Long bookId = distributionList.get(i).getBookmaster().getBookId(); // Assuming bookId is Long
				BooksMaster bookMaster = bookappRepository.findByBookId(bookId)
						.orElseThrow(() -> new IllegalArgumentException("Invalid book ID: " + bookId));

				DistributionByBPToSchool distributionByBPToSchool = new DistributionByBPToSchool();

				distributionByBPToSchool.setOrderId(saveAll.getOrderId());
				distributionByBPToSchool.setBookmaster(bookMaster);
				distributionByBPToSchool.setQuantity(
						distributionbooksbypressDTO.getDistributionbybpToSchoollist().get(i).getQuantity());
				distributionByBPToSchool.setYear(distributionbooksbypressDTO.getYear());

				distributionByBPToSchool.setBraillepressId(distributionbooksbypressDTO.getBraillepressId());
				distbyBPList.add(distributionByBPToSchool);

				// inserting data into book inventory table
				BookInventory bookInventory = new BookInventory();
				bookInventory.setAllocationInventory(distributionByBPToSchool.getQuantity());
				bookInventory.setBalanceInventory(distributionByBPToSchool.getQuantity());
				bookInventory.setBookId(distributionByBPToSchool.getBookmaster().getBookId());
				bookInventory.setOrderId(saveAll.getOrderId());
				bookInventory.setCreatedAt(localDate.now());
				bookInventory.setYears(distributionByBPToSchool.getYear());

				bookInventoryData.add(bookInventory);

			}
			bookInventoryRepository.saveAll(bookInventoryData);
			distributionbooksbypressRepository.saveAll(distbyBPList);
		}

		return distributionbooksbypressDTO;
	}

	@Override
	public List<DistributionByBPToSchool> getallformList(Long userId) {
		// TODO Auto-generated method stub
		return distributionbooksbypressRepository.getallformList(userId);
	}

}
