import java.io.*;
import java.util.*;

public class Main {
    static int homeR, homeC;
    static int h, milkCount, answer;
    static int[] milkR = new int[10];
    static int[] milkC = new int[10];
    static boolean[] visited = new boolean[10];

    public static void main(String[] args) throws IOException {
        FastReader fr = new FastReader();
        int n = fr.nextInt();
        int m = fr.nextInt();
        h = fr.nextInt();

        for(int r = 0; r < n; r++) {
            for(int c = 0; c < n; c++) {
                int cell = fr.nextInt();

                if(cell == 1) {
                    homeR = r;
                    homeC = c;
                } else if(cell == 2) {
                    milkR[milkCount] = r;
                    milkC[milkCount] = c;
                    milkCount++;
                }
            }
        }

        dfs(homeR, homeC, m, 0);
        System.out.println(answer);
    }

    static void dfs(int r, int c, int hp, int count) {
        int homeDist = Math.abs(r - homeR) + Math.abs(c - homeC);

        // 현재 체력으로 귀가할 수 있을 때만 정답을 갱신
        if(homeDist <= hp) {
            answer = Math.max(answer, count);
        }

        for(int i = 0; i < milkCount; i++) {
            if(visited[i]) {
                continue;
            }

            int dist = Math.abs(r - milkR[i]) + Math.abs(c - milkC[i]);
            if(dist > hp) {
                continue;
            }

            visited[i] = true;
            dfs(milkR[i], milkC[i], hp - dist + h, count + 1);
            visited[i] = false;
        }
    }

    static class FastReader {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int nextInt() throws IOException {
            while(st == null || !st.hasMoreTokens()) {
                st = new StringTokenizer(br.readLine());
            }
            return Integer.parseInt(st.nextToken());
        }
    }
}