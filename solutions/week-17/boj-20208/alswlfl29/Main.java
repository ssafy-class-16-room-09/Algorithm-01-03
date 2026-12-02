import java.util.*;
import java.io.*;

public class Main {

  private static int N, M, H, homePos; // 집 위치
  private static List<Integer> mintChocoPos; // 민트초코 위치
  private static boolean[] getMintChocoPos; // 민트초코 얻은 위치
  private static int answer;

  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());
    N = Integer.parseInt(st.nextToken()); // 민초마을 크기
    M = Integer.parseInt(st.nextToken()); // 초기 체력
    H = Integer.parseInt(st.nextToken()); // 민트초코우유 마실 때마다 증가하는 체력의 양
    mintChocoPos = new ArrayList<>();
    answer = 0;

    homePos = 0;
    // 1: 진우 집, 2: 민트초코우유, 0: 빈 땅
    for(int r=0; r<N; r++) {
      st = new StringTokenizer(br.readLine());
      for(int c=0; c<N; c++) {
        int num = Integer.parseInt(st.nextToken());
        if(num == 1) homePos = r * N + c;
        else if(num == 2) mintChocoPos.add(r*N+c);
      }
    }
    getMintChocoPos = new boolean[mintChocoPos.size()];

    dfs(homePos, M, 0);
    System.out.println(answer);
    
    br.close();
  }

  private static void dfs(int curPos, int energy, int getMintChoco) {
    int nextPosAndHome = getDistance(curPos, homePos); // 민트초코 위치와 집의 거리
    if(nextPosAndHome <= energy) { // 현재 체력으로 집까지 돌아가는 경우
      answer = Math.max(answer, getMintChoco);
    }

    for(int p=0; p<mintChocoPos.size(); p++) {
      if(mintChocoPos.get(p) == curPos || getMintChocoPos[p]) continue; // 현재 위치인 경우
      // 현재 체력으로 민트초코 얻을 수 있는 곳 확인
      int distance = getDistance(curPos, mintChocoPos.get(p)); // 두 민트초코 사이 거리
      // 현재 체력으로 다음 민트초코 위치까지 이동 가능하고, 다음 민트초코 위치에서 집으로 돌아올 수 있는 경우
      if(distance <= energy) {
        getMintChocoPos[p] = true;
        dfs(mintChocoPos.get(p), energy-distance+H, getMintChoco+1);
        getMintChocoPos[p] = false;
      }
    }
  }

  private static int getDistance(int start, int end) { // 두 지점 거리 구하기(맨허튼)
    int startR = start / N;
    int startC = start % N;
    int endR = end / N;
    int endC = end % N;
    return Math.abs(startR-endR) + Math.abs(startC-endC);
  }
}