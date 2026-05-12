<!DOCTYPE html>
<html>
<head>
    <title>Поиск сотрудника</title>
    <meta charset="UTF-8">
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 40px;
        }
        form {
            max-width: 500px;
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
        input[type="text"], input[type="number"] {
            width: 100%;
            padding: 8px;
            margin-bottom: 16px;
            border: 1px solid #ddd;
            border-radius: 4px;
            box-sizing: border-box;
        }
        .optional {
            font-size: 0.8em;
            color: #666;
        }
        input[type="submit"] {
            background-color: #007BFF;
            color: white;
            padding: 10px 15px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            font-size: 16px;
        }
        input[type="submit"]:hover {
            background-color: #0056b3;
        }
        .back-link {
            display: block;
            text-align: center;
            margin-top: 16px;
            color: #007BFF;
            text-decoration: none;
        }
        .back-link:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
    <h2>Поиск сотрудника</h2>
    <form action="/employee/search" method="get">
        <label for="n">ID (необязательно):</label>
        <input type="number" id="n" name="n" min="1" placeholder="Например: 1">

        <label for="name">Имя (необязательно):</label>
        <input type="text" id="name" name="name" placeholder="Например: Иван">

        <label for="location">Местоположение (необязательно):</label>
        <input type="text" id="location" name="location" placeholder="Например: Москва">

        <input type="submit" value="Найти сотрудника">
    </form>
    <a href="/" class="back-link">← На главную</a>
</body>
</html>