package nationalfund.gov.in.serviceImpl;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import nationalfund.gov.in.dto.ConfirmbySchDTO;
import nationalfund.gov.in.model.DistributionByBPToSchoolOrder;
import nationalfund.gov.in.repository.SchoolDistributionRepository;
import nationalfund.gov.in.service.SchoolDistribution;
import nationalfund.gov.in.utils.EncryptionUtil;

@Service
public class SchoolDistributionImpl implements SchoolDistribution {

	@Autowired
	private SchoolDistributionRepository schooldistributionRepository;
	
	
	
	
	@Override
	public List<DistributionByBPToSchoolOrder> getAllBookAllocation(Long userId) {
		
		
		List<DistributionByBPToSchoolOrder> Listind=schooldistributionRepository.findByspecialschoolId(userId);
		
		   
        for (DistributionByBPToSchoolOrder data : Listind) {
          	 String encryptedId = null;
       		try {
       			encryptedId = EncryptionUtil.encrypt(data.getOrderId());
       		} catch (Exception e) {
       			// TODO Auto-generated catch block
       			e.printStackTrace();
       		}
       		data.setDisOrderEncryptedId(encryptedId);
       		
       		
           }
        
        return Listind;
		
		
	}


	@Override
	public List<Map<String, Object>> getAllBookAllocationByOrderId(Long orderId) {
		return schooldistributionRepository.getAllBookAllocationByOrderId(orderId);
	}


	@Override
	public ConfirmbySchDTO savePDFSchoolForm(ConfirmbySchDTO confirmbyschDTO,String orderId) {

		Optional<DistributionByBPToSchoolOrder> distributionByBPToSchoolOrderOptional=schooldistributionRepository.findByOrderId(Long.parseLong(orderId));
		
		if(distributionByBPToSchoolOrderOptional.isPresent()) {
			DistributionByBPToSchoolOrder data = distributionByBPToSchoolOrderOptional.get();
			data.setUploadbySchool(confirmbyschDTO.getConfirmbyschupload());
			schooldistributionRepository.save(data);
			return confirmbyschDTO;
		}
	     else {
		// Handle the case where user with given id is not found
		throw new RuntimeException("OrderId Not Found ");
	    }

	}


	@Override
	public Boolean isFileUploadedBySchool(Long orderId) {
		return schooldistributionRepository.findByOrderId(orderId)
			    .map(order -> Optional.ofNullable(order.getUploadbySchool())
			        .map(uploadBySchool -> !uploadBySchool.isEmpty())
			        .orElse(false))
			    .orElse(false);

	}


}
