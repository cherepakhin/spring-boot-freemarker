<!DOCTYPE html>
<html>
<head>
<title>Team members</title>
</head>
<body>
    <p>Team : n= ${team.n}, name = ${team.name}</p>
	<p>Team members:</p>
	<ol>
		<#list teamMembers as teamMember>
			<li>${teamMember.name}</li>
		</#list>
	</ol>

	<p>Team members from <b>OBJECT</b> team:</p>
	<ol>
		<#list team.members as teamMember>
			<li><a href="/teams/employee/${teamMember.n}">${teamMember.name}</a></li>
		</#list>
		<br/>
		<a href="javascript:history.back()">Go Back</a>
	</ol>

</body>
</html>