import java.util.*;
import java.io.*;

public class Main {
    private static int N, M;
    private static long K;
    private static int[] rocks;
    private static int[] parent;
    public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      StringTokenizer st = new StringTokenizer(br.readLine());
      N = Integer.parseInt(st.nextToken()); // 강의동 수
      M = Integer.parseInt(st.nextToken()); // 공사구간 수
      K = Long.parseLong(st.nextToken()); // 가진 돌의 수
      st = new StringTokenizer(br.readLine());
      rocks = new int[N+1];
      for(int n=1; n<=N; n++) rocks[n] = Integer.parseInt(st.nextToken()); // 각 강의동에서 와우도까지의 돌의 수

      if(M == 0) { // 공사 구간이 없는 경우 한 번에 모든 강의동 방문 가능
        System.out.println("YES");
        return;
      }

      int[] list = new int[N+1]; // 연결 상태
      for(int i=1; i<N; i++) list[i] = i+1;
      list[N] = 1;
      parent = new int[N+1];
      for(int i=1; i<=N; i++) parent[i] = i; // 유니온 파인드를 위한 부모 배열 초기화
      for(int m=0; m<M; m++) {
        st = new StringTokenizer(br.readLine());
        int i = Integer.parseInt(st.nextToken());
        int j = Integer.parseInt(st.nextToken());
        if(Math.abs(i-j) == 1) { // 1번과 마지막 강의동 제외한 나머지 강의동
          list[Math.min(i, j)] = -1; // 연결 끊기
        } else { // 1번과 마지막 강의동
          list[Math.max(i, j)] = -1; // 연결 끊기
        }
      }
    
      for(int i=1; i<N; i++) {
        if(list[i] != -1) { // 연결되어있는 강의동 합치기
          union(i, i+1);
        }
      }
      if(list[N] != -1) {
        union(N, 1); // 마지막 강의동과 1번 강의동 연결되어있으면 합치기
      }

      boolean[] visited = new boolean[N+1];
      int area = 0; // 끊긴 구간 개수
      long total = 0; // 와우도를 이용한 필요한 돌의 개수
      for(int i=1; i<=N; i++) {
        int p = find(i); // 경로 압축으로 부모 노드 찾기
        if(visited[p]) continue; // 이미 와우도 연결한 경우는 패쓰
        visited[p] = true;
        area++; // 구간 더하기
        total += rocks[p];
      }
      
      // 끊긴 구간이 1개이거나(한 번에 연결 가능), 필요한 돌의 개수가 K개 이하인 경우 YES
      if(area == 1 || total <= K) System.out.println("YES");
      else System.out.println("NO");
    }

    private static int find(int v) {
      if(v == parent[v]) return v;
      return parent[v] = find(parent[v]);
    }

    private static void union(int a, int b) {
      int fa = find(a);
      int fb = find(b);

      if(rocks[fa] <= rocks[fb]) parent[fb] = fa; // 와우도까지의 돌의 개수가 더 적은 강의동을 부모로 선택
      else parent[fa] = fb;
    }
}