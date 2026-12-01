import java.util.*;
import java.io.*;

public class Main {
    static int N, M, G, R;
    static int[][] garden;
    static ArrayList<int[]> cultureMedium = new ArrayList<>();
    static int[] placed;
    static int answer = 0;
    static int[] dr = {1, 0, -1, 0};
    static int[] dc = {0, 1, 0, -1};

    public static void main(String[] args) throws IOException {
        FastReader fr = new FastReader();

        N = fr.nextInt();
        M = fr.nextInt();
        G = fr.nextInt();
        R = fr.nextInt();

        garden = new int[N][M];
        for(int i=0; i<N; i++) {
            for(int j=0; j<M; j++) {
                garden[i][j] = fr.nextInt();
                if(garden[i][j] == 2)
                    cultureMedium.add(new int[]{i,j});
            }
        }
        placed = new int[cultureMedium.size()];

        dfs(0, G, R);
        System.out.println(answer);
    }

    static void dfs(int idx, int greenCnt, int redCnt) {
        if(greenCnt==0 && redCnt==0) {
            answer = Math.max(answer, bfs());
            return;
        }

        if(cultureMedium.size() - idx < greenCnt+redCnt)
            return;
        
        // 현재칸 초록 뿌리기
        if(greenCnt > 0) {
            placed[idx] = 1;
            dfs(idx+1, greenCnt-1, redCnt);
            placed[idx] = 0;
        }

        // 현재칸 빨강 뿌리기
        if(redCnt > 0) {
            placed[idx] = 2;
            dfs(idx+1, greenCnt, redCnt-1);
            placed[idx] = 0;
        }

        // 현재칸 아무것도 안하기
        dfs(idx+1, greenCnt, redCnt);
    }

    static int bfs() {
        int[][] visited = new int[N][M];
        // 요거 떠올리는 것 매우 어려웠음
        int[][] time = new int[N][M];
        ArrayDeque<int[]> q = new ArrayDeque<>();
        int flowerCnt = 0;

        for(int i=0; i<cultureMedium.size(); i++) {
            if(placed[i]==0)
                continue;

            int[] pos = cultureMedium.get(i);
            visited[pos[0]][pos[1]] = placed[i];
            time[pos[0]][pos[1]] = 0;
            q.offer(new int[]{pos[0], pos[1]});
        }

        while(!q.isEmpty()) {
            int[] curr = q.poll();
            int r = curr[0];
            int c = curr[1];
            int nt = time[r][c] + 1;

            if(visited[r][c] == 3)
                continue;

            for(int i=0; i<4; i++) {
                int nr = r + dr[i];
                int nc = c + dc[i];

                if(nr<0 || nr>=N || nc<0 || nc>=M)
                    continue;
                if(garden[nr][nc]==0)
                    continue;
                if(visited[nr][nc]==3)
                    continue;

                if(visited[nr][nc] == 0) {
                  visited[nr][nc] = visited[r][c];
                  time[nr][nc] = nt;
                  q.offer(new int[]{nr, nc});
                }
                else if(visited[nr][nc] != visited[r][c] && time[nr][nc]==nt) {
                  visited[nr][nc] = 3;
                  flowerCnt++;
                }
            }
        }

        return flowerCnt;
    }

    
    static class FastReader {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        public int nextInt() throws IOException {
            while(st==null || !st.hasMoreTokens()) {
                st = new StringTokenizer(br.readLine());
            }
            return Integer.parseInt(st.nextToken());
        }
    }
}