import java.util.*;
import java.io.*;

public class Main {
  static class State {
    int r, c, time;
    boolean used;

    public State(int r, int c, int time, boolean used){
      this.r = r;
      this.c = c;
      this.time = time;
      this.used = used;
    }
  }

  static int N, M;
  static int[][] board;
  static int[] dr = {-1, 1, 0, 0};
  static int[] dc = {0, 0, -1, 1};

  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());
    N = Integer.parseInt(st.nextToken());
    M = Integer.parseInt(st.nextToken());
    board = new int[N][N];
    for(int i=0; i<N; i++){
      st = new StringTokenizer(br.readLine());
      for(int j=0; j<N; j++){
        board[i][j] = Integer.parseInt(st.nextToken());
      }
    }

    int[][][] visited = new int[N][N][2];
    for(int[][] arr1:visited){
      for(int[] arr2:arr1) Arrays.fill(arr2, Integer.MAX_VALUE);
    }

    PriorityQueue<State> queue = new PriorityQueue<>((o1, o2)->Integer.compare(o1.time, o2.time));
    queue.offer(new State(0, 0, 0, false));
    visited[0][0][0] = 0;

    while(!queue.isEmpty()){
      State curr = queue.poll();

      int r = curr.r;
      int c = curr.c;
      int time = curr.time;
      boolean used = curr.used;

      if(visited[r][c][used?1:0]<time) continue;

      if(r == N-1 && c == N-1){
        System.out.println(time);
        return;
      }

      for(int d=0; d<4; d++){
        int nr=r+dr[d], nc=c+dc[d];
        if(nr<0 || nr>=N || nc<0 || nc>=N) continue;

        int nt = time+1;
        boolean nu = used;

        if(board[nr][nc] != 1){
          if(board[r][c] != 1) continue;

          int t = board[nr][nc];
          if(t == 0){
            if(used || !canBuild(nr, nc)) continue;
            t = M;
            nu = true;
          }

          nt = (time/t + 1) * t;
        }
        if(visited[nr][nc][nu?1:0] <= nt) continue;
        visited[nr][nc][nu?1:0] = nt;
        queue.offer(new State(nr, nc, nt, nu));
      }
    }


  }

  private static boolean canBuild(int r, int c){
    boolean res = false;
    for (int d=0; d<4; d++){
      int nr=r+dr[d], nc=c+dc[d];
      if(nr<0 || nr>=N || nc<0 || nc>=N) continue;
      if(board[nr][nc] == 1) res = true;
    }
    return res;
  }
}