import java.util.*;
import java.io.*;

public class Main {

  static final int[][] idsInOneLine = {
    { 0, 2, 5, 7 },
    { 1, 2, 3, 4 },
    { 0, 3, 6, 10 },
    { 7, 8, 9, 10 },
    { 1, 5, 8, 11 },
    { 4, 6, 9, 11 }
  };

  static final int[][] whereAmI = {
    {0, 2}, {1, 4}, {0, 1}, {1, 2},
    {1, 5}, {0, 4}, {2, 5}, {0, 3},
    {3, 4}, {3, 5}, {2, 3}, {4, 5}
  };

  static final int magicNumber = 26;

  static int[] sumOneLine;
  static int[] nums;
  static boolean[] isUsed;
  static boolean[] isFixed;
  static boolean foundMagicStar;

  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    sumOneLine = new int[6];
    nums = new int[12];
    isUsed = new boolean[12];
    isFixed = new boolean[12];
    foundMagicStar = false;
    int lastNumId = -1;
    for (int i = 0; i < 5; i++) {
      StringTokenizer st = new StringTokenizer(br.readLine(), ".");
      while (st.hasMoreTokens()) {
        int num = st.nextToken().charAt(0) - 'A';
        nums[++lastNumId] = num;
        
        if (num < 26) {
          isUsed[num] = true;
          isFixed[lastNumId] = true;
          for (int j = 0; j < 2; j++) {
            sumOneLine[whereAmI[lastNumId][j]] += num + 1;
          }
        }
      }
    }

    dfs(0);

    printMagicStar();
  }

  private static void dfs(int id) {
    if (id == 12) {
      foundMagicStar = true;
      return;
    }

    if (isFixed[id]) {
      dfs(id + 1);
      return;
    }

    for (int i = 0; i < 12; i++) {
      if (foundMagicStar) return;

      if (!isUsed[i]) {
        isUsed[i] = true;
        nums[id] = i;
        for (int j = 0; j < 2; j++) {
          sumOneLine[whereAmI[id][j]] += i + 1;
        }

        if (sumOneLine[whereAmI[id][0]] <= magicNumber
          && sumOneLine[whereAmI[id][1]] <= magicNumber) {
          dfs(id + 1);
        }

        for (int j = 0; j < 2; j++) {
          sumOneLine[whereAmI[id][j]] -= i + 1;
        }
        isUsed[i] = false;
      }
    }
  }

  private static void printMagicStar() {
    System.out.println(".".repeat(4) + toChar(nums[0]) + ".".repeat(4));
    System.out.println("." + toChar(nums[1]) 
                      + "." + toChar(nums[2]) 
                      + "." + toChar(nums[3]) 
                      + "." + toChar(nums[4]) + ".");
    System.out.println(".".repeat(2) + toChar(nums[5]) 
                      + ".".repeat(3) + toChar(nums[6]) + ".".repeat(2));
    System.out.println("." + toChar(nums[7]) 
                      + "." + toChar(nums[8]) 
                      + "." + toChar(nums[9]) 
                      + "." + toChar(nums[10]) + ".");
    System.out.println(".".repeat(4) + toChar(nums[11]) + ".".repeat(4));
  }

  private static char toChar(int n) {
    return (char) (n + 'A');
  }
}