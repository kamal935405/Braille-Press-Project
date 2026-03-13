
function addRows(){ 
	var table = document.getElementById('emptbl');
	var rowCount = table.rows.length;
	var cellCount = table.rows[0].cells.length; 
	var row = table.insertRow(rowCount);
	for(var i =0; i <= cellCount; i++){
		var cell = 'cell'+i;
		cell = row.insertCell(i);
		var copycel = document.getElementById('col'+i).innerHTML;
		cell.innerHTML=copycel;
		
	}
}
function deleteRows(){
	var table = document.getElementById('emptbl');
	var rowCount = table.rows.length;
	if(rowCount > '2'){
		var row = table.deleteRow(rowCount-1);
		rowCount--;
	}
	else{
		alert('There should be atleast one row');
	}
}




		function crrNo1(val) {

	var emailId  = $("#crrid1").val();
	
	
	var emailURL = "https://rciregistration.nic.in/rehabcouncil/api/findbycrrno.jsp?id="+emailId;
			$.ajax({
				contentType: "application/json",
				dataType: 'json',
				timeout: 100000,
				data: emailId,
				type: "GET",
				url: emailURL,
						success: function(res) {
							
					if (res.length != 0) {
					$.each(res, function(i, value) {
						//$("#consigneeName").val(value.customerCode + " - " + value.customerName);
						$("#nameCRR1").val(value.Name);
						$("#qualifiaction1").val(value.QualifciationAndPassingYear);
						$("#mobile1").val(value.MobileNo);
						$("#email1").val(value.EmailId);
						
					});
				}
									/*if (res != null && res != "") {
							
								
									$("#nameCRR").val(res.Name);
							

										}*/
										
										else{
											
										}
			
						},
					error: function(e) {
						
						
						alert("Invalid CRR No.");
						$("#crrid1").val('');
						
						$("#nameCRR1").val('');
						$("#qualifiaction1").val('');
						$("#mobile1").val('');
						$("#email1").val('');
			
					}
			});

	
	}
	
function crrNo2(val) {
	var emailId2  = $("#crrid2").val();
	var emailURL = "https://rciregistration.nic.in/rehabcouncil/api/findbycrrno.jsp?id="+emailId2;
			$.ajax({
				contentType: "application/json",
				dataType: 'json',
				timeout: 100000,
				data: emailId2,
				type: "GET",
				url: emailURL,
						success: function(res) {
							
					if (res.length != 0) {
					$.each(res, function(i, value) {
						//$("#consigneeName").val(value.customerCode + " - " + value.customerName);
						$("#nameCRR2").val(value.Name);
						$("#qualifiaction2").val(value.QualifciationAndPassingYear);
						$("#mobile2").val(value.MobileNo);
						$("#email2").val(value.EmailId);
					});
				}
										else{
											
										}
			
						},
					error: function(e) {
						
						
						alert("Invalid CRR No.");
						$("#crrid2").val('');
						
						$("#nameCRR2").val('');
						$("#qualifiaction2").val('');
						$("#mobile2").val('');
						$("#email2").val('');
			
					}
			});

	
	}
	
	
	function crrNo3(val) {
	var emailId3  = $("#crrid3").val();
	var emailURL = "https://rciregistration.nic.in/rehabcouncil/api/findbycrrno.jsp?id="+emailId3;
			$.ajax({
				contentType: "application/json",
				dataType: 'json',
				timeout: 100000,
				data: emailId3,
				type: "GET",
				url: emailURL,
						success: function(res) {
							
					if (res.length != 0) {
					$.each(res, function(i, value) {
						//$("#consigneeName").val(value.customerCode + " - " + value.customerName);
						$("#nameCRR3").val(value.Name);
						$("#qualifiaction3").val(value.QualifciationAndPassingYear);
						$("#mobile3").val(value.MobileNo);
						$("#email3").val(value.EmailId);
					});
				}
										else{
											
										}
			
						},
					error: function(e) {
						alert("Invalid CRR No.");
						$("#crrid3").val('');
						
						$("#nameCRR3").val('');
						$("#qualifiaction3").val('');
						$("#mobile3").val('');
						$("#email3").val('');
			
					}
			});

	
	}
	
	
	
	
	
		function crrNo4(val) {
	var emailId4 = $("#crrid4").val();
	var emailURL = "https://rciregistration.nic.in/rehabcouncil/api/findbycrrno.jsp?id="+emailId4;
			$.ajax({
				contentType: "application/json",
				dataType: 'json',
				timeout: 100000,
				data: emailId4,
				type: "GET",
				url: emailURL,
						success: function(res) {
							
					if (res.length != 0) {
					$.each(res, function(i, value) {
						//$("#consigneeName").val(value.customerCode + " - " + value.customerName);
						$("#nameCRR4").val(value.Name);
						$("#qualifiaction4").val(value.QualifciationAndPassingYear);
						$("#mobile4").val(value.MobileNo);
						$("#email4").val(value.EmailId);
					});
				}
										else{
											
										}
			
						},
					error: function(e) {
						
						alert("Invalid CRR No.");
						$("#crrid4").val('');
						
						$("#nameCRR4").val('');
						$("#qualifiaction4").val('');
						$("#mobile4").val('');
						$("#email4").val('');
			
					}
			});

	
	}
	
	
	function crrNo5(val) {
	var emailId5 = $("#crrid5").val();
	var emailURL = "https://rciregistration.nic.in/rehabcouncil/api/findbycrrno.jsp?id="+emailId5;
			$.ajax({
				contentType: "application/json",
				dataType: 'json',
				timeout: 100000,
				data: emailId5,
				type: "GET",
				url: emailURL,
						success: function(res) {
							
					if (res.length != 0) {
					$.each(res, function(i, value) {
						//$("#consigneeName").val(value.customerCode + " - " + value.customerName);
						$("#nameCRR5").val(value.Name);
						$("#qualifiaction5").val(value.QualifciationAndPassingYear);
						$("#mobile5").val(value.MobileNo);
						$("#email5").val(value.EmailId);
					});
				}
										else{
											
										}
			
						},
					error: function(e) {
						
						alert("Invalid CRR No.");
						$("#crrid5").val('');
						
						$("#nameCRR5").val('');
						$("#qualifiaction5").val('');
						$("#mobile5").val('');
						$("#email5").val('');
			
					}
			});

	
	}
	
	
	
	function onlyNumberKey(evt) { 
          
        // Only ASCII charactar in that range allowed 
        var ASCIICode = (evt.which) ? evt.which : evt.keyCode 
        if (ASCIICode > 31 && (ASCIICode < 48 || ASCIICode > 57)) 
            return false; 
        return true; 
    }
	
	
	
	
	
	
	
	function transationFee(val) {
	var txdid = $("#transactionFeeHDFC").val();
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
						$("#transactionDate").val(value.Txndate);
						$("#transactioAmount").val(value.TxnAmount);
						$("#bankrefId").val(value.BankRefId);
						$("#paymentMode").val(value.PaymentMode);
						$("#accadmicSession").val(value.acadSession);
						
						
						
					});
				}
										else{
											
										}
										
									
			
						},
					error: function(e) {
						
						alert("This Transaction Id  not valid ");
						$("#transactionFeeHDFC").val("");
						$("#transactionDate").val("");
						$("#transactioAmount").val("");
						$("#bankrefId").val("");
						$("#paymentMode").val("");
						$("#accadmicSession").val("");
								
			
					}
			});
checkTransactionId();	
	
	}
	
	
	
	function checkTransactionId() {

	var feeTransationId = $("#transactionFeeHDFC").val();
	
	//alert(feeTransationId);
		var requestDto = {
		feeTransationId: feeTransationId
	
	}
	var courseURL = "../inst_proposal/find_duplicate_transaction_id";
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
								
								$("#transactionDuplicate").modal('show');
								$("#transactionFeeHDFC").val("");
								$("#transactionDate").val("");
								$("#transactioAmount").val("");
								$("#bankrefId").val("");
								$("#paymentMode").val("");
								$("#accadmicSession").val("");

										}
										
										else{
											
										
										}
			
						},
					error: function(e) {
						
							
			
					}
			});

	
	}
	
	function closeTransaction()
	{
	$("#transactionDuplicate").modal('hide');	
	}
	
	
	
	
function nocByGov()
{
    var myFile="";
  myFile = $("#nocStateGovPath1").val();
    console.log(myFile);
  var upld = myFile.split('.').pop();
  if(upld=='pdf'){
	  
	   const fi = document.getElementById('nocStateGovPath1');
            // Check if any file is selected.
            if (fi.files.length > 0) {
                for (const i = 0; i <= fi.files.length - 1; i++) {
         
                    const fsize = fi.files.item(i).size;
                    const file = Math.round((fsize / 1024));
                    // The size of the file.
                    if (file >= 8192) {
                        alert(
                          "File too Big, please select a file less than 5 mb");
                           document.getElementById("nocStateGovPath1").value = "";
                    }
                }
            }
    
  }else{
    alert("Only PDF are allowed")
    document.getElementById("nocStateGovPath1").value = "";
  }
}




function pwdCertificate()
{
    var myFile="";
  myFile = $("#pwdCertificatePath1").val();
    console.log(myFile);
  var upld = myFile.split('.').pop();
  if(upld=='pdf'){
	  
	    const fi = document.getElementById('pwdCertificatePath1');
            // Check if any file is selected.
            if (fi.files.length > 0) {
                for (const i = 0; i <= fi.files.length - 1; i++) {
         
                    const fsize = fi.files.item(i).size;
                    const file = Math.round((fsize / 1024));
                    // The size of the file.
                    if (file >= 8192) {
                        alert(
                          "File too Big, please select a file less than 5 mb");
                          document.getElementById("pwdCertificatePath1").value = "";
                    }
                }
            }
    
  }else{
    alert("Only PDF are allowed")
    document.getElementById("pwdCertificatePath1").value = "";
  }
}

function medicalCenter()
{
    var myFile="";
  myFile = $("#instAttachMesicalCentrePath1").val();
    console.log(myFile);
  var upld = myFile.split('.').pop();
  if(upld=='pdf'){
	  
	  
	    const fi = document.getElementById('instAttachMesicalCentrePath1');
            // Check if any file is selected.
            if (fi.files.length > 0) {
                for (const i = 0; i <= fi.files.length - 1; i++) {
         
                    const fsize = fi.files.item(i).size;
                    const file = Math.round((fsize / 1024));
                    // The size of the file.
                    if (file >= 8192) {
                        alert(
                          "File too Big, please select a file less than 5 mb");
                           document.getElementById("instAttachMesicalCentrePath1").value = "";
                    }
                }
            }
    
  }else{
    alert("Only PDF are allowed")
    document.getElementById("instAttachMesicalCentrePath1").value = "";
  }
}


function udidDoc()
{
    var myFile="";
  myFile = $("#udidCwnsDocPath1").val();
    console.log(myFile);
  var upld = myFile.split('.').pop();
  if(upld=='pdf'){
	  
	   const fi = document.getElementById('udidCwnsDocPath1');
            // Check if any file is selected.
            if (fi.files.length > 0) {
                for (const i = 0; i <= fi.files.length - 1; i++) {
         
                    const fsize = fi.files.item(i).size;
                    const file = Math.round((fsize / 1024));
                    // The size of the file.
                    if (file >= 8192) {
                        alert(
                          "File too Big, please select a file less than 5 mb");
                           document.getElementById("udidCwnsDocPath1").value = "";
                    }
                }
            }
    
  }else{
    alert("Only PDF are allowed")
    document.getElementById("udidCwnsDocPath1").value = "";
  }
}
	
	function schooldoc()
{
    var myFile="";
  myFile = $("#schoolDocPath1").val();
    console.log(myFile);
  var upld = myFile.split('.').pop();
  if(upld=='pdf'){
	  
	  const fi = document.getElementById('schoolDocPath1');
            // Check if any file is selected.
            if (fi.files.length > 0) {
                for (const i = 0; i <= fi.files.length - 1; i++) {
         
                    const fsize = fi.files.item(i).size;
                    const file = Math.round((fsize / 1024));
                    // The size of the file.
                    if (file >= 8192) {
                        alert(
                          "File too Big, please select a file less than 5 mb");
                           document.getElementById("schoolDocPath1").value = "";
                    }
                }
            }
    
  }else{
    alert("Only PDF are allowed")
    document.getElementById("schoolDocPath1").value = "";
  }
}
	