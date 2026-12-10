import java.util.*;
import java.io.*;

class Route {
  int r, c; // 현재 위치
  int isBroken; // 벽 부쉈나?

  Route(int r, int c, int isBroken) {
    this.r = r;
    this.c = c;
    this.isBroken = isBroken;
  }

  @Override
  public String toString() {
    return "[" + r + ", " + c + ", " + isBroken + "]";
  }
}

public class Main {
  private static final int WALL = 1; // 벽
  private static final int[] dr = {-1, 0, 1, 0};
  private static final int[] dc = {0, -1, 0, 1};

  private static int N; // 행
  private static int M; // 열
  private static int[][] map; // 맵
  private static int[][] visited; // 방문 배열
  private static int answer;
  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());
    N = Integer.parseInt(st.nextToken());
    M = Integer.parseInt(st.nextToken());
    map = new int[N][M];
    for(int n=0; n<N; n++) {
      String[] row = br.readLine().split("");
      for(int m=0; m<M; m++) {
        map[n][m] = Integer.parseInt(row[m]);
      }
    }

    visited = new int[N*M][2];
    for(int i=0; i<N*M; i++) Arrays.fill(visited[i], Integer.MAX_VALUE);
    answer = Integer.MAX_VALUE;
    bfs();
    System.out.println(answer == Integer.MAX_VALUE ? -1 : answer);

  }

  private static void bfs() {
    ArrayDeque<Route> routes = new ArrayDeque<>();
    routes.offer(new Route(0, 0, 0));
    visited[changePos(0, 0)][0] = 1;

    while(!routes.isEmpty()) {
      Route route = routes.poll();
      int pos = changePos(route.r, route.c);
      // System.out.println(route + " " + visited[pos][route.isBroken]);
      if(route.r == N-1 && route.c == M-1) {
        answer = Math.min(answer, visited[pos][route.isBroken]);
        continue;
      }

      for(int d=0; d<4; d++) {
        int nr = route.r + dr[d];
        int nc = route.c + dc[d];
        if(nr < 0 || nc < 0 || nr >= N || nc >= M) continue;
        if(map[nr][nc] == WALL && route.isBroken == 1) continue; // 다음이 벽인데 이미 부순경우
        if(map[nr][nc] == WALL) { // 다음이 벽인 경우
          if(visited[changePos(nr, nc)][1] <= visited[pos][0]+1) continue; // 이전이 더 작은 경우
          routes.offer(new Route(nr, nc, 1));
          visited[changePos(nr, nc)][1] = visited[pos][0] + 1;
        } else {
          if(visited[changePos(nr, nc)][route.isBroken] <= visited[pos][route.isBroken]+1) continue; // 이전이 더 작은 경우
          routes.offer(new Route(nr, nc, route.isBroken));
          visited[changePos(nr, nc)][route.isBroken] = visited[pos][route.isBroken]+1;
        }
      }
    }
  }

  private static int changePos(int r, int c) {
    return r * M + c;
  }
}