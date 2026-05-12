<!DOCTYPE html>
<html>
<head>
    <title>Добавить новую команду</title>
    <meta charset="UTF-8">
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 40px;
        }
        form {
            max-width: 400px;
            margin: 0 auto;
            padding: 20px;
            border: 1px solid #ccc;
            border-radius: 8px;
            background-color: #f9f9f9;
        }
        label {
            display: block;
            margin-bottom: 8px;
            font-weight: bold;
        }
        input[type="text"] {
            width: 100%;
            padding: 8px;
            margin-bottom: 16px;
            border: 1px solid #ddd;
            border-radius: 4px;
            box-sizing: border-box;
        }
        input[type="submit"] {
            background-color: #4CAF50;
            color: white;
            padding: 10px 15px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            font-size: 16px;
        }
        input[type="submit"]:hover {
            background-color: #45a049;
        }
    </style>
</head>
<body>
    <h2>Создать новую команду</h2>
    <form action="/teams/team/add_team" method="post">
        <label for="name">Название команды:</label>
        <input type="text" id="name" name="teamName" placeholder="Введите название" required>

        <input type="submit" value="Добавить команду">
    </form>
    <p><a href="/teams/">Назад к списку команд</a></p>
</body>
</html>