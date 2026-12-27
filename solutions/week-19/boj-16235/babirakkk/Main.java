import java.util.*;
import java.io.*;

public class Main {

  static class Ground {
    PriorityQueue<Integer> trees = new PriorityQueue<>();
    int numBabyTrees = 0;
    int nutrients = 5;
    int extraNutrients;
  }

  final static int[] dr = { -1, -1, -1, 0, 0, 1, 1, 1 };
  final static int[] dc = { -1, 0, 1, -1, 1, -1, 0, 1 };
  static int n, m, k;
  static Ground[][] field;

  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());
    n = Integer.parseInt(st.nextToken());
    m = Integer.parseInt(st.nextToken());
    k = Integer.parseInt(st.nextToken());

    field = new Ground[n][n];
    for (int r = 0; r < n; r++) {
      st = new StringTokenizer(br.readLine());
      for (int c = 0; c < n; c++) {
        field[r][c] = new Ground();
        field[r][c].extraNutrients = Integer.parseInt(st.nextToken());
        field[r][c].nutrients -= field[r][c].extraNutrients; // 겨울부터 시작하기 위해서

      }
    }

    for (int t = 0; t < m; t++) {
      st = new StringTokenizer(br.readLine());
      int r = Integer.parseInt(st.nextToken()) - 1;
      int c = Integer.parseInt(st.nextToken()) - 1;
      int age = Integer.parseInt(st.nextToken());
      field[r][c].trees.offer(age);
    }

    while (k-- > 0) {
      spring();
      // summer();
      autumn();
      // winter();
    }

    int totalTrees = 0;
    for (int r = 0; r < n; r++) {
      for (int c = 0; c < n; c++) {
        totalTrees += field[r][c].trees.size();
      }
    }

    System.out.println(totalTrees);
  }

  private static void spring() {
    ArrayList<Integer> surviveTrees = new ArrayList<>();
    for (int r = 0; r < n; r++) {
      for (int c = 0; c < n; c++) {
        Ground g = field[r][c];
        g.nutrients += g.extraNutrients; // winter

        while (!g.trees.isEmpty() 
          && g.nutrients - g.trees.peek() >= 0) {
          g.nutrients -= g.trees.peek();
          if ((g.trees.peek() + 1) % 5 == 0) {
            g.numBabyTrees++;
          }
          surviveTrees.add(g.trees.poll() + 1);
        }
        
        while (!g.trees.isEmpty()) { // summer
          g.nutrients += g.trees.poll() / 2;
        }
        g.trees.addAll(surviveTrees);
        surviveTrees.clear();
      }
    }
  }

  // private static void summer() {
  //   for (int r = 0; r < n; r++) {
  //     for (int c = 0; c < n; c++) {
  //       Ground g = field[r][c];
  //       for (int tree : g.summerTrees) {
  //         g.nutrients += tree / 2;
  //       }
  //       g.summerTrees.clear();
  //     }
  //   }
  // }

  private static void autumn() { // 4중 포문이다 얏호
    for (int r = 0; r < n; r++) {
      for (int c = 0; c < n; c++) {
        Ground g = field[r][c];
        for (int d = 0; d < 8; d++) {
          int nr = r + dr[d];
          int nc = c + dc[d];
          if (nr < 0 || nr >= n || nc < 0 || nc >= n) continue;
          
          for (int t = 0; t < g.numBabyTrees; t++) { // 나이가 5의 배수인 나무 수만큼 번식
            field[nr][nc].trees.offer(1);
          }
        }
        g.numBabyTrees = 0;
      }
    }
  }

  // private static void winter() {
  //   for (int r = 0; r < n; r++) {
  //     for (int c = 0; c < n; c++) {
  //       Ground g = field[r][c];
  //     }
  //   }
  // }
}
