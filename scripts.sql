-- SQL запросы для ДЗ

-- 1. Студенты с возрастом между 10 и 20
SELECT * FROM student WHERE age BETWEEN 10 AND 20;

-- 2. Только имена студентов
SELECT name FROM student;

-- 3. Студенты, у которых в имени есть буква 'О'
SELECT * FROM student WHERE name LIKE '%О%';

-- 4. Студенты, у которых возраст меньше идентификатора
SELECT * FROM student WHERE age < id;

-- 5. Студенты, отсортированные по возрасту
SELECT * FROM student ORDER BY age;