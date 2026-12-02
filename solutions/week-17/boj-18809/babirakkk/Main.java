import java.util.*;
import java.io.*;

public class Main {

  static class Coord {
    int r, c;
    Coord(int r, int c) {
      this.r = r;
      this.c = c;
    }
  }

  static class State {
    int r, c, time, color;
    State(int r, int c, int time, int color) {
      this.r = r;
      this.c = c;
      this.time = time;
      this.color = color;
    }
  }

  static final int FLOWER = 1_000_000;
  static final int GREEN = -1;
  static final int RED = 1;
  static final int[] dr = { -1, 1, 0, 0 };
  static final int[] dc = { 0, 0, -1, 1 };

  static ArrayList<Coord> boostSpot = new ArrayList<>();
  static ArrayDeque<State> dq = new ArrayDeque<>();
  static int[] usedBoostSpot; // 0이면 사용중X, 1이면 초록, 2이면 빨강
  static boolean[][] isGround;
  static int numRows, numCols, numGreens, numReds, numLefts;
  static int maxFlowers = 0;

  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    StringTokenizer st = new StringTokenizer(br.readLine());
    numRows = Integer.parseInt(st.nextToken());
    numCols = Integer.parseInt(st.nextToken());
    numGreens = Integer.parseInt(st.nextToken());
    numReds = Integer.parseInt(st.nextToken());

    isGround = new boolean[numRows][numCols];
    for (int i = 0; i < numRows; i++) {
      st = new StringTokenizer(br.readLine());
      for (int j = 0; j < numCols; j++) {
        int info = Integer.parseInt(st.nextToken());
        if (info != 0) isGround[i][j] = true;
        if (info == 2) boostSpot.add(new Coord(i, j));
      }
    }

    usedBoostSpot = new int[boostSpot.size()];
    numLefts = boostSpot.size() - numReds - numGreens;

    dfs(0, 0, 0, 0);

    System.out.println(maxFlowers);
  }

  private static void dfs(int curr, int left, int green, int red) {
    if (left > numLefts || green > numGreens || red > numReds) return;

    if (curr == boostSpot.size()) {
      bfs();
      // System.out.println("left: " + left + ", green: " + green + ", red: " + red);
      // System.out.println(Arrays.toString(usedBoostSpot));
      return;
    }

    usedBoostSpot[curr] = 0;
    dfs(curr + 1, left + 1, green, red); // 현재 땅에 배양액을 뿌리지 않음

    usedBoostSpot[curr] = 1;
    dfs(curr + 1, left, green + 1, red); // 현재 땅에 초록 배양액을 뿌림

    usedBoostSpot[curr] = 2;
    dfs(curr + 1, left, green, red + 1); // 현재 땅에 빨강 배양액을 뿌림
  }

  private static void bfs() {
    dq.clear(); // 혹시 모르니 초기화
    

    int[][] boostMap = new int[numRows][numCols];
    int currFlowers = 0;
    for (int i = 0; i < boostSpot.size(); i++) {
      int r = boostSpot.get(i).r;
      int c = boostSpot.get(i).c;
      if (usedBoostSpot[i] == 1) {
        dq.offerLast(new State(r, c, GREEN, GREEN));
        boostMap[r][c] = GREEN;
      } else if (usedBoostSpot[i] == 2) {
        dq.offerLast(new State(r, c, RED, RED));
        boostMap[r][c] = RED;
      }
    }

    while (!dq.isEmpty()) {
      State curr = dq.pollFirst();

      for (int d = 0; d < 4; d++) {
        int nr = curr.r + dr[d];
        int nc = curr.c + dc[d];

        if (nr < 0 || nr >= numRows || nc < 0 || nc >= numCols || !isGround[nr][nc]) continue;

        if (boostMap[nr][nc] != 0) continue; // 이미 배양액이 퍼진 땅

        boostMap[nr][nc] = curr.time + curr.color; // 배양액이 퍼짐
        boolean helloFlower = false;
        for (int dd = 0; dd < 4; dd++) {
          int nnr = nr + dr[dd];
          int nnc = nc + dc[dd];
          if (nnr == curr.r && nnc == curr.c) continue;
          if (nnr < 0 || nnr >= numRows || nnc < 0 || nnc >= numCols || !isGround[nnr][nnc]) continue;
          if (boostMap[nnr][nnc] + curr.time == 0) {
            boostMap[nr][nc] = FLOWER;
            helloFlower = true; // 배양액이 합쳐져 꽃이 피어남
            currFlowers++;
            break;
          }
        }

        if (!helloFlower) { // 꽃을 피우지 못한 배양액은 퍼질 수 있음
          dq.offerLast(new State(nr, nc, curr.time + curr.color, curr.color));
        }
      }
    }
    maxFlowers = Math.max(currFlowers, maxFlowers);
  }
}