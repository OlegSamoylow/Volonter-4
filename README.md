# Програма обліку участі волонтерів у змінах громадських проєктів (Волонтерський центр) з використанням СКБД MongoDB

Дійові особи: волонтер, координатор, керівник центру.
Варіант використання: облік участі волонтерів у змінах громадських проєктів.

- База даних: `volunteer`
- Колекція: `volunteer-shift`
- CSV-файл: `src/main/resources/volunteer.csv`

## Кроки для виконання
1. Встановіть JDK і Maven, налаштуйте `MAVEN_HOME` та `PATH`.
1. Встановіть MongoDB Community Server (Complete -> "Run service as Network Service user") і MongoDB Compass.
1. У Compass створіть базу даних `volunteer` і колекцію `volunteer-shift`.
1. Зберіть програму: `mvn clean install`.
1. Запустіть: `mvn exec:java -D"exec.mainClass=com.volunteer.VolunteerApplication"`.
1. Виконайте команди послідовно: 1, 2, 3, 1, 4.

## Результати виконання програми
```
<вставте сюди вивід консолі після запуску на своєму комп'ютері>
```
