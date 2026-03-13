package nationalfund.gov.in.admin.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import nationalfund.gov.in.admin.repository.DistributionadminRepository;
import nationalfund.gov.in.admin.service.DistributionadminService;
import nationalfund.gov.in.dto.ApplicationRemkarksDTO;
import nationalfund.gov.in.model.BooksMaster;
import nationalfund.gov.in.model.StudentMaster;
import nationalfund.gov.in.model.BraillePressMaster;
import nationalfund.gov.in.model.DistributionMaster;

import nationalfund.gov.in.repository.BraillePressAppRepository;

@Service
public class DistributionadminServiceImpl implements DistributionadminService{

	@Autowired
	BraillePressAppRepository organizationappRepository;
	
	@Autowired
	DistributionadminRepository distributionadminRepository;
	
	@Override
	public List<BraillePressMaster> findAll() {
		// TODO Auto-generated method stub
		return organizationappRepository.findAll();
	}

	@Override
	public BraillePressMaster findByorgappID(Long OrganizationApp) {
		// TODO Auto-generated method stub
//		return  organizationappRepository.findByorgappID(OrganizationApp);
	return null;
	}

	@Override
	public List<Object[]> findByDistId(Long braillepressId, Long schoolId) {
		// TODO Auto-generated method stub
		return distributionadminRepository.findByDistId(braillepressId,schoolId);
	}

//	@Override
//	public void changeStatusById(Long orgappID, String statusa) {
//		// TODO Auto-generated method stub
//		organizationappRepository.changeStatusById(orgappID, statusa);
//	}

//	@Override
//	public ApplicationRemkarksDTO saveForm(ApplicationRemkarksDTO applicationremkarksDTO) {
//		
//				
////		System.out.println("hello");
////		
////			// TODO Auto-generated method stub
////		 long user_id=12;
////		 long app_id=13;
////			
////		 applicationremkarksDTO.setUserId(user_id);
////		 applicationremkarksDTO.setApplicationId(app_id);
////
////		 
////		 
////		 
////				 return applicationremkarksDTO;
//			
//		}
//
//		

//	@Override
//	  public void changeStatusById(Long entityId, String newValue) {
//        entityRepository.updateFieldById(entityId, newValue);
//    }
//	@Override
//	public void changeStatusById(Long app1stdetailsId, String statusa) {
//		
//	//	String statusa="accept"; 
//		
//		System.out.println(statusa);
//		// TODO Auto-generated method stub
//		organizationappRepository.changeStatusById(app1stdetailsId, statusa);
//	}
//	
	
//	@Transactional
//    public void changeStatusById(Long app1stdetailsId) {
//        // Retrieve the entity by its ID
//        AnnexureForm1st annexureForm1st = annexureForm1stRepository.findByapp1stdetailsId(app1stdetailsId).orElse(null);
//
//        
//        String newName = "accept";
//        // Check if the entity exists
//        if (annexureForm1st != null) {
//            // Update the properties
//        	annexureForm1st.setStatus(newName);
//
//            // Save the updated entity back to the database
//        	annexureForm1stRepository.save(annexureForm1st);
//        }
//        // Handle the case where the entity with the given ID doesn't exist
//        else {
//            // Handle appropriately, e.g., throw an exception or log a message
//        }
//    }
	
}
