package scheduletask5var;

import java.util.HashMap;
import java.util.Map;

public class Schedule {
    private Map<String, Class> classes = new HashMap<>();

    // Додавання заняття
    public void addClass(Class lesson) {
        classes.put(lesson.getClassCode(), lesson);
        System.out.println("Додано заняття: " + lesson.getSubjectName() + " (" + lesson.getClassCode() + ")");
    }

    // Видалення заняття за кодом
    public void removeClass(String classCode) {
        Class removed = classes.remove(classCode);
        if (removed != null) {
            System.out.println("Видалено заняття з кодом: " + classCode);
        } else {
            System.out.println("Заняття з кодом " + classCode + " не знайдено.");
        }
    }

    // Пошук заняття за кодом
    public Class findClass(String classCode) {
        return classes.get(classCode);
    }

    // Виведення всіх занять
    public void printAllClasses() {
        System.out.println("\n--- Поточний розклад занять ---");
        if (classes.isEmpty()) {
            System.out.println("Розклад порожній.");
            return;
        }
        for (Class lesson : classes.values()) {
            System.out.println(lesson);
        }
        System.out.println("-------------------------------\n");
    }
}
