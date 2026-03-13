package nationalfund.gov.in.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import nationalfund.gov.in.model.DistrictMaster;

public interface DistrictMasterRepository extends JpaRepository<DistrictMaster, Long>{
	
	
	List<DistrictMaster> getListBystatelgdCode(Long lgdstateCode);


}
