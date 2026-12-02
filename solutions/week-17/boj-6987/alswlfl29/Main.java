import java.util.*;
import java.io.*;

public class Main {

    private static int COUNTRY = 6; // 6개 국가
    private static int[][] result;
    private static boolean isAvailable; // 가능?

    public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      StringTokenizer st;

      StringBuilder sb = new StringBuilder();
      for(int r=0; r<4; r++) {
        result = new int[COUNTRY][3]; // 승, 무, 패
        st = new StringTokenizer(br.readLine());
        int c = 0;
        int n = 0;
        while(st.hasMoreTokens()) {
          int res = Integer.parseInt(st.nextToken());
          result[c][n++] = res;
          if(n % 3 == 0) {
            c++;
            n = 0;
          }
        }
        isAvailable = false;
        dfs(0, 1);
        sb.append(isAvailable ? "1" : "0").append(" ");
      }
      
      System.out.print(sb);
      br.close();
    }

    private static void dfs(int country, int competition) {
      // System.out.println("country> " + country + ", compeition> " + competition);
      
      if(country == COUNTRY) { // 모든 국가 탐색 시 결과가 다 가능한지 확인
        boolean check = true;
        OUTER: for(int c=0; c<COUNTRY; c++) {
          for(int r=0; r<3; r++) {
            if(result[c][r] != 0) { // 가능하지 않는 경우
              check = false;
              break OUTER;
            }
          }
        }
        if(check) isAvailable = true;
        return;
      }

      if(competition == COUNTRY) { // 해당 국가와 다른 국가들의 경쟁 상황 모두 확인한 경우, 다음 국가로 넘어감
        dfs(country+1, country+2);
        return;
      }

      // 현재 국가 > 다른 국가
      if(result[country][0] > 0 && result[competition][2] > 0) {
        result[country][0]--;
        result[competition][2]--;
        dfs(country, competition+1);
        if(isAvailable) return;
        result[country][0]++;
        result[competition][2]++;
      }
        
      // 현재 국가 = 다른 국가
      if(result[country][1] > 0 && result[competition][1] > 0) {
        result[country][1]--;
        result[competition][1]--;
        dfs(country, competition+1);
        if(isAvailable) return;
        result[country][1]++;
        result[competition][1]++;
      }

      // 현재 국가 < 다른 국가
      if(result[country][2] > 0 && result[competition][0] > 0) {
        result[country][2]--;
        result[competition][0]--;
        dfs(country, competition+1);
        if(isAvailable) return;
        result[country][2]++;
        result[competition][0]++;
      }
    }
}