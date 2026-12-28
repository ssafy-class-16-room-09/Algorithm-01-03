import java.util.*;
import java.io.*;

public class Main {
  static int N;
  static int[][] arr, food;
  static ArrayDeque<Integer>[][] farm;
  static ArrayList<Integer> pos;

  static int[] dr = new int[] {-1, -1, -1, 0, 1, 1, 1, 0};
  static int[] dc = new int[] {-1, 0, 1, 1, 1, 0, -1, -1};

  public static void main(String[] args) throws IOException{
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());
    N = Integer.parseInt(st.nextToken());
    int M = Integer.parseInt(st.nextToken());
    int K = Integer.parseInt(st.nextToken());
    arr = new int[N][N];
    for(int i=0; i<N; i++){
      st = new StringTokenizer(br.readLine());
      for(int j=0; j<N; j++){
        arr[i][j] = Integer.parseInt(st.nextToken());
      }
    }

    farm = new ArrayDeque[N][N];
    pos = new ArrayList<>();
    for(int i=0; i<N; i++){
      for(int j=0; j<N; j++) farm[i][j] = new ArrayDeque<>();
    }

    for(int i=0; i<M; i++){
      st = new StringTokenizer(br.readLine());
      int r = Integer.parseInt(st.nextToken())-1;
      int c = Integer.parseInt(st.nextToken())-1;
      int age = Integer.parseInt(st.nextToken());
      farm[r][c].offer(age);
    }

    food = new int[N][N];
    for(int i=0; i<N; i++){
      for(int j=0; j<N; j++) food[i][j] = 5;
    }

    for (int t=0; t<K; t++){
      int[][] dead = spring();
      summer(dead);
      autumn();
      winter();
    }

    int answer = 0;
    for (int i=0; i<N; i++){
      for (int j=0; j<N; j++){
        answer += farm[i][j].size();
      }
    }
    System.out.println(answer);
  }

  private static int[][] spring(){
    int[][] ret = new int[N][N];
    for(int i=0; i<N; i++){
      for(int j=0; j<N; j++){
        int s = farm[i][j].size();
        while (s-->0){
          int age = farm[i][j].poll();
          if(food[i][j] >= age){
            food[i][j] -= age;
            age += 1;
            farm[i][j].offer(age);
            if(age % 5 == 0) pos.add(i*N+j);
          } else {
            ret[i][j] += age/2;
          }
        }
      }
    }
    return ret;
  }

  private static void summer(int[][] dead){
    for(int i=0; i<N; i++){
      for(int j=0; j<N; j++){
        food[i][j] += dead[i][j];
      }
    }
  }

  private static void autumn(){
    for(int p:pos){
      int r = p/N;
      int c = p%N;
      for(int d=0; d<8; d++){
        int nr=r+dr[d], nc=c+dc[d];
        if(nr<0 || nr>=N || nc<0 || nc>=N) continue;
        farm[nr][nc].offerFirst(1);
      }
    }
    pos.clear();
  }

  private static void winter(){
    for(int i=0; i<N; i++){
      for (int j=0; j<N; j++){
        food[i][j] += arr[i][j];
      }
    }
  }
}