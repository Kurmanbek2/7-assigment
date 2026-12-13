import java.io.*;
import java.util.*;

public class task11 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        List<Integer> list = new ArrayList<>();
        while (st.hasMoreTokens()) list.add(Integer.parseInt(st.nextToken()));
        Collections.sort(list);
        StringBuilder sb = new StringBuilder();
        for (int x : list) sb.append(x).append(" ");
        System.out.println(sb.toString().trim());
    }
}