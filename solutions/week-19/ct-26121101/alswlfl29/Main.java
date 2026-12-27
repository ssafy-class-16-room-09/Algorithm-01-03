import java.util.*;

public class Main {
    private static int n, m; // 정점과 간선 수
    private static List<Integer>[] edges; // 간선 정보
    private static List<Integer>[] reverseEdges; // 반대 간선 정보
    private static boolean[][] visited; // 방문 배열

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt(); // 정점 수
        m = sc.nextInt(); // 간선 수

        edges = new ArrayList[n+1];
        reverseEdges = new ArrayList[n+1];
        for(int i=1; i<=n; i++) {
            edges[i] = new ArrayList<>(); // 초기화
            reverseEdges[i] = new ArrayList<>();
        }
        for (int i = 0; i < m; i++) {
            int x = sc.nextInt();
            int y = sc.nextInt();
            edges[x].add(y);
            reverseEdges[y].add(x);
        }
        int S = sc.nextInt(); // 집 위치
        int T = sc.nextInt(); // 회사 위치

        // Please write your code here.
        visited = new boolean[n+1][4];

        bfs(S, T, edges, 0); // S -> i (출근)
        bfs(T, 0, reverseEdges, 1); // i -> T(출근)
        bfs(T, S, edges, 2); // T -> i(퇴근)
        bfs(S, 0, reverseEdges, 3); // i -> S(퇴근)

        int answer = 0; // 출퇴근길에 모두 방문 가능한 점
        for(int i=1; i<=n; i++) {
            if(i == S || i == T) continue; // 집 혹은 회사이면 패쓰
            if(visited[i][0] && visited[i][1] && visited[i][2] && visited[i][3]) answer++;
        }

        System.out.println(answer);
    }

    private static void bfs(int start, int end, List<Integer>[] list, int v) {
        ArrayDeque<Integer> deque = new ArrayDeque<>();
        deque.offer(start); // 시작 위치
        visited[start][v] = true;
        while(!deque.isEmpty()) {
            int current = deque.poll(); // 현재 위치

            if(current == end) continue; // 도착지 도달한 경우

            for(int connect : list[current]) {
                if(visited[connect][v]) continue; // 이미 방문한 경우
                visited[connect][v] = true;
                deque.offer(connect);
            }
        }
    }
}