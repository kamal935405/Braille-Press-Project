function rentOwnExtension(event){
 document.getElementById("buildingExtension").value = event.target.value;
}


function bulidingAreaExtenion(val)
{
	//orgArea  orgbuiltArea
	var campusArea=parseInt(document.getElementById("orgAreaExtension").value);
	
	var campusBuiltArea=parseInt(document.getElementById("orgAreaBuiltExtension").value);
	
	if(campusArea<campusBuiltArea){
		alert(" Built area not more than total campus area.")
		$("#orgAreaBuiltExtension").val("");
	}
	
	else{}
}




function extChangeCourse(val){
	var course=$("#inputCourseMaster").val();
	//alert(course);
	
	var courseYear = course.split("-")[1].trim();
	//alert(courseYear);
	//$(courseYear).appendTo('#courseYear');
	$("#courseYear").val(courseYear);
	
}




	function transationFeeExt1(val) {
	var txdid = $("#extTransactionId").val();
	var emailURL = "https://rciregistration.nic.in/rehabcouncil/api/findbyfee.jsp?txdid="+txdid;
			$.ajax({
				contentType: "application/json",
				dataType: 'json',
				timeout: 100000,
				data: txdid,
				type: "GET",
				url: emailURL,
						success: function(res) {
							
					if (res.length != 0) {
					$.each(res, function(i, value) {
						//$("#consigneeName").val(value.customerCode + " - " + value.customerName);
						$("#transactionDateEx1").val(value.Txndate);
						$("#transactioAmountEx1").val(value.TxnAmount);
						$("#bankrefIdEx1").val(value.BankRefId);
						$("#paymentModeEx1").val(value.PaymentMode);
						$("#accadmicSessionEx1").val(value.acadSession);
					});
				}
										else{
											
										}
			
						},
					error: function(e) {
						alert("This Transaction Id  not valid ");
						$("#extTransactionId").val("");
							$("#transactionDateEx1").val("");
						$("#transactioAmountEx1").val("");
						$("#bankrefIdEx1").val("");
						$("#paymentModeEx1").val("");
						$("#accadmicSessionEx1").val("");
			
					}
			});

	
	}
	
	
	
	function transationFeeExt2(val) {
	var txdid = $("#extTransactionId2").val();
	var emailURL = "https://rciregistration.nic.in/rehabcouncil/api/findbyfee.jsp?txdid="+txdid;
			$.ajax({
				contentType: "application/json",
				dataType: 'json',
				timeout: 100000,
				data: txdid,
				type: "GET",
				url: emailURL,
						success: function(res) {
							
					if (res.length != 0) {
					$.each(res, function(i, value) {
						//$("#consigneeName").val(value.customerCode + " - " + value.customerName);
						$("#transactionDateEx2").val(value.Txndate);
						$("#transactioAmountEx2").val(value.TxnAmount);
						$("#bankrefIdEx2").val(value.BankRefId);
						$("#paymentModeEx2").val(value.PaymentMode);
						$("#accadmicSessionEx2").val(value.acadSession);
					});
				}
										else{
											
										}
			
						},
					error: function(e) {
			
				alert("This Transaction Id  not valid ");
						$("#extTransactionId2").val("");
							$("#transactionDateEx2").val("");
						$("#transactioAmountEx2").val("");
						$("#bankrefIdEx2").val("");
						$("#paymentModeEx2").val("");
						$("#accadmicSessionEx2").val("");
			
					}
			});

	
	}
	
	
	
	
	
	/////////////////////////////////////////////////
	
	
function onlyNumberKey(evt) { 
          
        // Only ASCII charactar in that range allowed 
        var ASCIICode = (evt.which) ? evt.which : evt.keyCode 
        if (ASCIICode > 31 && (ASCIICode < 48 || ASCIICode > 57)) 
            return false; 
        return true; 
    }
	
	
function approvalDocumentExt()
{
    var myFile="";
  myFile = $("#approvalDoc1").val();
    console.log(myFile);
  var upld = myFile.split('.').pop();
  if(upld=='pdf'){
	  
	  
	   const fi = document.getElementById('approvalDoc1');
            // Check if any file is selected.
            if (fi.files.length > 0) {
                for (const i = 0; i <= fi.files.length - 1; i++) {
         
                    const fsize = fi.files.item(i).size;
                    const file = Math.round((fsize / 1024));
                    // The size of the file.
                    if (file >= 8192) {
                        alert(
                          "File too Big, please select a file less than 5 mb");
                           document.getElementById("approvalDoc1").value = "";
                    }
                }
            }
    
  }else{
    alert("Only PDF are allowed")
    document.getElementById("approvalDoc1").value = "";
  }
}
	
	
	function affUniversityExt()
{
    var myFile="";
  myFile = $("#affillatingDoc1").val();
    console.log(myFile);
  var upld = myFile.split('.').pop();
  if(upld=='pdf'){
	  
	  
	   const fi = document.getElementById('affillatingDoc1');
            // Check if any file is selected.
            if (fi.files.length > 0) {
                for (const i = 0; i <= fi.files.length - 1; i++) {
         
                    const fsize = fi.files.item(i).size;
                    const file = Math.round((fsize / 1024));
                    // The size of the file.
                    if (file >= 8192) {
                        alert(
                          "File too Big, please select a file less than 5 mb");
                            document.getElementById("affillatingDoc1").value = "";
                    }
                }
            }
    
  }else{
    alert("Only PDF are allowed")
    document.getElementById("affillatingDoc1").value = "";
  }
}




	function auditAccountExt()
{
    var myFile="";
  myFile = $("#auditDoc1").val();
    console.log(myFile);
  var upld = myFile.split('.').pop();
  if(upld=='pdf'){
	  
	  
	   const fi = document.getElementById('auditDoc1');
            // Check if any file is selected.
            if (fi.files.length > 0) {
                for (const i = 0; i <= fi.files.length - 1; i++) {
         
                    const fsize = fi.files.item(i).size;
                    const file = Math.round((fsize / 1024));
                    // The size of the file.
                    if (file >= 8192) {
                        alert(
                          "File too Big, please select a file less than 5 mb");
                            document.getElementById("auditDoc1").value = "";
                    }
                }
            }
    
  }else{
    alert("Only PDF are allowed")
    document.getElementById("auditDoc1").value = "";
  }
}



function spcialDocExt()
{
    var myFile="";
  myFile = $("#documentPath1").val();
    console.log(myFile);
  var upld = myFile.split('.').pop();
  if(upld=='pdf'){
	  
	  
	   const fi = document.getElementById('documentPath1');
            // Check if any file is selected.
            if (fi.files.length > 0) {
                for (const i = 0; i <= fi.files.length - 1; i++) {
         
                    const fsize = fi.files.item(i).size;
                    const file = Math.round((fsize / 1024));
                    // The size of the file.
                    if (file >= 8192) {
                        alert(
                          "File too Big, please select a file less than 5 mb");
                           document.getElementById("documentPath1").value = "";
                    }
                }
            }
    
  }else{
    alert("Only PDF are allowed")
    document.getElementById("documentPath1").value = "";
  }
}