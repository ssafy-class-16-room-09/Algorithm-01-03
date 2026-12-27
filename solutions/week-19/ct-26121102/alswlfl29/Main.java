import java.io.*;
import java.util.*;

public class Main {
    private static int N;
    private static int[][] village;
    private static int[][] dp;
    private static int INF = 18 * 10000 + 1;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine()); // 지점 수
        StringTokenizer st;

        village = new int[N][N];
        for(int i=0; i<N; i++) {
            st = new StringTokenizer(br.readLine());
            for(int j=0; j<N; j++) {
                village[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        dp = new int[N][1<<N]; // dp 생성(지점 수, 방문 여부)
        for(int i=0; i<N; i++) Arrays.fill(dp[i], -1); // 초기화

        System.out.println(TSP(0, 1)); // 1번 지점부터 시작
    }

    private static int TSP(int current, int visited) {
        if(visited == (1<<N)-1) { // 모든 지점 방문한 경우, 현재 위치에서 출발지점으로 돌아가기
            return village[current][0] == 0 ? INF : village[current][0];
        }

        // 이미 계산된 값 있는 경우 재사용
        if(dp[current][visited] != -1) return dp[current][visited];

        dp[current][visited] = INF;
        for(int next=0; next<N; next++) {
            // 이미 방문했거나 갈 수 없는 경로인 경우
            if(((visited & (1<<next)) != 0)
            || village[current][next] == 0) continue;

            int cost = village[current][next] + TSP(next, visited | (1<<next));
            dp[current][visited] = Math.min(dp[current][visited], cost);
        }
        return dp[current][visited];
    }
}