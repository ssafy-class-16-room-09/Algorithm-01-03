import java.util.*;

public class Main {
    // 북, 서, 남, 동
    private static final int[] dr = {-1, 0, 1, 0};
    private static final int[] dc = {0, -1, 0, 1};
    private static final char[] dd = {'^', '<', 'v', '>'};

    private static int H, W;
    private static char[][] grid;
    private static int[] visited;
    private static int total = 0;

    private static int startR, startC;
    private static int len = Integer.MAX_VALUE;;
    private static int direction;
    private static String resultOrders;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        H = sc.nextInt();
        W = sc.nextInt();
        grid = new char[H][W];

        List<int[]> hashtagPos = new ArrayList<>();
        for (int i = 0; i < H; i++) {
            String line = sc.next();
            for (int j = 0; j < W; j++) {
                char item = line.charAt(j);
                if(item == '#') {
                    hashtagPos.add(new int[]{i, j});
                    total++;
                }
                grid[i][j] = line.charAt(j);
            }
        }
        // Please write your code here.
        for(int[] pos : hashtagPos) {
            for(int d=0; d<4; d++) {
                bfs(pos[0], pos[1], d);
            }
        }

        System.out.println((startR+1) + " " + (startC+1));
        System.out.println(dd[direction]);
        System.out.println(resultOrders);
    }

    private static void bfs(int r, int c, int dir) {
        visited = new int[H*W];
        ArrayDeque<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[]{r, c, dir});
        visited[r*W+c] = 1;
        int maxRoute = 0;
        List<String> orders = new ArrayList<>();
        while(!queue.isEmpty()) {
            int[] current = queue.poll();
            maxRoute = Math.max(maxRoute, visited[current[0]*W+current[1]]);
            for(int d=0; d<4; d++) {
                int nr = current[0] + dr[d];
                int nc = current[1] + dc[d];
                if(check(nr, nc)) continue;  // 영역 벗어나거나, 방문 이미 했거나, .인 경우
                if(current[2] == d) { // 같은 방향이면 A(2칸 전진)
                    visited[nr*W+nc] = visited[current[0]*W+current[1]] + 1;
                    if(!check(nr + dr[d], nc + dc[d])) { // 2번째 이동 시 영역 벗어나는 경우
                        nr += dr[d];
                        nc += dc[d];
                        visited[nr*W+nc] = visited[current[0]*W+current[1]] + 2;
                    }
                    queue.offer(new int[] {nr, nc, d});
                    orders.add("A");
                } else if((current[2]+1)%4 == d) { // 왼쪽 회전
                    queue.offer(new int[] {current[0], current[1], d});
                    orders.add("L");
                } else if((current[2] == 0 ? 3 : current[2]-1)%4 == d) { // 오른쪽 회전
                    queue.offer(new int[] {current[0], current[1], d});
                    orders.add("R");
                }
            }

        }
        if(total == maxRoute) {
            // 명령어 더 짧은 거 > 행 큰 거 > 열 큰 거
            if(orders.size() < len 
            || ((orders.size() == len) && (r > startR))
            || ((orders.size() == len) && (r == startR) && (c > startC))) { 
                startR = r;
                startC = c;
                direction = dir;
                resultOrders = String.join("", orders);
                len = resultOrders.length();
            }
        }
    }

    private static boolean check(int r, int c) {
        return r < 0 || c < 0 || r >= H || c >= W 
                || visited[r*W+c] > 0 || grid[r][c] == '.';
    }
}