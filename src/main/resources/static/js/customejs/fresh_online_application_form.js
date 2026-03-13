

$(document).ready(function(){
		$("#society").hide()

	
});



function openSocity()
{
	$("#society").show()
	
}
 
 

function fatherHusband()

{


 var fat=	$("#faHuName").val();
 if(fat=="F"){
	 $("#fatherDiv").show();
	 
 }
 else
 {
	  $("#husbandDiv").show(); 
	  $("#fatherDiv").hide();
 }
 
}





function filladd()
{
	 if(filltoo.checked == true) 
     {
             var tal11 =document.getElementById("corrAddress").value;
			 var dist11 =document.getElementById("corrCity").value;
			 var pin11 =document.getElementById("corrPincode").value;
          
          
           var cstate =document.getElementById("inputState").value;
            var cDistrict =document.getElementById("corrPincode").value;

           
            var copytal =tal11 ;
            var copydist =dist11 ;
            var copypin =pin11 ;
           
           var copyState=cstate;
           var copyDist=cDistrict;

            
            document.getElementById("permaAddress").value = copytal;
            document.getElementById("permaCity").value = copydist;
            document.getElementById("permaPincode").value = copypin;
            
            
            document.getElementById("perState").value = copyState;
            document.getElementById("perDist").value = copyDist;
            
          
            
	 }
	 else if(filltoo.checked == false)
	 {
		 document.getElementById("permaAddress").value='';
		 document.getElementById("permaCity").value='';
		 document.getElementById("permaPincode").value='';
	 }
}



function changeDistrict(val)
{
	
	var stateCode=$("#inputState").val();
	//alert(stateCode);
	//$("#pickUp").find('option').not(':first').remove();
	
	$("#inputDistrict").val('');
	var terminalUrl = "../inst_proposal/district-list";
		var requestDto = {
			stateCode: stateCode
		}
	$.ajax({
			async: false,
			contentType: "application/json",
			dataType: 'json',
			timeout: 100000,
			data: JSON.stringify(requestDto),
			type: "POST",
			url: terminalUrl,
			success: function(res) {
				$("#inputDistrict").find('option').not(':first').remove();
				if (res.length != 0) {
					$.each(res, function(i, value) {
					
						var div_data = "<option value=" + value.districtCode + ">"  +value.districtName+ "</option>";
						$(div_data).appendTo('#inputDistrict');
					});
				}

			

			},
			error: function(e) {	
				console.log(e);
			}
		});
	
	
}



function saveRegistration() {
//	$('#actvCmplSaveConfirmed').modal('hide');
	//$("#fershPartASubmit").disabled = true;
	

	alert("Save");

	var $form = $('#fershPartAForm');
	

	
	
	$.ajax({
		url: $form.attr('action'),
		type: 'post',
		data: $form.serialize(),
		cache: false,
		enctype : 'multipart/form-data',
        contentType : false,
        cache : false,
        processData : false,
		timeout: 600000,
		//	beforeSend: function() {
		//	$('#lodderSpinner').modal('show');
	//	},
		success: function(data) {

			$("#saveModel").modal('show')
			$("#testActvCmpl").text(data.message);
		},
	
		//complete: function() {
		//	$('#lodderSpinner').modal('hide');
		//},
	});

}



function changeCourse(val){
	var course=$("#inputCourseMaster").val();
	//alert(course);
	
	var courseYear = course.split("-")[1].trim();
	//alert(courseYear);
	//$(courseYear).appendTo('#courseYear');
	$("#courseYear").val(courseYear);
	
	checkCourseCode();
}

//========================================================= Institute Document upload form ===============>




function saveInstituteDocument() {
	alert("HUIII");
//	$('#actvCmplSaveConfirmed').modal('hide');
	$("#instituteDocumentDocSave").disabled = true;

	var $form = $('#fershPartAFormDocument');
		
	$.ajax({
		url: $form.attr('action'),
		type: 'post',
		data: $form.serialize(),
		cache: false,
		timeout: 600000,
		//	beforeSend: function() {
		//	$('#lodderSpinner').modal('show');
	//	},
		success: function(data) {

			$("#saveModelInstituteDocModel").modal('show')
			$("#testActvCmpl").text(data.message);
		},
	
		//complete: function() {
		//	$('#lodderSpinner').modal('hide');
		//},
	});
	
	


}

function bulidingArea(val)
{
	//orgArea  orgbuiltArea
	var campusArea=parseInt(document.getElementById("orgArea").value);
	
	var campusBuiltArea=parseInt(document.getElementById("orgbuiltArea").value);
	
	if(campusArea<campusBuiltArea){
		alert(" Built area not more than total campus area.")
		$("#orgbuiltArea").val("");
	}
	
	else{}
}




var radio = document.querySelectorAll(".radio-inline mr-3");
var demo = document.getElementById("detailsInput");
  
function rentOwn(event){
 document.getElementById("detailsInput").value = event.target.value;
}
   
   
   
////////////////////////////////////// freash form js///////////////////////////////////////////////   


function onlyNumberKey(evt) { 
          
        // Only ASCII charactar in that range allowed 
        var ASCIICode = (evt.which) ? evt.which : evt.keyCode 
        if (ASCIICode > 31 && (ASCIICode < 48 || ASCIICode > 57)) 
            return false; 
        return true; 
    }
 //////////////////////////////////// start email duplicate check on form//////////////////////////////////   
  function checkEmail2(str)
{
    var re = /^(([^<>()[\]\\.,;:\s@\"]+(\.[^<>()[\]\\.,;:\s@\"]+)*)|(\".+\"))@((\[[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\])|(([a-zA-Z\-0-9]+\.)+[a-zA-Z]{2,}))$/;
    if(!re.test(str)) {
    alert("Please enter a valid Institute Emai 2 address");
     $("#instituteEmail2").val("");
    }
    else{
	  if( $("#instituteEmail2").val()== $("#instituteEmail3").val() || $("#instituteEmail2").val()== $("#instituteEmail1").val()||  $("#instituteEmail2").val()== $("#instituteHeadEmail").val() ){
		  
		alert("Email id is all ready fill");  
		 $("#instituteEmail2").val("");
	  }	
		
	}
   
    
}  
    
   function checkEmail3(str)
{
    var re = /^(([^<>()[\]\\.,;:\s@\"]+(\.[^<>()[\]\\.,;:\s@\"]+)*)|(\".+\"))@((\[[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\])|(([a-zA-Z\-0-9]+\.)+[a-zA-Z]{2,}))$/;
    if(!re.test(str)) {
    alert("Please enter a valid Institute Emai 3 address");
     $("#instituteEmail3").val("");
    }
   
  else{
	  if( $("#instituteEmail2").val()== $("#instituteEmail3").val() || $("#instituteEmail3").val()== $("#instituteEmail1").val()||  $("#instituteEmail3").val()== $("#instituteHeadEmail").val() ){
		  
		alert("Email id is all ready fill"); 
		 $("#instituteEmail3").val("");
	  }	
		
	}  
}    

   function checkEmail4(str)
{
    var re = /^(([^<>()[\]\\.,;:\s@\"]+(\.[^<>()[\]\\.,;:\s@\"]+)*)|(\".+\"))@((\[[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\])|(([a-zA-Z\-0-9]+\.)+[a-zA-Z]{2,}))$/;
    if(!re.test(str)) {
    alert("Please enter a valid instituteHeadEmail address");
     $("#instituteHeadEmail").val("");
    }
   
    else{
	  if( $("#instituteHeadEmail").val()== $("#instituteEmail3").val() || $("#instituteHeadEmail").val()== $("#instituteEmail2").val()||  $("#instituteEmail3").val()== $("#instituteHeadEmail1").val() ){
		  
		alert("Email id is all ready fill"); 
		$("#instituteHeadEmail").val(""); 
	  }	
		
	}   
}    
/////////////////////////////////////////////////////// end email check duplicate/////////////////////////////////////////////////////////////////


function validatemobile2()
{
var mobile= $("#instituteMobile2").val();


if(mobile !="")
{
	var mobileformat = /^[6-9]\d{9}$/gi;
if(mobile.match(mobileformat))
{
   if( $("#instituteMobile1").val()== $("#instituteMobile2").val() || $("#instituteMobile3").val()== $("#instituteMobile2").val()||  $("#instituteMobile1").val()== $("#instituteHeadMobile").val() ){
		  
		alert("Mobile is all ready fill"); 
		$("#instituteMobile2").val("");
	  }	
  
  
}
else
{
alert("Invalid Mobile address.");
$("#instituteMobile2").val("");
}
}



} 

function validatemobile3()
{
var mobile= $("#instituteMobile3").val();


if(mobile !="")
{
	var mobileformat = /^[6-9]\d{9}$/gi;
if(mobile.match(mobileformat))
{
   if( $("#instituteMobile1").val()== $("#instituteMobile3").val() || $("#instituteMobile2").val()== $("#instituteMobile3").val()||  $("#instituteMobile3").val()== $("#instituteHeadMobile").val() ){
		  
		alert("Mobile is all ready fill"); 
		$("#instituteMobile3").val("");
	  }	
  
  
}
else
{
alert("Invalid Mobile address.");
$("#instituteMobile3").val("");
}
}



} 

function validatemobile4()
{
var mobile= $("#instituteHeadMobile").val();


if(mobile !="")
{
	var mobileformat = /^[6-9]\d{9}$/gi;
if(mobile.match(mobileformat))
{
   if( $("#instituteMobile1").val()== $("#instituteHeadMobile").val() || $("#instituteMobile2").val()== $("#instituteHeadMobile").val()||  $("#instituteMobile3").val()== $("#instituteHeadMobile").val() ){
		  
		alert("Mobile is all ready fill"); 
		$("#instituteHeadMobile").val("");
	  }	
  
  
}
else
{
alert("Invalid Mobile address.");
$("#instituteHeadMobile").val("");
}
}



}




/// Duplicate Course Code

	function checkCourseCode() {
var courseYear = $("#inputCourseMaster").val().split("-")[0].trim();
//alert(courseYear);
	var instituteId = $("#instituteId").val();
	var instituteCourseCode= courseYear;
	
		var requestDto = {
		instituteId: instituteId,
		instituteCourseCode:instituteCourseCode
	}
	var courseURL = "../inst_proposal/find_duplicate_course_code";
			$.ajax({
				contentType: "application/json",
				dataType: 'json',
				timeout: 100000,
				data: JSON.stringify(requestDto),
				type: "POST",
				url: courseURL,
						success: function(res) {
									if (res != null && res != "") {
								//alert("This mobile number Already exist!!");
								
								$("#courseDuplicate").modal('show');
								$("#inputCourseMaster").val("");
								$("#courseYear").val("");
								
								$("#inputCourseMaster").focus;

										}
										
										else{
											
										}
			
						},
					error: function(e) {
			
					}
			});

	
	}
	
	
	function closeCourseModel(){
		$("#courseDuplicate").modal('hide');
	}
	
	
	




function pledgecertificate()
{
    var myFile="";
  myFile = $("#instituteFinancialProposalDocPath").val();
    console.log(myFile);
  var upld = myFile.split('.').pop();
  if(upld=='pdf'){
	  
	  const fi = document.getElementById('instituteFinancialProposalDocPath');
            // Check if any file is selected.
            if (fi.files.length > 0) {
                for (const i = 0; i <= fi.files.length - 1; i++) {
         
                    const fsize = fi.files.item(i).size;
                    const file = Math.round((fsize / 1024));
                    // The size of the file.
                    if (file >= 8192) {
                        alert(
                          "File too Big, please select a file less than 5 mb");
                    }
                }
            }
    
    
  }else{
    alert("Only PDF are allowed")
    document.getElementById("instituteFinancialProposalDocPath").value = "";
  }
}


function auditStatement()
{
    var myFile="";
  myFile = $("#attachedAudited2yearDocPath").val();
    console.log(myFile);
  var upld = myFile.split('.').pop();
  if(upld=='pdf'){
	   const fi = document.getElementById('attachedAudited2yearDocPath');
            // Check if any file is selected.
            if (fi.files.length > 0) {
                for (const i = 0; i <= fi.files.length - 1; i++) {
         
                    const fsize = fi.files.item(i).size;
                    const file = Math.round((fsize / 1024));
                    // The size of the file.
                    if (file >= 8192) {
                        alert(
                          "File too Big, please select a file less than 5 mb");
                    }
                }
            }
    
  }else{
    alert("Only PDF are allowed")
    document.getElementById("attachedAudited2yearDocPath").value = "";
  }
}



function legalAnualReport()
{
    var myFile="";
  myFile = $("#attachedAnnulReportDocPath").val();
    console.log(myFile);
  var upld = myFile.split('.').pop();
  if(upld=='pdf'){
	  
	   const fi = document.getElementById('attachedAnnulReportDocPath');
            // Check if any file is selected.
            if (fi.files.length > 0) {
                for (const i = 0; i <= fi.files.length - 1; i++) {
         
                    const fsize = fi.files.item(i).size;
                    const file = Math.round((fsize / 1024));
                    // The size of the file.
                    if (file >= 8192) {
                        alert(
                          "File too Big, please select a file less than 5 mb");
                    }
                }
            }
    
  }else{
    alert("Only PDF are allowed")
    document.getElementById("attachedAnnulReportDocPath").value = "";
  }
}


function bulidungRented()
{
    var myFile="";
  myFile = $("#instituteDeclarationDocPath").val();
    console.log(myFile);
  var upld = myFile.split('.').pop();
  if(upld=='pdf'){
	  
	   const fi = document.getElementById('instituteDeclarationDocPath');
            // Check if any file is selected.
            if (fi.files.length > 0) {
                for (const i = 0; i <= fi.files.length - 1; i++) {
         
                    const fsize = fi.files.item(i).size;
                    const file = Math.round((fsize / 1024));
                    // The size of the file.
                    if (file >= 8192) {
                        alert(
                          "File too Big, please select a file less than 5 mb");
                    }
                }
            }
    
  }else{
    alert("Only PDF are allowed")
    document.getElementById("instituteDeclarationDocPath").value = "";
  }
}



function instituteRegistration()
{
    var myFile="";
  myFile = $("#instituteDetailBuildingDocument").val();
    console.log(myFile);
  var upld = myFile.split('.').pop();
  if(upld=='pdf'){
	  
	  
	   const fi = document.getElementById('instituteDetailBuildingDocument');
            // Check if any file is selected.
            if (fi.files.length > 0) {
                for (const i = 0; i <= fi.files.length - 1; i++) {
         
                    const fsize = fi.files.item(i).size;
                    const file = Math.round((fsize / 1024));
                    // The size of the file.
                    if (file >= 8192) {
                        alert(
                          "File too Big, please select a file less than 5 mb");
                    }
                }
            }
    
  }else{
    alert("Only PDF are allowed")
    document.getElementById("instituteDetailBuildingDocument").value = "";
  }
}