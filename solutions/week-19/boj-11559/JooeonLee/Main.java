import java.util.*;
import java.io.*;

public class Main {
    static int N = 12, M = 6;
    static char[][] grid = new char[N][M];
    static boolean[][] visited;
    static int[] dr = {0, 1, 0, -1};
    static int[] dc = {1, 0, -1, 0};

    public static void main(String[] args) {
        FastReader fr = new FastReader();

        for(int i=0; i<N; i++)
            grid[i] = fr.next().toCharArray();

        int answer = 0;

        while(true) {
            visited = new boolean[N][M];
            boolean isRemoved = false;

            for(int i=0; i<N; i++) {
                for(int j=0; j<M; j++) {
                    if(grid[i][j] == '.' || visited[i][j])
                        continue;

                    if(bfs(i, j))
                        isRemoved = true;
                }
            }

            if(!isRemoved)
                break;

            answer++;
            gravity();
        }

        System.out.println(answer);
    }

    static boolean bfs(int r, int c) {
        ArrayDeque<int[]> q = new ArrayDeque<>();
        ArrayList<int[]> cc = new ArrayList<>();

        char color = grid[r][c];

        q.offer(new int[]{r, c});
        visited[r][c] = true;

        while(!q.isEmpty()) {
            int[] curr = q.poll();
            cc.add(curr);

            for(int d=0; d<4; d++) {
                int nr = curr[0] + dr[d];
                int nc = curr[1] + dc[d];

                if(nr<0 || nr>=N || nc<0 || nc>=M)
                    continue;
                if(visited[nr][nc])
                    continue;
                if(grid[nr][nc] != color)
                    continue;

                visited[nr][nc] = true;
                q.offer(new int[]{nr, nc});
            }
        }

        if(cc.size() < 4)
            return false;

        for(int[] curr : cc)
            grid[curr[0]][curr[1]] = '.';

        return true;
    }

    static void gravity() {
        for(int c=0; c<M; c++) {
            int idx = N-1;

            for(int r=N-1; r>=0; r--) {
                if(grid[r][c] == '.')
                    continue;

                grid[idx--][c] = grid[r][c];
            }

            while(idx>=0)
                grid[idx--][c] = '.';
        }
    }

    static class FastReader {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        String next() {
            while(st == null || !st.hasMoreTokens()) {
                try {
                    st = new StringTokenizer(br.readLine());
                } catch(IOException e) {
                    throw new RuntimeException(e);
                }
            }
            return st.nextToken();
        }

        int nextInt() {
            return Integer.parseInt(next());
        }
    }
}