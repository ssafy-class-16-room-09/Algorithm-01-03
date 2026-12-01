import java.util.*;
import java.io.*;

public class Main {
    private static int N = 65; // A의 아스키코드
    private static int[][] list = { // 26이 나오는 인덱스
      {0, 2, 5, 7}, {1, 2, 3, 4}, {0, 3, 6, 10},
      {7, 8, 9, 10}, {4, 6, 9, 11}, {1, 5, 8, 11}};
    private static boolean[] used; // 사용 여부
    private static int[] magicStar; // 배열(위부터 0)
    private static boolean flag;

    public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

      magicStar = new int[12]; // 매직스타 만들 배열
      int index = 0;
      used = new boolean[12];
      for(int line=0; line<5; line++) {
        String str = br.readLine();
        for(char c : str.toCharArray()) {
          if(c != '.') {
            if(c == 'x') {
              index++;
              continue;
            }
            magicStar[index++] = c - N + 1;
            used[c-N] = true;
          }
        }
      }

      flag = false;
      dfs(0);

      char[][] result = new char[5][9];
      for(char[] r : result) Arrays.fill(r, '.');
      int idx = 0;
      // 매직스타 결과 만들기
      result[0][4] = (char) (magicStar[idx++] + N - 1);
      for(int i=1; i<9; i+=2) result[1][i] = (char) (magicStar[idx++] + N - 1);
      for(int i=2; i<9; i+=4) result[2][i] = (char) (magicStar[idx++] + N - 1);
      for(int i=1; i<9; i+=2) result[3][i] = (char) (magicStar[idx++] + N - 1);
      result[4][4] = (char) (magicStar[idx++] + N - 1);

      StringBuilder sb = new StringBuilder();
      for(char[] res : result) {
        for(char r : res) sb.append(r);
        sb.append("\n");
      }
      System.out.println(sb);
      br.close();
    }

    private static void dfs(int idx) {
      if(!checkMagicStar()) return; // 매직스타 못 만드는 경우 가지치기

      if(idx >= 12) { // 끝까지 확인한 경우 => 매직스타 만들 수 있음
        flag = true;
        return;
      }

      if(magicStar[idx] != 0) { // 이미 값이 있는 경우 다음 인덱스 탐색
        dfs(idx+1);
        return;
      }

      for(char j='A'; j<='L'; j++) {
        if(used[j-N]) continue; // 이미 사용한 알파벳인 경우
        used[j-N] = true;
        magicStar[idx] = j-N+1;
        dfs(idx+1);
        if(flag) return; // 매직스타 만들 수 있는 경우
        magicStar[idx] = 0;
        used[j-N] = false;
      }
    }

    private static boolean checkMagicStar() { // 매직스타 만들 수 있는지 판단
      for(int[] l : list) {
        int sum = 0;
        boolean isNone0 = true;
        for(int num : l) {
          if(magicStar[num] == 0) isNone0 = false;
          sum += magicStar[num];
        }
        if(sum != 26 && isNone0) return false;
      }
      return true;
    }
}