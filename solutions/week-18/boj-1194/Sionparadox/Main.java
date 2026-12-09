import java.util.*;
import java.io.*;

public class Main {
  static int[] dr = new int[] {-1, 1, 0, 0};
  static int[] dc = new int[] {0, 0, -1, 1};

  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());
    int N = Integer.parseInt(st.nextToken());
    int M = Integer.parseInt(st.nextToken());

    ArrayDeque<int[]> queue = new ArrayDeque<>();
    boolean[][] visited = new boolean[N*M][1<<6];
    char[] board = new char[N*M];
    for(int r=0; r<N; r++){
      char[] arr = br.readLine().toCharArray();
      for (int c=0; c<M; c++){
        board[r*M+c] = arr[c];
        if(arr[c] == '0') {
          queue.offer(new int[] {r*M+c, 0, 0});
          visited[r*M+c][0] = true;
        }
      }
    }

    int answer = 0;

    OUTER:while(!queue.isEmpty()){
      int[] curr = queue.poll();
      int r = curr[0]/M;
      int c = curr[0]%M;
      int key = curr[1];
      int time = curr[2];

      for(int d=0; d<4; d++){
        int nr = r+dr[d], nc = c+dc[d];
        if(nr<0 || nr>=N || nc<0 || nc>=M) continue;
        int np = nr*M+nc;
        if(board[np] == '#' || visited[np][key]) continue;
        if(board[np] == '1') {
          answer = time+1;
          break OUTER;
        }
        if(board[np] >= 'A' && board[np] <= 'F'){
          int k = board[np]-'A';
          if((key & (1<<k))==0) continue;
        }
        int nk = key;
        if(board[np] >= 'a' && board[np] <= 'f'){
          int k = board[np]-'a';
          nk |= (1<<k);
        }
        visited[np][nk] = true;
        queue.offer(new int[] {np, nk, time+1});
      } 
    }
    
    System.out.println(answer == 0? -1 : answer);
  }
}

/*
abcdef -> 012345
bfs

*/