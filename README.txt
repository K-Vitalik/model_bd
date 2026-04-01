Система підтримки прийняття рішень (СППР)

Що є в архіві:
- повний код Java-проєкту
- база даних MySQL (schema.sql)
- аналітичний блок з ранжуванням альтернатив
- підтримка критеріїв типу maximize/minimize
- ваги критеріїв
- пояснення рішення

Що потрібно змінити перед запуском:
1. Відкрити файл src/database/DBConnection.java
2. За потреби змінити:
   USER = "root"
   PASSWORD = "admin"
3. Створити базу через schema.sql
4. Додати MySQL JDBC Driver у проєкт

Структура:
src/
  model/
  database/
  service/
  Main.java

Головний файл запуску:
Main.java
