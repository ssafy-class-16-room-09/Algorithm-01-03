import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        FastReader fr = new FastReader();

        int N = fr.nextInt();
        int M = fr.nextInt();
        long K = fr.nextLong();

        if(M<=1) {
            System.out.println("YES");
            return;
        }

        int[] cost = new int[N+1];
        for(int i=1; i<=N; i++) {
            cost[i] = fr.nextInt();
        }

        boolean[] blocked = new boolean[N + 1];
        int start = 1;

        for(int i=0; i<M; i++) {
            int a = fr.nextInt();
            int b = fr.nextInt();

            int left = Math.min(a, b);
            int right = Math.max(a, b);

            int edge = (left == 1 && right == N) ? N : left;
            blocked[edge] = true;

            start = edge % N + 1;
        }

        long required = 0;
        int minCost = Integer.MAX_VALUE;
        int curr = start;

        for(int i=0; i<N; i++) {
            minCost = Math.min(minCost, cost[curr]);

            if(blocked[curr]) {
                required += minCost;
                minCost = Integer.MAX_VALUE;
            }

            curr = curr % N + 1;
        }

        System.out.println(required <= K ? "YES" : "NO");
    }

    static class FastReader {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        String next() throws IOException {
            while(st == null || !st.hasMoreTokens()) {
                st = new StringTokenizer(br.readLine());
            }
            return st.nextToken();
        }

        int nextInt() throws IOException {
            return Integer.parseInt(next());
        }

        long nextLong() throws IOException {
            return Long.parseLong(next());
        }
    }
}