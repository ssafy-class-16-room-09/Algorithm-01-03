import java.util.*;
import java.io.*;

public class Main {

  static class State {
    int r, c, time, leftChance;

    State(int r, int c, int time, int leftChance) {
      this.r = r;
      this.c = c;
      this.time = time;
      this.leftChance = leftChance;
    }
  }

  static int[] dr = { -1, 1, 0, 0 };
  static int[] dc = { 0, 0, -1, 1 };

  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());
    int n = Integer.parseInt(st.nextToken());
    int m = Integer.parseInt(st.nextToken());

    int[][] map = new int[n][n];
    for (int i = 0; i < n; i++) {
      st = new StringTokenizer(br.readLine());
      for (int j = 0; j < n; j++) {
        map[i][j] = Integer.parseInt(st.nextToken());
      }
    }

    
    int[][][] visited = new int[n][n][2];
    for (int i = 0; i < n; i++) {
      for (int j = 0; j < n; j++) {
        for (int k = 0; k < 2; k++) {
          visited[i][j][k] = Integer.MAX_VALUE;
        }
      }
    }

    PriorityQueue<State> pq = new PriorityQueue<>(Comparator.comparingInt(s -> s.time));
    pq.offer(new State(0, 0, 0, 1));
    visited[0][0][1] = 0;
    while (!pq.isEmpty()) {
      State curr = pq.poll();
      int r = curr.r;
      int c = curr.c;
      int leftChance = curr.leftChance;
      int time = curr.time;
      if (visited[r][c][leftChance] < time) continue;

      for (int d = 0; d < 4; d++) {
        int nr = r + dr[d];
        int nc = c + dc[d];
        if (nr < 0 || nr >= n || nc < 0 || nc >= n) continue;
        int nLeftChance = leftChance;
        if (map[nr][nc] == 0 && --nLeftChance < 0) continue; // 절벽인데 남은 오작교 기회 없으면 진행 불가능
        if (map[r][c] != 1 && map[nr][nc] != 1) continue; // !!!!!!! 두 번 연속 건널 수 없다!!!!!!!
        
        int nTime = time;
        if (map[nr][nc] == 1) {
          nTime += 1;
        } else if (map[nr][nc] == 0) {
          nTime = getNextTime(time, m);
        } else {
          nTime = getNextTime(time, map[nr][nc]);
        } 
        if (visited[nr][nc][nLeftChance] <= nTime) continue; 
      
        visited[nr][nc][nLeftChance] = nTime;
        if (nr == n - 1 && nc == n - 1) break;
        pq.offer(new State(nr, nc, nTime, nLeftChance));
      }
    }

    System.out.println(Math.min(visited[n-1][n-1][0], visited[n-1][n-1][1]));
  }

  private static int getNextTime(int curr, int unit) {
    curr++;
    while (curr % unit != 0) {
      curr++;
    }
    return curr;
  }
}