import java.util.*;
import java.io.*;

public class Main {

  static class State {
    int r, c, keys, time;
    State(int r, int c, int keys, int time) {
      this.r = r;
      this.c = c;
      this.keys = keys; // 현재 가지고 있는 열쇠 (fedcba)
      this.time = time;
    }
  }

  private static char EXIT = '1';
  private static char WALL = '#';
  private static int[] dr = { -1, 1, 0, 0 };
  private static int[] dc = { 0, 0, -1, 1 };

  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());
    int n = Integer.parseInt(st.nextToken());
    int m = Integer.parseInt(st.nextToken());

    ArrayDeque<State> dq = new ArrayDeque<>();
    char[][] map = new char[n][m];
    boolean[][][] visited = new boolean[n][m][1 << 6]; // visited[i][j][k]: (i, j)에 열쇠를 k만큼 가진 상태로 방문 여부
    for (int i = 0; i < n; i++) {
      String mapInfo = br.readLine();
      for (int j = 0; j < m; j++) {
        map[i][j] = mapInfo.charAt(j);
        if (map[i][j] == '0') { // 출발점
          dq.offerLast(new State(i, j, 0, 0));
          visited[i][j][0] = true;
        }
      }
    }

    int minTime = -1;
    while (!dq.isEmpty()) {
        
      if (minTime != -1) break; // 이미 탈출구에 도달함 -> 더 이상 탐색할 필요 없음 (라벨 쓰고 싶지 않아서...)
      
      State curr = dq.pollFirst();

      for (int d = 0; d < 4; d++) {
        int nr = curr.r + dr[d];
        int nc = curr.c + dc[d];
        if (nr < 0 || nr >= n || nc < 0 || nc >= m) continue;
        if (visited[nr][nc][curr.keys] || map[nr][nc] == WALL) continue;
        
        visited[nr][nc][curr.keys] = true;
        if (map[nr][nc] == EXIT) { // 탈출!
          minTime = curr.time + 1;
          break;
        }

        int keyId;
        if ((keyId = getKeyId(map[nr][nc])) != -1) { // 현재 칸이 열쇠인지 확인
          int nKeys = curr.keys | (1 << keyId); // 현재 칸 열쇠 획득 체크
          visited[nr][nc][nKeys] = true; // 현재 칸에서 현재 열쇠가 없을 때와 있을 때 모두 방문 체크
          dq.offerLast(new State(nr, nc, nKeys, curr.time + 1));
          continue;
        }

        int doorId;
        if ((doorId = getDoorId(map[nr][nc])) != -1) { // 현재 칸이 문인지 확인
          if ((curr.keys & (1 << doorId)) == 0) continue; // 문에 대응하는 열쇠가 없음 -> 이동 불가능
        }
        dq.offerLast(new State(nr, nc, curr.keys, curr.time + 1));
      }
    }

    System.out.println(minTime);
  }

  private static int getDoorId(char c) { // 현재 칸이 A ~ F이면 문
    int ch = c - 'A';
    return (ch >= 0 && ch < 6) ? ch : -1;
  }

  private static int getKeyId(char c) { // 현재 칸이 a ~ f이면 열쇠
    int ch = c - 'a';
    return (ch >= 0 && ch < 6) ? ch : -1;
  }
}