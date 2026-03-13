package nationalfund.gov.in.serviceImpl;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import nationalfund.gov.in.dto.StudentDTO;
import nationalfund.gov.in.model.ClassMaster;
import nationalfund.gov.in.model.StudentClass;
import nationalfund.gov.in.model.StudentMaster;
import nationalfund.gov.in.repository.ClassMasterRepository;
import nationalfund.gov.in.repository.StudentDetailRepository;
import nationalfund.gov.in.repository.StudentRepository;
import nationalfund.gov.in.service.StudentAppService;
@Service
public class StudentAppServiceImpl implements StudentAppService {

	@Autowired
	private StudentRepository studentRepository;
	
	@Autowired
	private ClassMasterRepository classmasterRepository;
	
	
	@Autowired
	private StudentDetailRepository studentDetailRepository;
	
	@Autowired
	private StudentDetailRepository studentClassRepo;
	
	@Override
	public List<StudentMaster> findByschoolId(Long schoolId) {
		// TODO Auto-generated method stub
		return studentRepository.findByschoolId(schoolId);
	}

	@Override
	public List<StudentMaster> findAll() {
		// TODO Auto-generated method stub
		return studentRepository.findAll();
	}

	@Override
	public StudentMaster findStudentByschoolId(Long studentId, Long schoolId) {
		 return studentRepository.findBystudentIdAndSchoolId(studentId, schoolId); 
		
	}

	@Override
	public List<StudentMaster> getallformList(Long userId) {
		// TODO Auto-generated method stub
		return studentRepository.findByschoolId(userId);
	}

	@Override
	public List<StudentMaster> getAllStudent(Long userId) {
		return studentRepository.findByschoolId(userId);
	}

	@Override
	public StudentDTO save(StudentDTO studentDTO) {
			
		ClassMaster Classmaster  = classmasterRepository.findByClassId(studentDTO.getClassId());
		
		StudentMaster studentMaster  = new StudentMaster();
		
		studentMaster.setSchoolId(studentDTO.getSchoolId());
		studentMaster.setStudentName(studentDTO.getStudentName());
		//studentMaster.setStudentClass(Classmaster);
		studentMaster.setTypeofDisability(studentDTO.getTypeofDisability());
		studentMaster.setStudentUDID(studentDTO.getStudentUDID());
		//studentMaster.setStudentYear(studentDTO.getStudentYear());
		studentMaster.setStudentaadhaarNo(studentDTO.getStudentaadhaarNo());
		studentMaster.setStudentmobileNo(studentDTO.getStudentmobileNo());
		studentMaster.setStudentDob(studentDTO.getStudentDob());
		StudentMaster student =studentRepository.save(studentMaster);
		
		//putting data into student details table also 
		StudentClass studentDetail =new StudentClass();
		studentDetail.setStudentClass(Classmaster);
		studentDetail.setStudentYear(studentDTO.getStudentYear());
		studentDetail.setStudent(student);
		
		studentDetailRepository.save(studentDetail);
			
		return studentDTO;
	}

	@Override
	public Long totalStudent(Long userId) {
		return studentRepository.totalStudent(userId);
	}

	@Override
	public Map<String, Object> findBystudentId(Long studentId) {
		
		 List<Object[]> results = studentRepository.findbystudentId(studentId);
	        Map<String, Object> data = new HashMap<>();
	        if (!results.isEmpty()) {
	            Object[] firstResult = results.get(0);
	            data.put("studentId", firstResult[0]);
	            data.put("createdAt", firstResult[1]);
	            data.put("udid", firstResult[4]);
	            data.put("studentName", firstResult[3]);
	            data.put("mobile", firstResult[7]);
	            data.put("disability1", firstResult[5]);
	            data.put("aadhaar", firstResult[6]);
	            data.put("disability", firstResult[8]);
	            data.put("year", firstResult[5]);
	            
	            List<String> books = new ArrayList<>();
	            for (Object[] result : results) {
	                books.add((String) result[11]);
	            }
	            data.put("books", books);
	        }
		// TODO Auto-generated method stub
			return data;
		}

		@Override
		public StudentMaster updateStudentDetail(StudentDTO dto,StudentMaster student) {
			
			//checking student class updated or not 		
			ClassMaster latestClass = student.getStdClass().stream()
		            .max(Comparator.comparing(StudentClass::getCreatedAt)) 
		            .orElse(null).getStudentClass();
			
			//now putting data into Student class
		    //first checking is class updated or not
			if(dto.getClassId()!=latestClass.getClassId()) {
				
				//create a new row of class in student class table 
				StudentClass stdClass=new StudentClass();
				stdClass.setStudent(student);
				stdClass.setStudentYear(dto.getStudentYear());
				stdClass.setStudentClass(classmasterRepository.findByClassId(dto.getClassId()));				
				studentClassRepo.save(stdClass);
			}

			return studentRepository.save(student);
		}
	}


