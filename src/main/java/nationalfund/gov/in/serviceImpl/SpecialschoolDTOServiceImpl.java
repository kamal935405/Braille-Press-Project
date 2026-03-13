package nationalfund.gov.in.serviceImpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import nationalfund.gov.in.dto.SpecialSchoolDTO;
import nationalfund.gov.in.model.BraillePressMaster;
import nationalfund.gov.in.model.SpecialSchoolApp;
import nationalfund.gov.in.repository.SchoolAppRepository;
import nationalfund.gov.in.service.SpecialschoolDTOService;

@Service
public class SpecialschoolDTOServiceImpl implements SpecialschoolDTOService {

	@Override
	public SpecialSchoolDTO saveForm1(SpecialSchoolDTO annexureForm2ndDTO) {
		// TODO Auto-generated method stub
		return null;
	}

//	@Autowired
//	private SpecialSchoolRepository specialschoolRepository;
//	
//	
//	@Override
//	public SpecialSchoolDTO saveForm1(SpecialSchoolDTO specialschoolDTO) {
//
//		SpecialSchoolApp specialschoolApp  = new SpecialSchoolApp();
//		
//		specialschoolApp.setUserId(specialschoolDTO.getUserId());		
//		specialschoolApp.setNameofSpecialschool(specialschoolDTO.getNameofSpecialschool());
//		specialschoolApp.setTypeofSschool(specialschoolDTO.getTypeofSschool());
//		specialschoolApp.setBoardAffiliation(specialschoolDTO.getBoardAffiliation());
//		specialschoolApp.setNoofstudentDisabilities(specialschoolDTO.getNoofstudentDisabilities());
//		specialschoolApp.setNoofstudentPassed10(specialschoolDTO.getNoofstudentPassed10());
//		specialschoolApp.setDetailsstemlabStandard(specialschoolDTO.getDetailsstemlabStandard());
//		specialschoolApp.setNoofstudentsceienceStream(specialschoolDTO.getNoofstudentsceienceStream());
//		
//		specialschoolApp.setNodalName(specialschoolDTO.getNodalName());
//		specialschoolApp.setNodalAddress(specialschoolDTO.getNodalAddress());		
//		
//		specialschoolApp.setNodalMobile(specialschoolDTO.getNodalMobile());
//		
//		specialschoolApp.setNodalEmail(specialschoolDTO.getNodalEmail());
//		
//		
//		specialschoolApp.setRegistrationcFile(specialschoolDTO.getRegistrationcFile());
//		specialschoolApp.setMemoassocFile(specialschoolDTO.getMemoassocFile());
//		specialschoolApp.setAffiliationletterFile(specialschoolDTO.getAffiliationletterFile());
//		
//		specialschoolApp.setUdidcardFile(specialschoolDTO.getUdidcardFile());
//		
//		
//		
//		specialschoolApp.setUdidcard11th12thFile(specialschoolDTO.getUdidcard11th12thFile());
//		
//		specialschoolApp.setCopyboardFile(specialschoolDTO.getCopyboardFile());
//		specialschoolApp.setStatus(specialschoolDTO.getStatus());
//		
//		
//		
//		
////		annexureForm2nd.setNameofOrganization(annexureForm2ndDTO.getNameofOrganization());
////		annexureForm2nd.setNameofOrganization(annexureForm2ndDTO.getNameofOrganization());
////		annexureForm2nd.setNameofOrganization(annexureForm2ndDTO.getNameofOrganization());
//		specialschoolRepository.save(specialschoolApp);
//		
//		
//		SpecialSchoolApp orgappsave=specialschoolRepository.save(specialschoolApp);
//		
//		if(orgappsave !=null) {
//			
//			
//			List<SpecialSchoolFund> specialschoolFundList= new ArrayList<>();
//			
//			
//			SpecialSchoolFund specialschoolFund;
//			for(int i =0;i<specialschoolDTO.getSpecialschoolfundList().size();i++)
//			{
//				specialschoolFund = new SpecialSchoolFund();
//				specialschoolFund.setSpecialuserID(specialschoolDTO.getSpecialschoolfundList().get(i).getSpecialuserID());
//				specialschoolFund.setApplicationId("2");
//				specialschoolFund.setSpecialDescription(specialschoolDTO.getSpecialschoolfundList().get(i).getSpecialDescription());
//				specialschoolFund.setSpecialSought(specialschoolDTO.getSpecialschoolfundList().get(i).getSpecialSought());
//				specialschoolFund.setSpecialuserID(specialschoolDTO.getUserId());
//					
//				specialschoolFundList.add(specialschoolFund);
//			}
//			
//			
//			specialschoolfundRepository.saveAll(specialschoolFundList);
//		}
//		return specialschoolDTO;
//		
//	}
}
