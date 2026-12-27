import java.util.*;
import java.io.*;

public class Main {
    static int N;
    static int[][] grid;
    static long[][] dp;
    static long INF = Long.MAX_VALUE / 4;

    public static void main(String[] args) throws IOException {
        FastReader fr = new FastReader();

        N = fr.nextInt();
        grid = new int[N][N];
        dp = new long[N][1 << N];

        for(int i=0; i<N; i++)
            for(int j=0; j<N; j++)
                grid[i][j] = fr.nextInt();

        for(int i=0; i<N; i++)
            Arrays.fill(dp[i], -1);

        long answer = dfs(0, 1);

        System.out.println(answer == INF ? -1 : answer);
    }

    static long dfs(int curr, int mask) {
        if(mask == (1 << N) - 1) {
            if(N == 1)
                return 0;
            if(grid[curr][0] == 0)
                return INF;

            return grid[curr][0];
        }

        if(dp[curr][mask] != -1)
            return dp[curr][mask];

        dp[curr][mask] = INF;

        for(int i=0; i<N; i++) {
            if((mask & (1 << i)) != 0)
                continue;
            if(grid[curr][i] == 0)
                continue;

            long next = dfs(i, mask | (1 << i));

            if(next == INF)
                continue;

            dp[curr][mask] = Math.min(
                dp[curr][mask],
                grid[curr][i] + next
            );
        }

        return dp[curr][mask];
    }

    static class FastReader {
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );
        StringTokenizer st;

        String next() throws IOException {
            while(st == null || !st.hasMoreTokens())
                st = new StringTokenizer(br.readLine());

            return st.nextToken();
        }

        int nextInt() throws IOException {
            return Integer.parseInt(next());
        }
    }
}