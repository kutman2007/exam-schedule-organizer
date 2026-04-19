import java.io.*;
import java.util.*;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static ExamManager manager = new ExamManager();

    public static void main(String[] args) {
        System.out.println("=== СИСТЕМА УПРАВЛЕНИЯ ЭКЗАМЕНАМИ ===\n");

        while (true) {
            showMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addExam();
                    break;
                case "2":
                    manager.showAllExams();
                    break;
                case "3":
                    findExam();
                    break;
                case "4":
                    updateExam();
                    break;
                case "5":
                    deleteExam();
                    break;
                case "6":
                    searchByCourse();
                    break;
                case "7":
                    exportToCSV();
                    break;
                case "8":
                    importFromCSV();
                    break;
                case "9":
                    showStats();
                    break;
                case "0":
                    System.out.println("До свидания!");
                    return;
                default:
                    System.out.println("Неверный выбор! Попробуйте снова.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("========== MAIN MENU ==========");
        System.out.println("1. Добавить экзамен");
        System.out.println("2. Показать все экзамены");
        System.out.println("3. Найти экзамен по ID");
        System.out.println("4. Обновить экзамен");
        System.out.println("5. Удалить экзамен");
        System.out.println("6. Поиск по курсу");
        System.out.println("7. Экспорт в CSV");
        System.out.println("8. Импорт из CSV");
        System.out.println("9. Статистика");
        System.out.println("0. Выход");
        System.out.print("Ваш выбор: ");
    }

    // Добавление экзамена

    private static void addExam() {
        System.out.println("--- ДОБАВЛЕНИЕ ЭКЗАМЕНА ---");
        // if (id.isEmpty()) {
        //     System.out.println("ID cannot be empty!");
        //     return;
        // }

        System.out.print("Введите ID: ");
        String id = scanner.nextLine();

        if (manager.findById(id) != null) {
            System.out.println("ID уже существует!");
            return;
        }

        System.out.print("Название курса: ");
        String course = scanner.nextLine();
        if (course.isEmpty()) {
            System.out.println("Название не может быть пустым!");
            return;
        }

        System.out.print("Дата и время (ГГГГ-ММ-ДД ЧЧ:ММ): ");
        String dateTime = scanner.nextLine();

        System.out.print("Место проведения: ");
        String location = scanner.nextLine();

        System.out.print("Длительность (минуты): ");
        int duration;
        try {
            duration = Integer.parseInt(scanner.nextLine());
            if (duration <= 0)
                throw new Exception();
        } catch (Exception e) {
            System.out.println("Некорректная длительность!");
            return;
        }

        System.out.print("Тип (1-Midterm, 2-FinalExam): ");
        String type = scanner.nextLine();

        Exam exam;
        if (type.equals("2")) {
            System.out.print("Требуется проктор? (да/нет): ");
            boolean proctor = scanner.nextLine().equalsIgnoreCase("да");
            exam = new FinalExam(id, course, dateTime, location, duration, proctor);
        } else {
            exam = new Exam(id, course, dateTime, location, duration);
        }

        manager.addExam(exam);
    }

    // Поиск по ID
    private static void findExam() {
        System.out.print("\nВведите ID экзамена: ");
        String id = scanner.nextLine();
        Exam exam = manager.findById(id);
        if (exam != null) {
            System.out.println("Найден: " + exam.getInfo());
        } else {
            System.out.println("Экзамен не найден!");
        }
    }

    // Обновление
    private static void updateExam() {
        System.out.print("Введите ID экзамена: ");
        String id = scanner.nextLine();

        Exam exam = manager.findById(id);
        if (exam == null) {
            System.out.println("Экзамен не найден!");
            return;
        }

        System.out.println("Текущая информация: " + exam.getInfo());
        System.out.println("(оставьте поле пустым, чтобы не менять)");

        System.out.print("Новое название курса: ");
        String course = scanner.nextLine();

        System.out.print("Новая дата/время: ");
        String dateTime = scanner.nextLine();

        System.out.print("Новое место: ");
        String location = scanner.nextLine();

        System.out.print("Новая длительность: ");
        String durStr = scanner.nextLine();
        Integer duration = null;
        if (!durStr.isEmpty()) {
            try {
                duration = Integer.parseInt(durStr);
            } catch (NumberFormatException e) {
            }
        }

        manager.updateExam(id, course.isEmpty() ? null : course,
                dateTime.isEmpty() ? null : dateTime,
                location.isEmpty() ? null : location, duration);
    }

    // Удаление
    private static void deleteExam() {
        System.out.print("\nВведите ID экзамена: ");
        String id = scanner.nextLine();
        manager.deleteExam(id);
    }

    // Поиск по курсу
    private static void searchByCourse() {
        System.out.print("\nВведите название курса: ");
        String course = scanner.nextLine();
        manager.searchByCourse(course);
    }

    // Экспорт в CSV
    private static void exportToCSV() {
        System.out.print("\nИмя файла для экспорта (например, exams.csv): ");
        String filename = scanner.nextLine();
        if (!filename.endsWith(".csv"))
            filename += ".csv";

        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("ID,Курс,Дата/время,Место,Длительность,Тип");

            for (Exam exam : manager.getAllExams()) {
                String type = "Обычный";
                if (exam instanceof FinalExam)
                    type = "Финальный";

                writer.printf("%s,%s,%s,%s,%d,%s%n",
                        exam.getId(), exam.getCourseName(), exam.getDateTime(),
                        exam.getLocation(), exam.getDuration(), type);
            }
            System.out.println("Экспорт завершен! Файл: " + filename);
        } catch (IOException e) {
            System.out.println("Ошибка при экспорте: " + e.getMessage());
        }
    }

    // Импорт из CSV
    private static void importFromCSV() {
        System.out.print("\nИмя CSV файла для импорта: ");
        String filename = scanner.nextLine();
        if (!filename.endsWith(".csv"))
            filename += ".csv";

        ArrayList<Exam> imported = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line = reader.readLine(); // пропускаем заголовок

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 5) {
                    Exam exam = new Exam(parts[0], parts[1], parts[2], parts[3],
                            Integer.parseInt(parts[4]));
                    imported.add(exam);
                }
            }
            manager.importFromList(imported);
        } catch (IOException e) {
            System.out.println("Ошибка при импорте: " + e.getMessage());
        }
    }

    // Статистика
    private static void showStats() {
        int total = manager.getAllExams().size();
        int finalCount = 0;

        for (Exam exam : manager.getAllExams()) {
            if (exam instanceof FinalExam)
                finalCount++;
        }

        System.out.println("\n========== СТАТИСТИКА ==========");
        System.out.println("Всего экзаменов: " + total);
        System.out.println("Финальных экзаменов: " + finalCount);
        System.out.println("Обычных экзаменов: " + (total - finalCount));
        System.out.println("================================\n");
    }
}

// javac Main.java
// java Main
// javac Main.java
// java Main