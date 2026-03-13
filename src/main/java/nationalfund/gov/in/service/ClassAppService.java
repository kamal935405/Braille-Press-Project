package nationalfund.gov.in.service;

import java.util.List;

import org.springframework.stereotype.Service;

import nationalfund.gov.in.model.ClassMaster;

@Service
public interface ClassAppService {

	List<ClassMaster> findAll();

	
}
