package nationalfund.gov.in.admincontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import nationalfund.gov.in.model.BooksMaster;
import nationalfund.gov.in.model.ClassMaster;
import nationalfund.gov.in.repository.BookAppRepository;
import nationalfund.gov.in.repository.ClassAppRepository;

@RestController
public class adminAjaxController {

	@Autowired
	private BookAppRepository bookappRepository;
	
	@Autowired
	private ClassAppRepository classappRepository;
	
	
	@GetMapping("/admin/bookbyLanaguage/{language}/{classid}")
	List<BooksMaster> distfind(@PathVariable String language, @PathVariable String classid, Model model)
	{
		
			return  bookappRepository.findBookBybookLanguage(language, classid);
		
	}
	
	
	@GetMapping("/admin/classall")
	List<ClassMaster> Classfind( Model model)
	{
		
			return  classappRepository.findAll();
		
	}
	
}
