



		function crrNo1C(val) {

	var emailId  = $("#crrid1C").val();
	
	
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
						$("#nameCRR1C").val(value.Name);
						$("#qualifiaction1C").val(value.QualifciationAndPassingYear);
						$("#mobile1C").val(value.MobileNo);
						$("#email1C").val(value.EmailId);
						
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
							$("#crrid1C").val('');
						$("#nameCRR1C").val('');
						$("#qualifiaction1C").val('');
						$("#mobile1C").val('');
						$("#email1C").val('');
			
			
					}
			});

	
	}
	
function crrNo2C(val) {
	var emailId2  = $("#crrid2C").val();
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
						$("#nameCRR2C").val(value.Name);
						$("#qualifiaction2C").val(value.QualifciationAndPassingYear);
						$("#mobile2C").val(value.MobileNo);
						$("#email2C").val(value.EmailId);
					});
				}
										else{
											
										}
			
						},
					error: function(e) {
						
							alert("Invalid CRR No.");
							$("#crrid2C").val('');
						$("#nameCRR2C").val('');
						$("#qualifiaction2C").val('');
						$("#mobile2C").val('');
						$("#email2C").val('');
			
					}
			});

	
	}
	
	
	function crrNo3C(val) {
	var emailId3  = $("#crrid3C").val();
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
						$("#nameCRR3C").val(value.Name);
						$("#qualifiaction3C").val(value.QualifciationAndPassingYear);
						$("#mobile3C").val(value.MobileNo);
						$("#email3C").val(value.EmailId);
					});
				}
										else{
											
										}
			
						},
					error: function(e) {
			
			alert("Invalid CRR No.");
							$("#crrid3C").val('');
						$("#nameCRR3C").val('');
						$("#qualifiaction3C").val('');
						$("#mobile3C").val('');
						$("#email3C").val('');
					}
			});

	
	}
	
	
		function crrNo4C(val) {
	var emailId4 = $("#crrid4C").val();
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
						$("#nameCRR4C").val(value.Name);
						$("#qualifiaction4C").val(value.QualifciationAndPassingYear);
						$("#mobile4C").val(value.MobileNo);
						$("#email4C").val(value.EmailId);
					});
				}
										else{
											
										}
			
						},
					error: function(e) {
						
						alert("Invalid CRR No.");
							$("#crrid4C").val('');
						$("#nameCRR4C").val('');
						$("#qualifiaction4C").val('');
						$("#mobile4C").val('');
						$("#email4C").val('');
			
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
	
	
	
	function transationFeeC(val) {
	var txdid = $("#transactionFeeHDFCC").val();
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
						$("#transactionDateC").val(value.Txndate);
						$("#transactioAmountC").val(value.TxnAmount);
						$("#bankrefIdC").val(value.BankRefId);
						$("#paymentModeC").val(value.PaymentMode);
						$("#accadmicSessionC").val(value.acadSession);
					});
				}
										else{
											
										}
			
						},
					error: function(e) {
						
						alert("This Transaction Id  not valid ");
						$("#transactionFeeHDFCC").val("");
						$("#transactionDateC").val("");
						$("#transactioAmountC").val("");
						$("#bankrefIdC").val("");
						$("#paymentModeC").val("");
						$("#accadmicSessionC").val("");
			
					}
			});

	checkTransactionIdC() ;
	}
	
	
	
	function checkTransactionIdC() {

	var feeTransationId = $("#transactionFeeHDFCC").val();
	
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
								
						$("#transactionDuplicateC").modal('show');
						$("#transactionFeeHDFCC").val("");
						$("#transactionDateC").val("");
						$("#transactioAmountC").val("");
						$("#bankrefIdC").val("");
						$("#paymentModeC").val("");
						$("#accadmicSessionC")
							

										}
										
										else{
											
										}
			
						},
					error: function(e) {
			
					}
			});

	
	}
	
	function closeTransactionC()
	{
	$("#transactionDuplicateC").modal('hide');	
	}
	
	
	
	
	function nocGovC()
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



function pwdC()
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