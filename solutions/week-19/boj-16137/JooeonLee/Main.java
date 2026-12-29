import java.io.*;
import java.util.*;

public class Main {
    static int N, M;
    static int[][] grid;
    static int INF = Integer.MAX_VALUE;
    static int[] dr = {0, 1, 0, -1};
    static int[] dc = {1, 0, -1, 0};

    public static void main(String[] args) throws IOException {
        FastReader fr = new FastReader();

        N = fr.nextInt();
        M = fr.nextInt();

        grid = new int[N][N];

        for(int i=0; i<N; i++)
            for(int j=0; j<N; j++)
                grid[i][j] = fr.nextInt();

        int answer = INF;

        for(int i=0; i<N; i++) {
            for(int j=0; j<N; j++) {
                if(grid[i][j] != 0)
                    continue;
                if(!canBuild(i, j))
                    continue;

                grid[i][j] = M;
                answer = Math.min(answer, dijkstra());
                grid[i][j] = 0;
            }
        }

        System.out.println(answer);
    }

    static boolean canBuild(int r, int c) {
        boolean vertical = false;
        boolean horizontal = false;

        for(int i=0; i<4; i++) {
            int nr = r + dr[i];
            int nc = c + dc[i];

            if(nr<0 || nr>=N || nc<0 || nc>=N)
                continue;
            if(grid[nr][nc] == 1)
                continue;

            if(dr[i] != 0)
                vertical = true;
            else
                horizontal = true;
        }

        return !(vertical && horizontal);
    }

    static int dijkstra() {
        int[][] dist = new int[N][N];

        for(int i=0; i<N; i++)
            Arrays.fill(dist[i], INF);

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[2], b[2]));

        pq.offer(new int[]{0, 0, 0});
        dist[0][0] = 0;

        while(!pq.isEmpty()) {
            int[] curr = pq.poll();
            int r = curr[0];
            int c = curr[1];
            int time = curr[2];

            if(time > dist[r][c])
                continue;

            if(r == N-1 && c == N-1)
                return time;

            for(int i=0; i<4; i++) {
                int nr = r + dr[i];
                int nc = c + dc[i];

                if(nr<0 || nr>=N || nc<0 || nc>=N)
                    continue;
                if(grid[nr][nc] == 0)
                    continue;

                if(grid[r][c] > 1 && grid[nr][nc] > 1)
                    continue;

                int nextTime = time + 1;

                if(grid[nr][nc] > 1) {
                    int period = grid[nr][nc];

                    if(nextTime % period != 0)
                        nextTime += period - nextTime % period;
                }

                if(dist[nr][nc] <= nextTime)
                    continue;

                dist[nr][nc] = nextTime;
                pq.offer(new int[]{nr, nc, nextTime});
            }
        }

        return INF;
    }

    static class FastReader {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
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