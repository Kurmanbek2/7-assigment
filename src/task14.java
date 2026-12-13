import java.util.*;

public class task14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        String[] w = new String[n];
        for (int i = 0; i < n; i++) w[i] = sc.nextLine().trim();
        Arrays.sort(w);
        StringBuilder sb = new StringBuilder();
        for (String s : w) sb.append(s).append("\n");
        System.out.print(sb);
    }
}