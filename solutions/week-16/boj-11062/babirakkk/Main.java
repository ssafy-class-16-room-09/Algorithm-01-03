import java.util.*;
import java.io.*;

class Main {

  static int[] cards;
  static int[][][] dp;
  static int n;
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int testCases = Integer.parseInt(br.readLine());
		for (int tc = 0; tc < testCases; tc++) {
			n = Integer.parseInt(br.readLine());
      cards = new int[n];
      dp = new int[n][n][2];

			StringTokenizer st = new StringTokenizer(br.readLine());
			for (int i = 0; i < n; i++) {
        cards[i] = Integer.parseInt(st.nextToken());
      }
			
      dp(0, 0, n - 1);
      System.out.println(dp[0][n - 1][0]);
		}
    		
		br.close();
	}	

  private static void dp(int round, int left, int right) {
    int turn = round % 2;
    int other = (round + 1) % 2;

    if (left > right) return;
    if (dp[left][right][turn] != 0) return;
    if (left == right) {
      dp[left][right][turn] = cards[left];
      return;
    }

    dp(round + 1, left + 1, right);
    dp(round + 1, left, right - 1);
    if (dp[left + 1][right][other] < dp[left][right - 1][other]) {
      dp[left][right][other] = dp[left + 1][right][other];
      dp[left][right][turn] = dp[left + 1][right][turn] + cards[left];
    } else {
      dp[left][right][other] = dp[left][right - 1][other];
      dp[left][right][turn] = dp[left][right - 1][turn] + cards[right];
    }
  }

}