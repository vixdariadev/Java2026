import java.util.Scanner;

public class Task4817 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (scanner.hasNextLong()) {
            long n = scanner.nextLong();
            long m = scanner.nextLong();
            long perimeter = 2 * (n + m);
            long area = n * m;
            System.out.println(perimeter + " " + area);
        }
    }
}
