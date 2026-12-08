import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введи целые стороны a, b и c: ");
        double a = in.nextInt();
        double b = in.nextInt();
        double c = in.nextInt();

        if (a <= 0 || b <= 0 || c <= 0
                || a + b <= c || a + c <= b || b + c <= a) {
            System.out.println("Треугольник с такими сторонами невозможен.");
            return;
        }

        System.out.print("Введи символ для рисования: ");
        char s = in.next().charAt(0);

        // a — основание BC, b — сторона AC, c — сторона AB.
        double x = (a * a + c * c - b * b) / (2 * a);
        double h = Math.sqrt(c * c - x * x);

        int l = (int) Math.ceil(h);
        int f = (int) Math.floor(Math.min(0, x));

        for (int r = 0; r <= l; r++) {
            double p = (double) r / l;
            double left = x * (1 - p);
            double right = left + a * p;

            int n = (int) Math.floor(left);
            int m = (int) Math.ceil(right);
            int spaces = n - f;
            int count = Math.max(1, m - n);

            for (int j = 0; j < spaces; j++) {
                System.out.print(' ');
            }

            for (int i = 0; i < count; i++) {
                System.out.print(s);
            }

            System.out.println();
        }
    }
}
