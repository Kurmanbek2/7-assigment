import java.util.*;

public class task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            sb.append(Math.max(x, 0)).append(i < n - 1 ? " " : "");
        }
        System.out.println(sb);
    }
}