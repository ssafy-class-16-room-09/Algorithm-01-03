import java.util.*;
import java.io.*;

public class Main {

    static ArrayList<Integer>[] edges;
    static ArrayDeque<Integer> dq = new ArrayDeque<>();
    static boolean[][] visited;
    static int n, m;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        boolean[] wayToWork = new boolean[n + 1];
        boolean[] wayHome = new boolean[n + 1];
        edges = new ArrayList[n + 1];
        visited = new boolean[n + 1][n + 1];
        for (int i = 1; i <= n; i++) {
            edges[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int s = Integer.parseInt(st.nextToken());
            int e = Integer.parseInt(st.nextToken());
            edges[s].add(e);
        }

        st = new StringTokenizer(br.readLine());
        int departure = Integer.parseInt(st.nextToken());
        int destination = Integer.parseInt(st.nextToken());

        dfs(departure, destination, wayToWork);
        initializeVisited();
        dfs(destination, departure, wayHome);

        int count = 0;
        for (int i = 1; i <= n; i++) {
            if (i == departure || i == destination) continue;
            if (wayToWork[i] && wayHome[i]) {
                count++;
            }
        }

        System.out.println(count);
        br.close();
    }

    private static void dfs(int curr, int dest, boolean[] way) {
        if (curr == dest) {
            while (!dq.isEmpty()) {
                way[dq.pollFirst()] = true; // 지나온 경로에 있는 노드들을 모두 방문 처리
            }
            return;
        }

        for (int next : edges[curr]) {
            if (visited[curr][next]) continue;

            visited[curr][next] = true;
            dq.offerLast(next);
            dfs(next, dest, way);
            // if (!dq.isEmpty() && dq.getLast() == next) dq.pollLast(); // 목적지에 도달하지 못해서 큐에 여전히 남아있는 경우 직접 제거
            // visited[curr][next] = false;
        }
    }

    private static void initializeVisited() {
        for (int i = 1; i <= n; i++) {
            Arrays.fill(visited[i], false);
        }
    }
}