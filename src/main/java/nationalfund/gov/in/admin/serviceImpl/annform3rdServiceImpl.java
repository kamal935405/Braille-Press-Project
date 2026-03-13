package nationalfund.gov.in.admin.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import nationalfund.gov.in.admin.service.annform3rdService;
import nationalfund.gov.in.model.StudentMaster;

import nationalfund.gov.in.repository.IndividualAppRepository;

@Service
public class annform3rdServiceImpl implements annform3rdService {

	@Autowired
	IndividualAppRepository annexureform3rdRepository;
	
	@Override
	public List<StudentMaster> findAll() {
		// TODO Auto-generated method stub
		return annexureform3rdRepository.findAll();
	}

	@Override
	public StudentMaster findform3ById(Long app3rddetailsId) {
		// TODO Auto-generated method stub
	//	return annexureform3rdRepository.findByapp3rddetailsId(app3rddetailsId);
	return null;
	}

	
	
	@Override
	public void changeStatusById1(Long app3rddetailsId) {
		// TODO Auto-generated method stub
		//annexureform3rdRepository.changeStatusById1(app3rddetailsId);
     
	}

	@Override
	public void changeStatusById(Long app3rddetailsId) {
		// TODO Auto-generated method stub
		
	}

//	@Transactional 
//	public void changeStatusById1(Long app3rddetailsId) {
//		
//	    // Retrieve the entity by its ID
//			AnnexureForm3rd annexureForm3rd = annexureform3rdRepository.findByapp3rddetailsId(app3rddetailsId).orElse(null);
//
//			System.out.println(annexureForm3rd);
//	        String newName = "accept";
//	        // Check if the entity exists
//	        if (annexureForm3rd != null) {
//	        	System.out.println("hello");
//	            // Update the properties
//	        	annexureForm3rd.setStatus(newName);
//
//	            // Save the updated entity back to the database
//	        	annexureform3rdRepository.save(annexureForm3rd);
//	        }
//	        // Handle the case where the entity with the given ID doesn't exist
//	        else {
//	            // Handle appropriately, e.g., throw an exception or log a message
//	        }
		
//	}
	


}
