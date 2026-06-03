# React shop
Это демо, концепт онлайн-магазин одежды. Для создания приложения были использованны следующие технологии: Java Spring, Spring Boot, Hibernate, PostgresSQL, Lombok, Thymeleaf и Oauth2.

## Инструкция по запуску

1) Создать базу данных для PostgreSQL:
```console
CREATE DATABASE Shop;
```

2) Указать переменные среды базы данных:
```console
export DB_DATABASE=НАЗВАНИЕ_БАЗЫ_ДАННЫХ;
export DB_USERNAME=ВАШ_ПОЛЬЗОВАТЕЛЬ;
export DB_PASSWORD=ВАШ_ПАРОЛЬ;
```
(В Windows нужно использовать set вместо export, а также указанная DB_DATABASE должна уже быть созданной)

3) Запустить программу:
```console
./mvnw spring-boot:run
```

4) Открыть в браузере: http://localhost:8080/

![site](https://github.com/MaximSadovskiy/ReactShop/blob/main/PhotoSite.png)
