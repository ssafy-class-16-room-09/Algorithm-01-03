import java.util.*;
import java.io.*;

public class Main {

  static class State {
    int r, c, time;
    boolean hasChance;
    State(int r, int c, int time, boolean hasChance) {
      this.r = r;
      this.c = c;
      this.time = time;
      this.hasChance = hasChance;
    }
  }

  static int[] dr = { -1, 1, 0, 0 };
  static int[] dc = { 0, 0, -1, 1 };

  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());
    int n = Integer.parseInt(st.nextToken());
    int m = Integer.parseInt(st.nextToken());

    boolean[][] isWall = new boolean[n][m];
    for (int i = 0; i < n; i++) {
      String map = br.readLine();
      for (int j = 0; j < m; j++) {
        isWall[i][j] = (map.charAt(j) - '1' == 0) ? true : false;
      }
    }

    boolean[][][] visited = new boolean[n][m][2];
    visited[0][0][0] = true;
    ArrayDeque<State> dq = new ArrayDeque<>();
    dq.offerLast(new State(0, 0, 1, true));
    int minTime = (n == 1 && m == 1) ? 1 : -1;
    while (!dq.isEmpty()) {
      if (minTime != -1) break;

      State curr = dq.pollFirst();
      for (int d = 0; d < 4; d++) {
        int nr = curr.r + dr[d];
        int nc = curr.c + dc[d];
        int nTime = curr.time + 1;
        if (nr < 0 || nr >= n || nc < 0 || nc >= m) continue;
        if (visited[nr][nc][curr.hasChance ? 0 : 1]) continue;

        if (nr == n - 1 && nc == m - 1) {
          minTime = nTime;
          break;
        }

        if (isWall[nr][nc]) {
          if (!curr.hasChance) continue;
          visited[nr][nc][1] = true;
          dq.offerLast(new State(nr, nc, nTime, false));
          continue;
        }

        visited[nr][nc][curr.hasChance ? 0 : 1] = true;
        dq.offerLast(new State(nr, nc, nTime, curr.hasChance));
      }
    }
    System.out.println(minTime);
  }
}