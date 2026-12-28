import java.util.*;
import java.io.*;

public class Main {
    static int N, M;
    static ArrayList<Integer>[] graph, reverse;
    static int[] visitCnt;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        graph = new ArrayList[N];
        reverse = new ArrayList[N];
        visitCnt = new int[N];

        for(int i=0; i<N; i++){
            graph[i] = new ArrayList<>();
            reverse[i] = new ArrayList<>();
        }
        for(int i=0; i<M; i++){
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken())-1;
            int v = Integer.parseInt(st.nextToken())-1;
            graph[u].add(v);
            reverse[v].add(u);
        }
        st = new StringTokenizer(br.readLine());
        int S = Integer.parseInt(st.nextToken())-1;
        int T = Integer.parseInt(st.nextToken())-1;
        bfs(S, T, false);
        bfs(T, S, false);
        bfs(S, T, true);
        bfs(T, S, true);
        int answer = 0;
        for (int i=0; i<N; i++){
            if(visitCnt[i] == 4) answer++;
        }
        // System.out.println(Arrays.toString(visitCnt));
        System.out.println(answer);
    }

    private static void bfs(int s, int e, boolean rev){
        boolean[] visited = new boolean[N];
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        visited[s] = true;
        queue.offer(s);
        ArrayList<Integer>[] list = rev ? reverse : graph;

        while(!queue.isEmpty()){
            int curr = queue.poll();
            if(!rev && curr == e) continue;

            for(int nxt:list[curr]){
                if(visited[nxt]) continue;
                visited[nxt] = true;
                queue.offer(nxt);
                visitCnt[nxt]++;
            }
        }
    }
}

/*
S에서 갈 수 있는 점 찾기
T에서 갈 수 있는 점 찾기
S로 올 수 있는 점 찾기
T로 올 수 있는 점 찾기

출근할 떄 S는 여러번 방문 가능
*/