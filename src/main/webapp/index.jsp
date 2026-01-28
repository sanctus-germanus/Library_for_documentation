<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Главная страница</title>
    <style>
        /* Основные стили для страницы */
        body {
            font-family: Arial, sans-serif;
            background-color: #f0f0f0;
            color: #333;
            margin: 0;
            padding: 0;
        }

        /* Стили для контейнера */
        .container {
            max-width: 800px;
            margin: 0 auto;
            padding: 20px;
            background: #fff;
            border-radius: 8px;
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
        }

        /* Стиль заголовка */
        .centered-header {
            font-size: 36px;
            text-align: center;
            margin-bottom: 30px;
        }

        /* Стили для списка ссылок */
        .link-list {
            list-style-type: none;
            padding: 0;
            text-align: center;
        }

        .link-list li {
            margin: 20px 0;
        }

        .link-list a {
            display: inline-block;
            text-decoration: none;
            color: #fff;
            background: #007BFF;
            padding: 15px 30px;
            border-radius: 5px;
            font-size: 18px;
            transition: background-color 0.3s ease;
        }

        .link-list a:hover {
            background-color: #0056b3;
        }

    </style>
</head>
<body>
<div class="container">
    <h1 class="centered-header">Главная страница</h1>
    <ul class="link-list">
        <li><a href="/people">Список абонентов</a></li>
        <li><a href="/materials">Список материалов</a></li>
    </ul>
</div>
</body>
</html>