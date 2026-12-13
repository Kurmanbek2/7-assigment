import java.io.*;
import java.util.*;

public class task15 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        StringTokenizer st = new StringTokenizer(br.readLine());
        long[] x = new long[n];
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) {
            x[i] = Long.parseLong(st.nextToken());
            idx[i] = i;
        }
        Arrays.sort(idx, (p, q) -> Long.compare(x[p], x[q]));
        long best = Long.MAX_VALUE;
        int a = 0, b = 0;
        for (int i = 0; i + 1 < n; i++) {
            long d = x[idx[i + 1]] - x[idx[i]];
            if (d < best) {
                best = d;
                a = idx[i];
                b = idx[i + 1];
            }
        }
        System.out.println(best);
        System.out.println((Math.min(a, b) + 1) + " " + (Math.max(a, b) + 1));
    }
}