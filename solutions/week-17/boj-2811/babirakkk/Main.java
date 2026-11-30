import java.util.*;
import java.io.*;

public class Main {

  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int days = Integer.parseInt(br.readLine());
    StringTokenizer st = new StringTokenizer(br.readLine());

    boolean[] isFlowerDay = new boolean[days]; // 꽃을 줘야하는 날인가 
    int maxSadStreak = 0; // 가장 긴 연속된 우울한 날
    ArrayList<Integer> maxSadFlowerDayStarts = new ArrayList<>(); // 가장 긴 우울한 날이 여러 날이라면 후보를 모두 리스트에 저장
    int currSadStreak = 0; // 현재 연속된 우울한 날
    for (int d = 0; d <= days; d++) { // 마지막 날이 우울한 날인 경우를 처리하기 위해 d + 1일까지 검사
      boolean isSadDay = (d == days) 
        ? false : ((Integer.parseInt(st.nextToken()) < 0) ? true : false); // 마지막이 우울한 날인 경우를 위한 것이므로 d+1은 행복한 날
      
      if (isSadDay) {
        currSadStreak++;
        continue;
      }

      int sadDayStart = d - currSadStreak; // 연속된 우울한 날의 시작일
      for (int fd = 1; fd <= 2 * currSadStreak; fd++) {
        if (sadDayStart - fd < 0) break;
        isFlowerDay[sadDayStart - fd] = true; // 꽃을 아직 주지 않은 날이라면 준 날로 변경
      }

      if (maxSadStreak == currSadStreak) { // 리스트에 현재 우울한 날에서 꽃을 주기 시작한 날을 저장해두기
        maxSadFlowerDayStarts.add(sadDayStart - 2 * currSadStreak);
      } else if (maxSadStreak < currSadStreak) { // max를 갱신하고 현재 스트릭에서 꽃을 주기 시작한 날 저장해두기
        maxSadStreak = currSadStreak;
        maxSadFlowerDayStarts.clear();
        maxSadFlowerDayStarts.add(sadDayStart - 2 * currSadStreak);
      }
      currSadStreak = 0; // 우울 스트릭 초기화
    }

    int totalFlowerDays = 0; // 모든 우울 스트릭에 대해 2*days만큼 꽃을 준 상태
    for (int d = 0; d < days; d++) {
      if (isFlowerDay[d]) totalFlowerDays++;
    }

    // 가장 긴 우울 스트릭을 가진 후보들 중에, 가장 많이 추가로 꽃을 줄 수 있는 날 찾기
    int maxExtraFlowerDays = 0;
    int currExtraFlowerDays;
    for (int maxSadFlowerDayStart : maxSadFlowerDayStarts) {
      if (maxSadFlowerDayStart < 0) continue;
      currExtraFlowerDays = 0;
      for (int fd = 1; fd <= maxSadStreak; fd++) {
        if (maxSadFlowerDayStart - fd < 0) break;
        if (!isFlowerDay[maxSadFlowerDayStart - fd]) currExtraFlowerDays++;
      }
      maxExtraFlowerDays = Math.max(maxExtraFlowerDays, currExtraFlowerDays);
    }
    System.out.println(totalFlowerDays + maxExtraFlowerDays);
  }
}