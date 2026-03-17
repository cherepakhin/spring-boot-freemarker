<!DOCTYPE html>
<html>
<head>
<title>Main</title>
</head>
<body>
	<p>Команды:</p>
	<ol>
		<#list teams as team>
			<li><a href="/team/${team.n}">${team.name}</a></li>
		</#list>
		<br/>
	</ol>

    <p><a href="/team/1">Посмотреть команду 1</a></p>
</body>
</html>