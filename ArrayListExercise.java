import java.util.ArrayList;
import java.util.Collections;

public class ArrayListExercise {
    public static void main(String[] args) {
        // 1. Створення нового списку масиву (ArrayList), додавання кількох кольорів і виведення колекції
        ArrayList<String> colors = new ArrayList<>();
        colors.add("Red");
        colors.add("Green");
        colors.add("Blue");
        colors.add("Yellow");
        System.out.println("1. Початковий список кольорів: " + colors);

        // 2. Ітерація по всіх елементах списку масиву
        System.out.println("2. Ітерація по елементах:");
        for (String color : colors) {
            System.out.println("   - " + color);
        }

        // 3. Вставка елемента у список масиву на першу позицію (індекс 0)
        colors.add(0, "Black");
        System.out.println("3. Після вставки на першу позицію: " + colors);

        // 4. Отримання елемента (за заданим індексом) зі списку масиву
        String secondElement = colors.get(1);
        System.out.println("4. Елемент за індексом 1: " + secondElement);

        // 5. Оновлення конкретного елемента списку заданим елементом
        colors.set(2, "Purple");
        System.out.println("5. Після оновлення елемента за індексом 2: " + colors);

        // 6. Видалення третього елемента зі списку масиву (індекс 2)
        colors.remove(2);
        System.out.println("6. Після видалення третього елемента: " + colors);

        // 7. Пошук елемента у списку масиву
        String searchColor = "Blue";
        boolean found = colors.contains(searchColor);
        System.out.println("7. Чи є у списку '" + searchColor + "': " + found);

        // 8. Сортування заданого списку масиву
        Collections.sort(colors);
        System.out.println("8. Відсортований список: " + colors);

        // 9. Копіювання одного списку масиву в інший
        ArrayList<String> copiedColors = new ArrayList<>(colors);
        System.out.println("9. Скопійований список: " + copiedColors);

        // 10. Реверсування елементів у списку масиву (метод reverse() класу Collections)
        Collections.reverse(colors);
        System.out.println("10. Реверсований список: " + colors);

        // 11. Порівняння двох списків масиву (метод equals)
        boolean areEqual = colors.equals(copiedColors);
        System.out.println("11. Чи рівні списки colors та copiedColors: " + areEqual);

        // 12. Очищення списку масиву
        copiedColors.clear();
        System.out.println("12. Список copiedColors після очищення: " + copiedColors);

        // 13. Перевірка, чи список масиву є порожнім (метод isEmpty)
        System.out.println("13. Чи порожній copiedColors: " + copiedColors.isEmpty());
        System.out.println("    Чи порожній colors: " + colors.isEmpty());

        // 14. Збільшення розміру (місткості) списку масиву
        colors.ensureCapacity(20);
        System.out.println("14. Місткість списку colors збільшено до 20 (ensureCapacity).");

        // 15. Обрізання місткості списку масиву до поточного розміру (метод trimToSize)
        colors.trimToSize();
        System.out.println("15. Місткість списку обрізано до поточного розміру (" + colors.size() + ").");
    }
}
