import java.util.*;

public class task10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<String> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String w = sc.next();
            if (w.length() >= 4) list.add(w);
        }
        Collections.sort(list);
        System.out.println(String.join(" ", list));
    }
}