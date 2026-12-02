import java.util.*;
import java.io.*;

class CM {
  int pos, color;
  CM(int pos, int color) {
    this.pos = pos;
    this.color = color;
  }
}

public class Main {
    private static int N, M, G, R;
    private static int[] garden;
    private static final int LAKE = 0; // 호수
    private static final int NO = 1; // 배양액을 뿌릴 수 없는 땅
    private static final int YES = 2; // 배양액 뿌릴 수 있는 땅
    private static List<int[]> yesLand; // 배양액 뿌릴 수 있는 땅 위치 리스트

    private static int RCM = -1; // 빨간 배양액
    private static int GCM = -2; // 초록 배양액
    private static int FLOWER = -3; // 꽃 피움
    private static int answer = 0;
    public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      StringTokenizer st = new StringTokenizer(br.readLine());
      N = Integer.parseInt(st.nextToken()); // 행의 개수(<=50)
      M = Integer.parseInt(st.nextToken()); // 열의 개수(<=50)
      G = Integer.parseInt(st.nextToken()); // 초록색 배양액 개수(<=5)
      R = Integer.parseInt(st.nextToken()); // 빨간색 배양액 개수(<=5)

      garden = new int[N*M];
      yesLand = new ArrayList<>();
      for(int n=0; n<N; n++) {
        st = new StringTokenizer(br.readLine());
        for(int m=0; m<M; m++) {
          int status = Integer.parseInt(st.nextToken());
          garden[n*M+m] = status;
          if(status == YES) yesLand.add(new int[] {n, m});
        }
      }

      // 1. 배양액 뿌리기
      dfs(0, R, G, RCM);
      System.out.println(answer);
      br.close();
    }

    private static void dfs(int idx, int red, int green, int color) {
      if(red == 0 && green == 0) { // 모든 배양액 뿌린 경우
        bfs();
        return;
      }

      if(red == 0 && color == RCM) { // 빨간 배양액 모두 뿌린 경우 초록 배양액 뿌리기
        dfs(0, red, green, GCM);
        return;
      }

      for(int i=idx; i<yesLand.size(); i++) {
        int[] pos = yesLand.get(i);
        int posInt = pos[0] * M + pos[1];
        if(garden[posInt] == RCM || garden[posInt] == GCM) continue; // 이미 배양액이 뿌려진 경우
        garden[posInt] = color;
        dfs(i+1, color == RCM ? red-1 : red, color == GCM ? green-1 : green, color);
        garden[posInt] = YES;
      }
    }

    private static void bfs() {
      int[] copyGarden = garden.clone(); // 배열 복사
      ArrayDeque<CM> queue = new ArrayDeque<>();
      int[] visitedTime = new int[N*M]; // 방문한 시간
      int[] dr = {-1, 0, 1, 0};
      int[] dc = {0, -1, 0, 1};

      int count = 0; // 꽃 피운 개수
      for(int i=0; i<N*M; i++) {
        if(copyGarden[i] == RCM || copyGarden[i] == GCM) {
          queue.offer(new CM(i, copyGarden[i]));
          visitedTime[i] = 1;
        }
      }
      while(!queue.isEmpty()) {
        int size = queue.size();
        for(int s=0; s<size; s++) {
          CM cm = queue.poll();
          if(copyGarden[cm.pos] == FLOWER) continue; // 꽃 피워진 위치인 경우는 퍼트릴 수 없음

          int r = cm.pos / M;
          int c = cm.pos % M;
          int color = cm.color;

          for(int d=0; d<4; d++) {
            int nr = r + dr[d];
            int nc = c + dc[d];
            int nPos = nr * M + nc;
            // 영역 벗어나거나 호수 혹은 꽃인 경우는 배양액을 퍼트릴 수 없음
            if(nr < 0 || nc < 0 || nr >= N || nc >= M || copyGarden[nPos] == LAKE || copyGarden[nPos] == FLOWER) continue;
            // 배양액이 안뿌려져 있는 경우
            if(copyGarden[nPos] == NO || copyGarden[nPos] == YES) {
              queue.offer(new CM(nPos, color));
              copyGarden[nPos] = color;
              visitedTime[nPos] = visitedTime[cm.pos]+1;
            } else { // 이미 배양액이 뿌려져 있는데 같은 색이 아니고, 같은 시간인 경우 꽃피우기
              if(copyGarden[nPos] != color && visitedTime[cm.pos]+1 == visitedTime[nPos]) {
                count++;
                copyGarden[nPos] = FLOWER;
              }
            }
          }
        }
      }
      answer = Math.max(answer, count);
    }

}
