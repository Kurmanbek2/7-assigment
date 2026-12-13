import java.util.*;

public class task7{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Set<Integer> set = new LinkedHashSet<>();
        for (int i = 0; i < n; i++) set.add(sc.nextInt());
        StringBuilder sb = new StringBuilder();
        for (int x : set) sb.append(x).append(" ");
        System.out.println(sb.toString().trim());
    }
}