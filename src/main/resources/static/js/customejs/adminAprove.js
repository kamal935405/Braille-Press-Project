
		
		function view(num)
		{
			
			var insttId= document.getElementById(num).value;
			alert(insttId);
			
			var instituteId=insttId.split(",")[0].trim();
			var instProposalId=insttId.split(",")[1].trim();
			alert(instituteId);
			alert(instProposalId);
			
			location.href="http://localhost:8080/admin_fresh_proposal_home"
			var dto = {
		instituteId: instituteId,
		instProposalId:instProposalId
	}
			

		}
		
	