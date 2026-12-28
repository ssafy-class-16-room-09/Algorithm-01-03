import java.util.*;
import java.io.*;

public class Main {
  
  final static int[] dr = { -1, 1, 0, 0 };
  final static int[] dc = { 0, 0, -1, 1 };
  final static int n = 12;
  final static int m = 6;
  final static int EMPTY = 0;
  static int[][] field;

  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    field = new int[n][m];
    for (int i = 0; i < n; i++) {
      String fieldInfo = br.readLine();
      for (int j = 0; j < m; j++) {
        field[i][j] = switch (fieldInfo.charAt(j)) {
          case 'R' -> 1;
          case 'G' -> 2;
          case 'B' -> 3;
          case 'P' -> 4;
          case 'Y' -> 5;
          default -> 0;
        };
      }
    }

    int bombCount = 0;
    while (puyoBomb()) {
      bombCount++;
      puyoFall();
    }
    
    System.out.println(bombCount);
  }

  private static boolean puyoBomb() {
    boolean hasBomb = false; // 터진 뿌요가 있나
    boolean[][] visited = new boolean[n][m]; // 현재 단계에서 방문한 곳인가
    for (int r = n - 1; r >= 0; r--) {
      for (int c = 0; c < m; c++) {
        if (field[r][c] != EMPTY && !visited[r][c]) {
          if (bfs(r, c, visited)) {
            hasBomb = true;
          }
        }
      }
    }
    return hasBomb;
  } 

  private static boolean bfs(int sr, int sc, boolean[][] visited) {
    int color = field[sr][sc];
    int count = 1;
    ArrayList<Integer> puyoGroup = new ArrayList<>();
    puyoGroup.add(sr * m + sc);
    ArrayDeque<Integer> dq = new ArrayDeque<>();
    dq.offerLast(sr * m + sc);
    visited[sr][sc] = true;
    while (!dq.isEmpty()) {
      int curr = dq.pollFirst();
      int r = curr / m;
      int c = curr % m;
      for (int d = 0; d < 4; d++) {
        int nr = r + dr[d];
        int nc = c + dc[d];
        if (nr < 0 || nr >= n || nc < 0 || nc >= m) continue;
        if (visited[nr][nc] || field[nr][nc] != color) continue;

        visited[nr][nc] = true;
        count++;
        dq.offerLast(nr * m + nc);
        puyoGroup.add(nr * m + nc);
      }
    }
    if (count >= 4) {
      for (int puyo : puyoGroup) {
        int r = puyo / m;
        int c = puyo % m;
        field[r][c] = EMPTY;
      }
    }
    return (count >= 4) ? true : false;
  }

  private static void puyoFall() {
    for (int c = 0; c < m; c++) {
      int bottom = n - 1;
      for (int r = n - 1; r >= 0; r--) {
        if (field[r][c] == EMPTY) continue;
        field[bottom][c] = field[r][c];
        if (bottom != r) {
          field[r][c] = EMPTY;  
        }
        bottom--;        
      }
    }
  }
}