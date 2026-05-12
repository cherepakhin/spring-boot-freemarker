<!DOCTYPE html>
<html>
<head>
    <title>Результаты поиска</title>
    <meta charset="UTF-8">
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { padding: 10px; border: 1px solid #ccc; text-align: left; }
        th { background-color: #f0f0f0; }
        .empty { color: #999; font-style: italic; }
        .back { margin-top: 20px; }
    </style>
</head>
<body>
    <h2>Результаты поиска</h2>
    <p><strong>Запрос:</strong> ${query}</p>

    <#if results?size == 0>
        <p class="empty">Сотрудники не найдены.</p>
    <#else>
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Имя</th>
                    <th>Местоположение</th>
                    <th>Действия</th>
                </tr>
            </thead>
            <tbody>
                <#list results as emp>
                    <tr>
                        <td>${emp.n}</td>
                        <td>${emp.name}</td>
                        <td>${emp.location}</td>
                        <td><a href="/employee/${emp.n}">Просмотреть</a></td>
                    </tr>
                </#list>
            </tbody>
        </table>
    </#if>

    <div class="back">
        <a href="/employee/search">← Новый поиск</a> |
        <a href="/">На главную</a>
    </div>
</body>
</html>