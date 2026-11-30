import java.util.*;
import java.io.*;

public class Main {

  static class State {
    int r, c, hp, minchoMask;
    State(int r, int c, int hp, int minchoMask) {
      this.r = r;
      this.c = c;
      this.hp = hp;
      this.minchoMask = minchoMask;
    }
  }

  static int[] dr = { -1, 1, 0, 0 };
  static int[] dc = { 0, 0, -1, 1 };

  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());

    int n = Integer.parseInt(st.nextToken());
    int initHp = Integer.parseInt(st.nextToken());
    int mincho = Integer.parseInt(st.nextToken());

    int homeR = 0;
    int homeC = 0;
    boolean[][] isMinChoMilk = new boolean[n][n];
    Map<Integer, Integer> minchoMap = new HashMap<>();
    for (int i = 0; i < n; i++) {
      st = new StringTokenizer(br.readLine());
      for (int j = 0; j < n; j++) {
        int info = Integer.parseInt(st.nextToken());
        if (info == 1) {
          homeR = i;
          homeC = j;
        }
        if (info == 2) {
          minchoMap.put(i * n + j, minchoMap.size());
        }
        isMinChoMilk[i][j] = (info == 2) ? true : false;
      }
    }

    int maxMincho = 0;
    boolean[][][] visited = new boolean[n][n][(1 << (minchoMap.size() + 1)) - 1];
    ArrayDeque<State> dq = new ArrayDeque<>();
    dq.offerLast(new State(homeR, homeC, initHp, 0));
    while (!dq.isEmpty()) {
      State curr = dq.pollFirst();

      for (int d = 0; d < 4; d++) {
        int nr = curr.r + dr[d];
        int nc = curr.c + dc[d];
        if (nr < 0 || nr >= n || nc < 0 || nc >= n) continue;
        
        int nextHp = curr.hp - 1;
        int nextMinchoMask = curr.minchoMask;
        if (isMinChoMilk[nr][nc]) {
          int minchoId = minchoMap.get(nr * n + nc);
          if ((nextMinchoMask & (1 << minchoId)) != 0) continue; // 이미 마신 민초
          nextHp += mincho;
          nextMinchoMask |= (1 << minchoId);
        }

        if (nextHp == 0) continue; // 체력 소진
        if (visited[nr][nc][nextMinchoMask]) continue;
        visited[nr][nc][nextMinchoMask] = true;

        if (Math.abs(homeR - nr) + Math.abs(homeC - nc) <= nextHp) {
          maxMincho = Math.max(maxMincho, Integer.bitCount(nextMinchoMask));
        }

        dq.offerLast(new State(nr, nc, nextHp, nextMinchoMask));
      }
    }

    System.out.println(maxMincho);
  }
}