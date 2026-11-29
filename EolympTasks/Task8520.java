import java.util.Scanner;

public class Task8520 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextLong()) {
            long x = scanner.nextLong();
            long y;
            if (x < 5) {
                y = x * x - 3 * x + 4;
            } else {
                y = x + 7;
            }
            System.out.println(y);
        }
    }
}
