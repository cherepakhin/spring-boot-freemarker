<!DOCTYPE html>
<html>
<head>
<title>Team members</title>
</head>
<body>

	<h3>Dear ${name},</h3>
	
	<p>You are assigned to work with the following team members:</p>
	<ol>
		<#list teamMembers as teamMember>
		
			<li>${teamMember}</li>
			
		</#list>
		
	</ol>	
	
</body>
</html>