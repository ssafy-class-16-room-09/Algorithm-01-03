import java.util.*;
import java.io.*;

public class Main {
  static int N, M;
  static int[] dr = new int[] {-1, 1, 0, 0};
  static int[] dc = new int[] {0, 0, -1, 1};

  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());
    N = Integer.parseInt(st.nextToken());
    M = Integer.parseInt(st.nextToken());

    int[][] board = new int[N][M];
    for(int r=0; r<N; r++){
      String line = br.readLine();
      for(int c=0; c<M; c++){
        board[r][c] = line.charAt(c)-'0';
      }
    }

    ArrayDeque<int[]> queue = new ArrayDeque<>();
    boolean[][][] visited = new boolean[N][M][2];
    queue.offer(new int[] {0, 0, 0, 1});
    visited[0][0][0] = true;
    int answer = -1;
    while(!queue.isEmpty()){
      int[] curr = queue.poll();
      int r = curr[0];
      int c = curr[1];
      int k = curr[2];
      int t = curr[3];
      if(r == N-1 && c == M-1){
        answer = t;
        break;
      }

      for(int d=0; d<4; d++){
        int nr=r+dr[d], nc=c+dc[d];
        if(nr<0 || nr>=N || nc<0 || nc>=M) continue;
        
        if(board[nr][nc] == 1){
          if(k == 0 && !visited[nr][nc][1]){
            visited[nr][nc][1] = true;
            queue.offer(new int[] {nr, nc, 1, t+1});
          }
        } else {
          if(visited[nr][nc][k]) continue;
          visited[nr][nc][k] = true;
          queue.offer(new int[] {nr, nc, k, t+1});
        }
      }
    }

    System.out.println(answer);
  }
}