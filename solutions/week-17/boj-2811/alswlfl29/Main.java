import java.util.*;
import java.io.*;

class SadDistance implements Comparable<SadDistance> {
  int start, end; // 우울 구간 시작, 우울 구간 끝
  int len; // 우울 구간 길이
  SadDistance(int start, int end, int len) {
    this.start = start;
    this.end = end;
    this.len = len;
  }

  @Override
  public int compareTo(SadDistance sd) {
    return Integer.compare(sd.len, this.len);
  }
}

public class Main {

    private static int maxSadDistance; // 최장 우울 구간 길이
    private static List<SadDistance> sadEmotions; // 우울 구간
    private static Set<Integer> visited; // 꽃을 준 구간
    private static int maxGiveFlowerDays; // 꽃을 줘야하는 날의 최댓값
    private static int N; // 예측한 날의 수

    public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      N = Integer.parseInt(br.readLine()); // 예측한 날의 수(<= 100,000)

      // 초기화 작업
      sadEmotions = new ArrayList<>();
      maxSadDistance = 0; // 우울 최대 구간
      visited = new HashSet<>();
      maxGiveFlowerDays = 0;

      StringTokenizer st = new StringTokenizer(br.readLine()); // 상범이 기분 정수
      int start = -1;
      for(int i=0; i<N; i++) {
        int emotion = Integer.parseInt(st.nextToken());
        if(emotion >= 0 && start == -1) continue; // 우울 구간이 아닌 경우
        else if(emotion >= 0 && start > -1) { // 우울 구간 종료
          int len = i - start;
          maxSadDistance = Math.max(maxSadDistance, len);
          SadDistance sd = new SadDistance(start, i-1, len);
          sadEmotions.add(sd);
          start = -1;
        } else if(emotion < 0 && start == -1) { // 우울 구간 시작
          start = i;
        }
      }
      if(start > -1) {
        maxSadDistance = Math.max(maxSadDistance, N-start);
        SadDistance sd = new SadDistance(start, N-1, N-start);
        sadEmotions.add(sd);
      }

      dfs(0, -1);

      System.out.println(maxGiveFlowerDays);
      br.close();
    }

    private static void dfs(int idx, int pick3Days) {

      if(idx == sadEmotions.size()) { // 모든 우울 구간 탐색 종료
        visited = new HashSet<>();
        for(int i=0; i<sadEmotions.size(); i++) {
          SadDistance sd = sadEmotions.get(i);
          if(sd.start != pick3Days) giveFlower(sd.start, sd.len * 2);
          else giveFlower(sd.start, sd.len * 3);
        }
        maxGiveFlowerDays = Math.max(maxGiveFlowerDays, visited.size());
        return;
      }

      SadDistance sd = sadEmotions.get(idx);
      if(sd.len == maxSadDistance && pick3Days == -1) { // 최장 구간 길이 & 3T 적용 안했을 때
        dfs(idx+1, sd.start);
      }
      dfs(idx+1, pick3Days);
    }

    private static void giveFlower(int start, int len) {
      for(int i=1; i<=len; i++) {
        if(start-i < 0) break;
        visited.add(start-i);
      }
    }
}
