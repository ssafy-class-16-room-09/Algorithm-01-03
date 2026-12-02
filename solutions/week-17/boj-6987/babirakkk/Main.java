import java.util.*;
import java.io.*;

public class Main {

  static final int totalGamesPerTeam = 5;
  static int[][] result;
  static boolean isAvailable;

  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    for (int tc = 0; tc < 4; tc++) {
      StringTokenizer st = new StringTokenizer(br.readLine());
      result = new int[6][3];
      for (int country = 0; country < 6; country++) {
        result[country][0] = Integer.parseInt(st.nextToken());
        result[country][1] = Integer.parseInt(st.nextToken());
        result[country][2] = Integer.parseInt(st.nextToken());
      }

      isAvailable = false;
      dfs(0, 1, new int[6][3]);

      System.out.print((isAvailable ? 1 : 0) + " ");
    }
  }

  private static void dfs(int c1, int c2, int[][] currResult) {
    if (c2 == 6) {
      c1 += 1;
      c2 = c1 + 1;
    }

    if (c1 == 5) {
      for (int i = 0; i < 6; i++) {
        for (int j = 0; j < 3; j++) {
          if (currResult[i][j] != result[i][j]) return;
        }
      }
      isAvailable = true; // 가능한 결과를 찾음!!
      return;
    }

    if (isAvailable) return;
    // c1이 이기는 경우
    currResult[c1][0]++;
    currResult[c2][2]++;
    dfs(c1, c2 + 1, currResult);
    currResult[c1][0]--;
    currResult[c2][2]--;

    if (isAvailable) return;
    // 비기는 경우
    currResult[c1][1]++;
    currResult[c2][1]++;
    dfs(c1, c2 + 1, currResult);
    currResult[c1][1]--;
    currResult[c2][1]--;

    if (isAvailable) return;
    // c2가 이기는 경우
    currResult[c1][2]++;
    currResult[c2][0]++;
    dfs(c1, c2 + 1, currResult);
    currResult[c1][2]--;
    currResult[c2][0]--;
  }

}