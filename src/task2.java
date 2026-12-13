import java.util.*;

public class task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), cnt = 0;
        for (int i = 0; i < n; i++) {
            String w = sc.next();
            if (w.charAt(0) == 'A') cnt++;
        }
        System.out.println(cnt);
    }
}