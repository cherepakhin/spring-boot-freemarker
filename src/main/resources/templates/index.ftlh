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
    <p><a href="/team/add_team">Добавить команду</a></p>
</body>
</html>