package nationalfund.gov.in.serviceImpl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.validation.Valid;
import nationalfund.gov.in.admin.repository.SchoolAppAdminRepository;
import nationalfund.gov.in.dto.DistributionStudentDTO;
import nationalfund.gov.in.model.BookInventory;
import nationalfund.gov.in.model.BooksMaster;
import nationalfund.gov.in.model.BooksRequestToBraillePress;
import nationalfund.gov.in.model.DistributionByBPToSchool;
import nationalfund.gov.in.model.DistributionByBPToSchoolOrder;
import nationalfund.gov.in.model.DistributionMaster;
import nationalfund.gov.in.model.DistributionOrderId;
import nationalfund.gov.in.model.SpecialSchoolApp;
import nationalfund.gov.in.model.StudentMaster;
import nationalfund.gov.in.repository.BookAppRepository;
import nationalfund.gov.in.repository.BookInventoryRepository;
import nationalfund.gov.in.repository.DistributionByBPToSchoolOrderRepository;
import nationalfund.gov.in.repository.DistributionOrderIdRepository;
import nationalfund.gov.in.repository.DistributionRepository;
import nationalfund.gov.in.repository.StudentRepository;
import nationalfund.gov.in.service.DistStudentService;

@Service
public class DistStudentServiceImpl implements DistStudentService {
	
	@Autowired
	DistributionRepository distributionRepository;
	
	@Autowired
	DistributionOrderIdRepository distributionorderidRepository;
	
	@Autowired
	BookAppRepository bookappRepository;
	
	@Autowired
	StudentRepository studentRepository;
	
	@Autowired
	private BookInventoryRepository bookInventoryRepository;
	
	@Autowired
	private DistributionByBPToSchoolOrderRepository distributionByBPToSchoolOrder; 
	
	@Autowired
	private SchoolAppAdminRepository schoolAppAdminRepo;
	

	@Override
	public DistributionStudentDTO save(@Valid DistributionStudentDTO distributionStudentDTO,SpecialSchoolApp school) {
		
		List<DistributionMaster> distlist= new ArrayList();
		List<BookInventory> bookInventoryData=new ArrayList();
		
		DistributionMaster distlistbybp;
		
		LocalDate localDate = LocalDate.now();

		
		StudentMaster studentmaster2 = studentRepository.findById(distributionStudentDTO.getStudentId())
				.orElseThrow(() -> new IllegalArgumentException("Invalid Student ID: "));
		
		DistributionOrderId distlistorderid = new DistributionOrderId();
		
		distlistorderid.setStudentMaster(studentmaster2);
		distlistorderid.setCreatedAt(localDate);
		distlistorderid.setSpecialschoolId(school.getSchoolId());
		
		DistributionOrderId saveAll= distributionorderidRepository.save(distlistorderid);

        List<DistributionMaster> distributionList = distributionStudentDTO.getDistStudentList();

		for (int i = 0; i < distributionList.size(); i++) {

			Long bookId = distributionList.get(i).getBookmaster().getBookId(); // Assuming bookId is Long

			BooksMaster bookMaster = bookappRepository.findByBookId(bookId)
					.orElseThrow(() -> new IllegalArgumentException("Invalid book ID: " + bookId));

			distlistbybp = new DistributionMaster();
			distlistbybp.setBookmaster(bookMaster);
			distlistbybp.setStudentMaster(studentmaster2);
			distlistbybp.setSpecialschoolId(school.getSchoolId());
	//		distlistbybp.setBraillepressId(distributionToSchoolOrder.getBraillepressId());
	        distlistbybp.setOrderId(saveAll.getDistorderId());
	//		distlistbybp.setYear(distributionToSchoolOrder.getYear());
			distlistbybp.setStudentId(studentmaster2);
			distlistbybp.setCreatedAt(localDate);
			distlist.add(distlistbybp);
			
			//update by kamal 
			//data :- 16-08-2024
			//after distribution of books to students update remaining books inventory
		    //getting book inventory data by book id and order id 
		
			BookInventory bookInventory =bookInventoryRepository.findByBookIdAndSpecialschoolId(bookId,school.getSchoolId());
			bookInventory.setBalanceInventory(bookInventory.getBalanceInventory()-1);
			bookInventory.setUpdatedAt(localDate);
			bookInventoryData.add(bookInventory);
			
		}
		
		bookInventoryRepository.saveAll(bookInventoryData);
		distributionRepository.saveAll(distlist);
		
        return distributionStudentDTO;
}

	@Override
	public List<Map<String, Object>> findbookBystudentId(Long userId, Long schoolId) {
	
		 List<Object[]> results = distributionRepository.findbookBystudentId(userId, schoolId);
	        Map<String, Map<String, Object>> distributionsMap = new HashMap<>();

	        for (Object[] result : results) {
	            String studentName = (String) result[2];
	            if (!distributionsMap.containsKey(studentName)) {
	                Map<String, Object> studentData = new HashMap<>();
	                studentData.put("specialschoolId", result[1]);
	                studentData.put("studentName", studentName);
	                studentData.put("books", new ArrayList<Map<String, Object>>());
	                studentData.put("totalPages", 0L);
	                distributionsMap.put(studentName, studentData);
	            }

	            Map<String, Object> bookData = new HashMap<>();
	            bookData.put("bookId", result[3]);
	            bookData.put("bookName", result[4]);
	            bookData.put("booknoofPage", result[5]);
	            ((List<Map<String, Object>>) distributionsMap.get(studentName).get("books")).add(bookData);

	            // Update total pages
	            Long totalPages = (Long) distributionsMap.get(studentName).get("totalPages");
	            totalPages += (Long) result[5];
	            distributionsMap.get(studentName).put("totalPages", totalPages);
	        }

	        return new ArrayList<>(distributionsMap.values());

	}

	@Override
	public List<DistributionMaster> findbookBystudentId(Long studentId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DistributionMaster> findbookBystudentIdAndspecialschoolId(Long studentId, Long specialschoolId) {
		return distributionRepository.findByStudentIdAndSpecialschoolId( studentId, specialschoolId );
	}
}