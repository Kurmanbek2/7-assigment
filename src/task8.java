import java.util.*;

public class task8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] b = new int[n];
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            b[i] = sc.nextInt();
            min = Math.min(min, b[i]);
        }
        int m = min / 2; // min нового массива = 2 * min исходного
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) sb.append(b[i] - m).append(i < n - 1 ? " " : "");
        System.out.println(sb);
    }
}