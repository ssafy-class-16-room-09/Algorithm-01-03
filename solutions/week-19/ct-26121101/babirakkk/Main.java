import java.util.*;
import java.io.*;

public class Main {

    static int[] way;
    static int n, m;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        way = new int[n + 1];
        ArrayList<Integer>[] edges = new ArrayList[n + 1];
        ArrayList<Integer>[] revEdges = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            edges[i] = new ArrayList<>();
            revEdges[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int s = Integer.parseInt(st.nextToken());
            int e = Integer.parseInt(st.nextToken());
            edges[s].add(e);
            revEdges[e].add(s);
        }

        st = new StringTokenizer(br.readLine());
        int departure = Integer.parseInt(st.nextToken());
        int destination = Integer.parseInt(st.nextToken());

        bfs(departure, destination, edges);
        bfs(destination, -1, revEdges); // 출근길에는 집 들렀다 다시 가도 됨
        bfs(destination, departure, edges);              
        bfs(departure, -1, revEdges); // 퇴근길에도 회사 들렀다 다시 가도 됨          

        int count = 0;
        for (int i = 1; i <= n; i++) {
            if (i == departure || i == destination) continue;
            if (way[i] == 4) {
                count++;
            }
        }

        System.out.println(count);
        br.close();
    }

    private static void bfs(int start, int end, ArrayList<Integer>[] e) {
        ArrayDeque<Integer> dq = new ArrayDeque<>();
        dq.offerLast(start);
        boolean[] visited = new boolean[n + 1];
        visited[start] = true;

        while (!dq.isEmpty()) {
            int curr = dq.pollFirst();
            for (int next : e[curr]) {
                if (visited[next] || next == end) continue;
                visited[next] = true;
                way[next]++;
                dq.offerLast(next);
            }
        }
    }
}