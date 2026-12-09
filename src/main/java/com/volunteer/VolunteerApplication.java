package com.volunteer;

import com.opencsv.CSVReader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Додаток для обліку участі волонтерів у змінах громадських проєктів волонтерського центру.
 *
 * Дійові особи: волонтер, координатор, керівник центру.
 *
 * Методи:
 * - main(String[] args): запускає додаток Spring Boot.
 * - run(String... args): виводить меню для користувача і виконує обрану команду.
 * - addShiftsFromCsv(): додає записи про участь у змінах з CSV-файлу до бази даних.
 * - viewAllShifts(): виводить усі записи про участь у змінах з бази даних.
 * - dropAllShifts(): видаляє всі записи про участь у змінах з бази даних.
 */
@SpringBootApplication
public class VolunteerApplication implements CommandLineRunner {

    @Autowired
    private VolunteerShiftRepository volunteerShiftRepository;

    public static void main(String[] args) {
        SpringApplication.run(VolunteerApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("1. Додати участь волонтерів у змінах з CSV-файлу");
            System.out.println("2. Подивитись участь волонтерів у змінах");
            System.out.println("3. Видалити участь волонтерів у змінах");
            System.out.println("4. Вихід");
            System.out.print("Введіть номер команди (1-4): ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addShiftsFromCsv();
                    break;
                case 2:
                    viewAllShifts();
                    break;
                case 3:
                    dropAllShifts();
                    break;
                case 4:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Номер команди некоректний. Спробуй ще.");
            }
        }
    }

    private void addShiftsFromCsv() {
        try (CSVReader reader = new CSVReader(new InputStreamReader(
                getClass().getClassLoader().getResourceAsStream("volunteer.csv"),
                StandardCharsets.UTF_8))) {
            List<String[]> records = reader.readAll();

            records.remove(0); // Видалити перший рядок з назвами стовпців

            List<VolunteerShift> shiftList = new ArrayList<>();
            for (String[] record : records) {
                VolunteerShift shift = new VolunteerShift(
                    record[0], // volunteerFirstName
                    record[1], // volunteerLastName
                    record[2], // coordinatorFirstName
                    record[3], // coordinatorLastName
                    record[4], // centerHeadLastName
                    record[5], // projectName
                    record[6], // projectLocation
                    record[7], // shiftDate
                    record[8], // startTime
                    record[9], // endTime
                    record[10], // hoursWorked
                    record[11]  // participationStatus
                );

                shiftList.add(shift);
            }

            volunteerShiftRepository.saveAll(shiftList);
            System.out.println(shiftList.size() + " документів про участь у змінах завантажено з CSV.");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Не вдалось завантажити записи про участь у змінах з CSV.");
        }
    }

    private void viewAllShifts() {
        List<VolunteerShift> shifts = volunteerShiftRepository.findAll();
        if (shifts.isEmpty()) {
            System.out.println("Документи про участь у змінах не знайдено.");
        } else {
            System.out.println("Знайдено " + shifts.size() + " документів про участь у змінах:");
            shifts.forEach(System.out::println);
        }
    }

    private void dropAllShifts() {
        volunteerShiftRepository.deleteAll();
        System.out.println("Записи про участь у змінах видалено.");
    }
}
