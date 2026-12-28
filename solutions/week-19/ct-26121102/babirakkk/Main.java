import java.util.*;
import java.io.*;

public class Main {

    static class State {
        int node, mask;

        State(int node, int mask) {
            this.node = node;
            this.mask = mask;
        }
    }

    private static int MAX_INT = 100_000_000;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        int[][] map = new int[n][n];
        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int j = 0; j < n; j++) {
                int w = Integer.parseInt(st.nextToken());
                map[i][j] = (w != 0) ? w : MAX_INT;
            }
        }

        int[][] dp = new int[1 << n][n];
        for (int i = 0; i < (1 << n); i++) {
            Arrays.fill(dp[i], MAX_INT);
        }

        ArrayDeque<State> dq = new ArrayDeque<>();
        dq.offerLast(new State(0, 0));
        dp[0][0] = 0;
        while (!dq.isEmpty()) {
            State curr = dq.pollFirst();
            int cn = curr.node;
            int cm = curr.mask;

            for (int i = 0; i < n; i++) {
                if (cn == i || map[cn][i] == MAX_INT) continue; // 현재 노드와 같거나 길이 없다면 패스
                if ((cm & (1 << i)) != 0) continue; // 이미 방문한 노드도 패스
                int nm = (cm | (1 << i));
                if (dp[nm][i] != MAX_INT) continue;
                
                for (int j = 0; j < n; j++) {
                    if (i == j) continue;
                    dp[nm][i] = Math.min(dp[nm][i], dp[cm][j] + map[j][i]);
                }
                dq.offerLast(new State(i, nm));
            }
        }

        System.out.println(dp[(1 << n) - 1][0]);
    }
}
