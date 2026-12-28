import java.util.*;
import java.io.*;

public class Main {
  static int N;
  static long K;
  static int[] cost, parent;
  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());
    N = Integer.parseInt(st.nextToken());
    int M = Integer.parseInt(st.nextToken());
    K = Long.parseLong(st.nextToken());
    cost = new int[N];

    st = new StringTokenizer(br.readLine());
    for (int i=0; i<N; i++) cost[i] = Integer.parseInt(st.nextToken());
    if(M<2) {
      System.out.println("YES");
      return;
    }
    // 본인 오른쪽이 공사중인지
    boolean[] isConstruct = new boolean[N];
    for(int i=0; i<M; i++){
      st = new StringTokenizer(br.readLine());
      int u = Integer.parseInt(st.nextToken());
      int v = Integer.parseInt(st.nextToken());
      if(u>v){
        int tmp = u;
        u = v;
        v = tmp;
      }
      isConstruct[u==1 && v == N ? N-1 : u-1] = true;
    }

    parent = new int[N];
    for(int i=0; i<N; i++) parent[i] = i;

    for (int i=0; i<N; i++){
      if(isConstruct[i]) continue;
      union(i, i != N-1 ? i+1 : 0);
    }

    boolean[] visited = new boolean[N];
    long cnt = 0;
    for (int i=0; i<N; i++){
      int p = find(i);
      if(visited[p]) continue;
      visited[p] = true;
      cnt += cost[p];
    }
    
    System.out.println(cnt>K ? "NO" : "YES");
  }

  private static int find(int node){
    if (parent[node] != node) parent[node] = find(parent[node]);
    return parent[node];
  }

  private static void union(int u, int v){
    int ru = find(u), rv = find(v);
    if(ru == rv) return;
    if(cost[ru] > cost[rv]){
      int tmp = ru;
      ru = rv;
      rv = tmp;
    }
    parent[rv] = ru;
    cost[rv] = cost[ru];
  }


}

