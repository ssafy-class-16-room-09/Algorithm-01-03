import java.util.*;
import java.io.*;

public class Main {
    private static int N, M;
    private static int[][] map;
    private static List<Integer> cliff; // 절벽 위치
    private static int[] dr = {-1, 0, 1, 0};
    private static int[] dc = {0, -1, 0, 1};
    private static int answer = Integer.MAX_VALUE;

    public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      StringTokenizer st = new StringTokenizer(br.readLine());
      N = Integer.parseInt(st.nextToken());
      M = Integer.parseInt(st.nextToken());

      map = new int[N][N];
      cliff = new ArrayList<>();
      for(int r=0; r<N; r++) {
        st = new StringTokenizer(br.readLine());
        for(int c=0; c<N; c++) {
          int item = Integer.parseInt(st.nextToken());
          if(item == 0) cliff.add(r*N+c); // 절벽 위치 저장
          map[r][c] = item;
        }
      }

      for(int pos : cliff) {
        int r = pos / N;
        int c = pos % N;
        boolean[] direction = new boolean[2];
        // 교차하는 곳에는 오작교 둘 수 없음
        for(int d=0; d<4; d++) {
          int nr = r + dr[d];
          int nc = c + dc[d];
          if(nr < 0 || nr >= N || nc < 0 || nc >= N) continue;
          if(map[nr][nc] == 0) direction[d%2] = true;
        }
        if(direction[0] && direction[1]) continue;

        map[r][c] = M;
        bfs();
        map[r][c] = 0;
      }

      System.out.println(answer);
    }

    private static void bfs() {
      ArrayDeque<int[]> deque = new ArrayDeque<>();
      int[][] visited = new int[N][N];
      for(int i=0; i<N; i++) Arrays.fill(visited[i], Integer.MAX_VALUE);
      deque.offer(new int[]{0, 0, 0}); // (0, 0, 0초)
      visited[0][0] = 0;
      while(!deque.isEmpty()) {
        int[] current = deque.poll();
        int time = current[2];
        if(current[0] == N-1 && current[1] == N-1) { // 직녀에게 도착
          answer = Math.min(answer, visited[N-1][N-1]);
          continue;
        }
        for(int d=0; d<4; d++) {
          int nr = current[0] + dr[d];
          int nc = current[1] + dc[d];
          if(nr < 0 || nr >= N || nc < 0 || nc >= N || map[nr][nc] == 0) continue;
          if(map[nr][nc] == 1) {
            if(visited[nr][nc] > time+1) {
              deque.offer(new int[]{nr, nc, time+1}); // 땅
              visited[nr][nc] = time+1;
            }
          } else if(map[current[0]][current[1]] == 1) { // 현재 위치가 땅인 경우
            int nextTime = ((time/map[nr][nc])+1) * map[nr][nc];
            if(visited[nr][nc] > nextTime) {
              deque.offer(new int[]{nr, nc, nextTime});
              visited[nr][nc] = nextTime;
            }
          }
        }
      }
    }
}