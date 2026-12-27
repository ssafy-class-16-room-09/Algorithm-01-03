import java.util.*;
import java.io.*;

public class Main {
    static int N, M;
    static ArrayList<Integer>[] graph;
    static ArrayList<Integer>[] reverseGraph;

    public static void main(String[] args) {
        FastReader fr = new FastReader();

        N = fr.nextInt();
        M = fr.nextInt();

        graph = new ArrayList[N+1];
        reverseGraph = new ArrayList[N+1];

        for(int i=1; i<=N; i++) {
            graph[i] = new ArrayList<>();
            reverseGraph[i] = new ArrayList<>();
        }

        for(int i=0; i<M; i++) {
            int from = fr.nextInt();
            int to = fr.nextInt();

            graph[from].add(to);
            reverseGraph[to].add(from);
        }

        int S = fr.nextInt();
        int T = fr.nextInt();

        boolean[] fromS = bfs(graph, S, T);
        boolean[] fromT = bfs(graph, T, S);
        boolean[] toS = bfs(reverseGraph, S, -1);
        boolean[] toT = bfs(reverseGraph, T, -1);

        int answer = 0;

        for(int i=1; i<=N; i++) {
            if(i==S || i==T)
                continue;

            if(fromS[i] && fromT[i] && toS[i] && toT[i])
                answer++;
        }

        System.out.println(answer);
    }

    static boolean[] bfs(ArrayList<Integer>[] graph, int start, int end) {
        boolean[] visited = new boolean[N+1];
        ArrayDeque<Integer> q = new ArrayDeque<>();

        q.offer(start);
        visited[start] = true;

        while(!q.isEmpty()) {
            int curr = q.poll();

            for(int next : graph[curr]) {
                if(next==end)
                    continue;

                if(visited[next])
                    continue;

                visited[next] = true;
                q.offer(next);
            }
        }

        return visited;
    }

    static class FastReader {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        String next() {
            while(st==null || !st.hasMoreTokens()) {
                try {
                    st = new StringTokenizer(br.readLine());
                } catch(IOException e) {
                    throw new RuntimeException(e);
                }
            }

            return st.nextToken();
        }

        int nextInt() {
            return Integer.parseInt(next());
        }
    }
}