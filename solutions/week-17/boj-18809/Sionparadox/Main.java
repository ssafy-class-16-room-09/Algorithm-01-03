import java.util.*;
import java.io.*;

public class Main {
  static int N, M, R, G, L;
  static int[][] board;
  static int[] startPoint;
  static int[] dr = {-1, 1, 0, 0};
  static int[] dc = {0, 0, -1, 1};
  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());
    N = Integer.parseInt(st.nextToken());
    M = Integer.parseInt(st.nextToken());
    R = Integer.parseInt(st.nextToken());
    G = Integer.parseInt(st.nextToken());
    L = 0;
    board = new int[N][M];
    startPoint = new int[10];
    for (int r=0; r<N; r++){
      st = new StringTokenizer(br.readLine());
      for(int c=0; c<M; c++){
        board[r][c] = Integer.parseInt(st.nextToken());
        if(board[r][c] == 2) startPoint[L++] = r*M+c;
      }
    }

    int answer = 0;
    int max = (1<<L)-1;
    for(int rMask=0; rMask<max+1; rMask++){
      if(Integer.bitCount(rMask) != R) continue;
      int remains = rMask ^ max;
      for(int gMask=remains; gMask>0; gMask = (gMask-1)&remains){
        if(Integer.bitCount(gMask) != G) continue;
 
        answer = Math.max(answer, bfs(rMask, gMask));
      }
    }
    System.out.println(answer);
    
  }

  private static int bfs(int rMask, int gMask){
    ArrayDeque<Integer> queue = new ArrayDeque<>();
    int[][] visitColor = new int[N][M];
    int[][] visitTime = new int[N][M];
    for(int i=0; i<L; i++){
      int r = startPoint[i]/M, c = startPoint[i]%M;
      if((rMask & (1<<i))>0) {
        visitColor[r][c] = 1;
        visitTime[r][c] = 1;
        queue.offer(r*M+c);
      }
      if((gMask & (1<<i))>0){
        visitColor[r][c] = 2;
        visitTime[r][c] = 1;
        queue.offer(r*M+c);
      }
    }

    int res = 0;
    while(!queue.isEmpty()){
      int curr = queue.poll();

      int r = curr/M;
      int c = curr%M;
      int color = visitColor[r][c];
      int time = visitTime[r][c];
      if(color == 3) continue;

      for (int d=0; d<4; d++){
        int nr=r+dr[d], nc=c+dc[d];
        if(nr<0 || nr>=N || nc<0 || nc>=M) continue;
        if(board[nr][nc] == 0) continue;
        if(visitColor[nr][nc] == 3) continue;
        
        if(visitColor[nr][nc] == 0) {
          visitColor[nr][nc] = color;
          visitTime[nr][nc] = time+1;
          queue.offer(nr*M+nc);

        } else if (visitColor[nr][nc] != color && visitTime[nr][nc] == time+1) {
          visitColor[nr][nc] = 3;
          res++;
        }
      }
    }

    return res;
  }

}

/*
0: 호수
1: 못뿌림
2: 초기 가능

배양액 뿌릴 땅 : 최대 10개
G뿌릴 땅, R뿌릴 땅 -> 비트마스킹으로 탐색 가능
1000*1000 = 100만
visitColor: 0:미방문, 1:R, 2:G, 3:꽃
visitTime: 방문한 시간

*/