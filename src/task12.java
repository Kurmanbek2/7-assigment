import java.util.*;

public class task12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Integer> odd = new ArrayList<>(), even = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            if (x % 2 != 0) odd.add(x); else even.add(x);
        }
        Collections.sort(odd);
        even.sort(Collections.reverseOrder());
        odd.addAll(even);
        StringBuilder sb = new StringBuilder();
        for (int x : odd) sb.append(x).append(" ");
        System.out.println(sb.toString().trim());
    }
}