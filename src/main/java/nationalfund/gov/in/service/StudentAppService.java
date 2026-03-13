package nationalfund.gov.in.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import jakarta.validation.Valid;
import nationalfund.gov.in.dto.StudentDTO;
import nationalfund.gov.in.model.StudentMaster;

@Service
public interface StudentAppService {

	List<StudentMaster> findByschoolId(Long schoolId);

	List<StudentMaster> findAll();

	StudentMaster findStudentByschoolId(Long userId, Long schoolId);

	List<StudentMaster> getallformList(Long userId);

	List<StudentMaster> getAllStudent(Long userId);

	StudentDTO save(StudentDTO studentDTO);

	Long totalStudent(Long userId);

	Map<String, Object> findBystudentId(Long studentId);

	StudentMaster updateStudentDetail(StudentDTO dto, StudentMaster student);

}
