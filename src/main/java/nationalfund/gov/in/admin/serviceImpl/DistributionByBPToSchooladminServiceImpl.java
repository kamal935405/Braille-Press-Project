package nationalfund.gov.in.admin.serviceImpl;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import nationalfund.gov.in.admin.dto.DistributionDTObybptoSchool;

import nationalfund.gov.in.admin.repository.DistributionByBPToSchooladminRepository;

import nationalfund.gov.in.admin.service.DistributionByBPToSchooladminService;
import nationalfund.gov.in.model.DistributionByBPToSchool;

@Service
public class DistributionByBPToSchooladminServiceImpl implements DistributionByBPToSchooladminService {

	
	@Autowired
	DistributionByBPToSchooladminRepository distributionbyBPToschooladminRepository;
	
	@Override
	public DistributionByBPToSchool findByDistId(Long braillepressId, Long schoolId ) 
	{
		
	
		// TODO Auto-generated method stub
	//return distributionbyBPToschooladminRepository.findByDistId(braillepressId, schoolId);
	return null;
	}

	@Override
	public DistributionDTObybptoSchool save(DistributionDTObybptoSchool distdtobybptoSchool) {
		// TODO Auto-generated method stub
	
       DistributionByBPToSchool distbptmodel=new DistributionByBPToSchool();
		
		
//		distbptmodel.setSpecialschoolId(distdtobybptoSchool.getSpecialschoolId());
//		distbptmodel.setQuantity(distdtobybptoSchool.getQuantity());
//		distbptmodel.setBookId(distdtobybptoSchool.getBookId());
//		distbptmodel.setBraillepressId((long)2);
//		distbptmodel.setYear("2024");
//		
         	List<DistributionByBPToSchool> distlist= new ArrayList();
			
         	Long quantity=20L;
			
//			DistributionByBPToSchool distlistbybp;
//			for(int i =0;i<distdtobybptoSchool.getDistributiontoBPList().size();i++)
//			{
//				distlistbybp = new DistributionByBPToSchool();
//				distlistbybp.setBookId(distdtobybptoSchool.getDistributiontoBPList().get(i).getBookId());
//				distlistbybp.setYear("2024");
//				distlistbybp.setQuantity(quantity);
//				distlistbybp.setSpecialschoolId(distdtobybptoSchool.getSpecialschoolId());					
//				distlist.add(distlistbybp);
//			}
			
			
			distributionbyBPToschooladminRepository.saveAll(distlist);
			
			
	
		return distdtobybptoSchool;

	}

	


}
	
