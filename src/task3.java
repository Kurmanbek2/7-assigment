import java.util.*;

public class task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt();
        List<Integer> a = new ArrayList<>(), b = new ArrayList<>();
        for (int i = 0; i < n; i++) a.add(sc.nextInt());
        for (int i = 0; i < m; i++) b.add(sc.nextInt());
        a.addAll(b);
        StringBuilder sb = new StringBuilder();
        for (int x : a) sb.append(x).append(" ");
        System.out.println(sb.toString().trim());
    }
}