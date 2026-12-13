import java.util.*;

public class task9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> list = new ArrayList<>();
        while (sc.hasNextInt()) {
            int x = sc.nextInt();
            if (x == 0) break;
            if (x > 0) list.add(x);
        }
        Collections.reverse(list);
        StringBuilder sb = new StringBuilder();
        for (int x : list) sb.append(x).append(" ");
        System.out.println(sb.toString().trim());
    }
}