package scheduletask5var;

public class Main {
    public static void main(String[] args) {
        Schedule schedule = new Schedule();

        // 1. Додаємо заняття
        schedule.addClass(new Class("CS101", "Програмування на Java", "Понеділок, 09:00"));
        schedule.addClass(new Class("MATH202", "Вища математика", "Вівторок, 10:45"));
        schedule.addClass(new Class("DB303", "Бази даних", "Середа, 12:30"));

        // 2. Виводимо весь розклад
        schedule.printAllClasses();

        // 3. Пошук заняття за кодом
        String searchCode = "MATH202";
        System.out.println("Пошук заняття за кодом " + searchCode + ":");
        Class found = schedule.findClass(searchCode);
        if (found != null) {
            System.out.println("Знайдено -> " + found + "\n");
        } else {
            System.out.println("Заняття не знайдено.\n");
        }

        // 4. Видалення заняття за кодом
        schedule.removeClass("CS101");

        // 5. Виводимо оновлений розклад
        schedule.printAllClasses();
    }
}
