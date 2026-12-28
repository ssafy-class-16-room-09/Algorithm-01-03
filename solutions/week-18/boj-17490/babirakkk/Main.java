import java.util.*;
import java.io.*;

public class Main {
  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());
    int n = Integer.parseInt(st.nextToken());
    int m = Integer.parseInt(st.nextToken());
    long k = Long.parseLong(st.nextToken());

    int[] rocks = new int[n];
    st = new StringTokenizer(br.readLine());
    for (int i = 0; i < n; i++) {
      rocks[i] = Integer.parseInt(st.nextToken());
    }
    boolean[] isRoadNoNo = new boolean[n]; // isRoadNoNo[i] = true이면 i에서 i+1로 가는 도로가 사용 불가능함을 의미
    for (int i = 0; i < m; i++) {
      st = new StringTokenizer(br.readLine());
      int a = Integer.parseInt(st.nextToken()) - 1;
      int b = Integer.parseInt(st.nextToken()) - 1;
      if ((a == 0 && b == n - 1) || (b == 0 && a == n - 1)) {
        isRoadNoNo[n - 1] = true;
      } else {
        isRoadNoNo[Math.min(a, b)] = true; // 2, 1이면 isRoadNoNo[1] = true;
      }
    }

    long totalRocks = 0;
    if (m > 1) { // 공사 중인 구간이 1개 이하이면 와우도까지 돌을 안 놓아도 됨
      boolean[] visited = new boolean[n];
      for (int i = 0; i < n; i++) {
        if (!visited[i]) { // 갈 수 없는 강의장을 시작점으로 bfs
          ArrayDeque<Integer> dq = new ArrayDeque<>();
          dq.offerLast(i);
          visited[i] = true;
          int currMinRocks = rocks[i];

          while (!dq.isEmpty()) {
            int curr = dq.pollFirst();
            
            int right = (curr + 1) % n;
            if (!isRoadNoNo[curr] && !visited[right]) { // 현재 강의장의 오른쪽 강의실로 가는 길이 공사중이 아닐 경우
              visited[right] = true;
              dq.offerLast(right);
              currMinRocks = Math.min(currMinRocks, rocks[right]);
            }
            int left = (curr - 1 + n) % n;
            if (!isRoadNoNo[left] && !visited[left]) { // 현재 강의장의 왼쪽 강의실로 가는 길이 공사중이 아닐 경우
              visited[left] = true;
              dq.offerLast(left);
              currMinRocks = Math.min(currMinRocks, rocks[left]);
            }
          }
          totalRocks += currMinRocks;
          if (totalRocks > k) break;
        }
      }
    }
    System.out.println((totalRocks <= k) ? "YES" : "NO");
  }
}