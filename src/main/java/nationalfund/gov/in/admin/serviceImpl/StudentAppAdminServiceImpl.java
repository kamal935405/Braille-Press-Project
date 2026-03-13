package nationalfund.gov.in.admin.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import nationalfund.gov.in.admin.repository.StudentAppAdminRepository;
import nationalfund.gov.in.admin.service.StudentAppAdminService;
import nationalfund.gov.in.model.BooksMaster;
import nationalfund.gov.in.model.StudentMaster;
@Service
public class StudentAppAdminServiceImpl implements StudentAppAdminService {
	
	@Autowired
	private StudentAppAdminRepository studentappadminRepository;

	@Override
	public List<StudentMaster> findAll() {
		// TODO Auto-generated method stub
		return studentappadminRepository.findAll();
	}

	@Override
	public Page<StudentMaster> getAllStudent(int pageNo, int pageSize) {
		// TODO Auto-generated method stub
		Pageable pageable = PageRequest.of(pageNo, pageSize);
		
		return studentappadminRepository.findAll(pageable);
	}


}
