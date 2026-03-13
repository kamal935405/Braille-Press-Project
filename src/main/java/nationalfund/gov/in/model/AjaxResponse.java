package nationalfund.gov.in.model;

import java.util.List;

import nationalfund.gov.in.dto.StudentDTOAjax;

public class AjaxResponse {

	
	private List<StudentDTOAjax> array1;
    private List<BooksMaster> array2;
	public AjaxResponse(List<StudentDTOAjax> array12, List<BooksMaster> array22) {
		
		 this.array1 = array12;
	        this.array2 =  array22;
	}

	public List<StudentDTOAjax> getArray1() {
		return array1;
	}

	public void setArray1(List<StudentDTOAjax> array1) {
		this.array1 = array1;
	}

	public List<BooksMaster> getArray2() {
		return array2;
	}
	public void setArray2(List<BooksMaster> array2) {
		this.array2 = array2;
	}
	

    
}
