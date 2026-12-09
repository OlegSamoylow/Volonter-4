# Програма обліку участі волонтерів у змінах громадських проєктів (Волонтерський центр) з використанням СКБД MongoDB

Дійові особи: волонтер, координатор, керівник центру.
Варіант використання: облік участі волонтерів у змінах громадських проєктів.

- База даних: `volunteer`
- Колекція: `volunteer-shift`
- CSV-файл: `src/main/resources/volunteer.csv`

## Кроки виконання
1. Встановив MongoDB Community Server (Complete -> "Run service as Network Service user") і MongoDB Compass.
1. У Compass створіть базу даних `volunteer` і колекцію `volunteer-shift`.
1. Запустив: `mvn exec:java -D"exec.mainClass=com.volunteer.VolunteerApplication"`.
1. Виконав команди послідовно: 1, 2, 3, 1, 4.

## Результати виконання програми
```
Введіть номер команди (1-4): 1
2026-12-09 15:33:28.601  INFO 18600 --- [lication.main()] org.mongodb.driver.connection            : Opened connection [connectionId{localValue:3, serverValue:20}] to localhost:27017
8 документів про участь у змінах завантажено з CSV.
1. Додати участь волонтерів у змінах з CSV-файлу
2. Подивитись участь волонтерів у змінах
3. Видалити участь волонтерів у змінах
4. Вихід
Введіть номер команди (1-4): 2
Знайдено 8 документів про участь у змінах:
VolunteerShift { id="6b1958a8338a193cd6dcb326"
 volunteerFirstName="Максим"
 volunteerLastName="Бондаренко"
 coordinatorFirstName="Ірина"
 coordinatorLastName="Савченко"
 centerHeadLastName="Мороз"
 projectName="Допомога переселенцям"
 projectLocation="Черкаси, вул. Байди Вишневецького, 30"
 shiftDate="2026-11-03"
 startTime="09:00:00"
 endTime="13:00:00"
 hoursWorked="4"
 participationStatus="Відвідав"
}
VolunteerShift { id="6b1958a8338a193cd6dcb327"
 volunteerFirstName="Софія"
 volunteerLastName="Ткаченко"
 coordinatorFirstName="Ірина"
 coordinatorLastName="Савченко"
 centerHeadLastName="Мороз"
 projectName="Допомога переселенцям"
 projectLocation="Черкаси, вул. Байди Вишневецького, 30"
 shiftDate="2026-11-03"
 startTime="09:00:00"
 endTime="13:00:00"
 hoursWorked="4"
 participationStatus="Відвідала"
}
VolunteerShift { id="6b1958a8338a193cd6dcb328"
 volunteerFirstName="Андрій"
 volunteerLastName="Кравчук"
 coordinatorFirstName="Ірина"
 coordinatorLastName="Савченко"
 centerHeadLastName="Мороз"
 projectName="Допомога переселенцям"
 projectLocation="Черкаси, вул. Байди Вишневецького, 30"
 shiftDate="2026-11-03"
 startTime="09:00:00"
 endTime="13:00:00"
 hoursWorked="0"
 participationStatus="Не з'явився"
}
VolunteerShift { id="6b1958a8338a193cd6dcb329"
 volunteerFirstName="Наталія"
 volunteerLastName="Лисенко"
 coordinatorFirstName="Тарас"
 coordinatorLastName="Гончар"
 centerHeadLastName="Мороз"
 projectName="Прибирання міського парку"
 projectLocation="Черкаси, Митницька площа"
 shiftDate="2026-11-07"
 startTime="10:00:00"
 endTime="14:00:00"
 hoursWorked="4"
 participationStatus="Відвідала"
}
VolunteerShift { id="6b1958a8338a193cd6dcb32a"
 volunteerFirstName="Олександр"
 volunteerLastName="Руденко"
 coordinatorFirstName="Тарас"
 coordinatorLastName="Гончар"
 centerHeadLastName="Мороз"
 projectName="Прибирання міського парку"
 projectLocation="Черкаси, Митницька площа"
 shiftDate="2026-11-07"
 startTime="10:00:00"
 endTime="14:00:00"
 hoursWorked="4"
 participationStatus="Відвідав"
}
VolunteerShift { id="6b1958a8338a193cd6dcb32b"
 volunteerFirstName="Юлія"
 volunteerLastName="Шевчук"
 coordinatorFirstName="Тарас"
 coordinatorLastName="Гончар"
 centerHeadLastName="Мороз"
 projectName="Прибирання міського парку"
 projectLocation="Черкаси, Митницька площа"
 shiftDate="2026-11-07"
 startTime="10:00:00"
 endTime="12:00:00"
 hoursWorked="2"
 participationStatus="Пішла раніше"
}
VolunteerShift { id="6b1958a8338a193cd6dcb32c"
 volunteerFirstName="Денис"
 volunteerLastName="Мельник"
 coordinatorFirstName="Ірина"
 coordinatorLastName="Савченко"
 centerHeadLastName="Мороз"
 projectName="Збір гуманітарної допомоги"
 projectLocation="Черкаси, вул. Смілянська, 15"
 shiftDate="2026-11-14"
 startTime="12:00:00"
 endTime="16:00:00"
 hoursWorked="4"
 participationStatus="Відвідав"
}
VolunteerShift { id="6b1958a8338a193cd6dcb32d"
 volunteerFirstName="Олена"
 volunteerLastName="Поліщук"
 coordinatorFirstName="Ірина"
 coordinatorLastName="Савченко"
 centerHeadLastName="Мороз"
 projectName="Збір гуманітарної допомоги"
 projectLocation="Черкаси, вул. Смілянська, 15"
 shiftDate="2026-11-14"
 startTime="12:00:00"
 endTime="16:00:00"
 hoursWorked="4"
 participationStatus="Відвідала"
}
1. Додати участь волонтерів у змінах з CSV-файлу
2. Подивитись участь волонтерів у змінах
3. Видалити участь волонтерів у змінах
4. Вихід
Введіть номер команди (1-4): 3
Записи про участь у змінах видалено.
1. Додати участь волонтерів у змінах з CSV-файлу
2. Подивитись участь волонтерів у змінах
3. Видалити участь волонтерів у змінах
4. Вихід
Введіть номер команди (1-4): 1
8 документів про участь у змінах завантажено з CSV.
1. Додати участь волонтерів у змінах з CSV-файлу
2. Подивитись участь волонтерів у змінах
3. Видалити участь волонтерів у змінах
4. Вихід
Введіть номер команди (1-4): 4
2026-12-09 15:36:35.890  INFO 18600 --- [ionShutdownHook] org.mongodb.driver.connection            : Closed connection [connectionId{localValue:3, serverValue:20}] to localhost:27017 because the pool has been closed.
PS C:\Users\Ол\Desktop\volunteer-app>
```
