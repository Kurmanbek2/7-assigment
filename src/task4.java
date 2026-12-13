import java.util.*;

public class task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), cnt = 0;
        double sum = 0;
        for (int i = 0; i < n; i++) {
            double x = sc.nextDouble();
            if (x < 0) { cnt++; sum += x; }
        }
        System.out.println(cnt + " " + String.format(Locale.US, "%.2f", sum));
    }
}