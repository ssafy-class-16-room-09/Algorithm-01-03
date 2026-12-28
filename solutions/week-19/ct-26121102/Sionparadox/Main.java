import java.io.*;
import java.util.*;

public class Main {
    static int N;
    static int[][] cost, dp;
    static final int INF = 1_000_000_000;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        N = Integer.parseInt(br.readLine());
        cost = new int[N][N];
        for(int i=0; i<N; i++){
            st = new StringTokenizer(br.readLine());
            for(int j=0; j<N; j++){
                cost[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        dp = new int[N][1<<N];
        for(int i=0; i<N; i++) Arrays.fill(dp[i], -1);
        
        System.out.println(tsp(0, 1));
        
    }

    private static int tsp(int curr, int mask){
        if(mask == (1<<N)-1) return cost[curr][0] == 0 ? INF : cost[curr][0];
        if(dp[curr][mask] != -1) return dp[curr][mask];

        dp[curr][mask] = INF;
        for (int i=0; i<N; i++){
            if((mask & (1<<i)) > 0) continue;
            if(cost[curr][i] == 0) continue;
            dp[curr][mask] = Math.min(dp[curr][mask], cost[curr][i] + tsp(i, mask|(1<<i)));
        }
        return dp[curr][mask];
    }
}

/*
dp[i][mask] : mask를 거쳐서 i번 노드에 할때 최소값

*/