import java.util.*;
import java.io.*;

public class Main {

    private static final char VISIT = '#';
    private static final char LEFT = 'L';
    private static final char RIGHT = 'R'; 
    private static final char ADVANCE = 'A';
    private static final int[] DR = { -1, 0, 1, 0 };
    private static final int[] DC = { 0, -1, 0, 1 };
    private static boolean[] isWall;
    private static boolean[] visited;
    private static ArrayList<Character> minCmd = new ArrayList<>();
    private static ArrayDeque<Character> cmd = new ArrayDeque<>();
    private static int totalVisitCount;
    private static int n, m;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        isWall = new boolean[n * m];
        visited = new boolean[n * m];
        totalVisitCount = 0;
        for (int i = 0; i < n; i++) {
            String map = br.readLine();
            for (int j = 0; j < m; j++) {
                if (map.charAt(j) == VISIT) {
                    isWall[i * m + j] = false; 
                    totalVisitCount++; // 방문해야 하는 칸의 개수
                } else {
                    isWall[i * m + j] = true;  // 방문하지 않은 곳은 벽으로 처리(방문할 수 없음)
                }
            }
        }

        int startR = n - 1;
        int startC = m - 1;
        int startDir = 0;
        for (int sr = n - 1; sr >= 0; sr--) {
            for (int sc = m - 1; sc >= 0; sc--) {
                if (isWall[sr * m + sc]) continue; // 시작점이 방문 불가능한 경우 제외
                for (int d = 0; d < 4; d++) {
                    int minCmdCount = minCmd.size(); // 이전 최소 명령어 개수
                    Arrays.fill(visited, false); // 방문 배열 초기화
                    visited[sr * m + sc] = true;
                    dfs(sr, sc, d, 1);

                    if (minCmdCount == 0 || minCmd.size() < minCmdCount) { // 아직 최소 명령어가 존재하지 않거나 이전보다 더 작은 개수로 방문 가능한 경우
                        startDir = d;
                        startR = sr + 1;
                        startC = sc + 1;
                    }
                }
            }
        }
        
        System.out.println(startR + " " + startC);
        System.out.println(changeDirIntToChar(startDir));
        for (char c : minCmd) {
            System.out.print(c);
        }
        System.out.println();
    }

    private static void dfs(int r, int c, int dir, int visitCount) {
        if (minCmd.size() != 0 && cmd.size() >= minCmd.size()) return; // 최소 명령어 수보다 현재까지 명령어 수가 더 많으면 탐색 종료

        boolean isEnd = true;
        for (int d = 0; d < 4; d++) {
            int nr = r + DR[d];
            int nc = c + DC[d];
            int nnr = nr + DR[d]; // 두 칸 이동
            int nnc = nc + DC[d];
            char changeDir = ' ';

            if ((dir + 2) % 4 == d) continue; // 왔던 방향으로 돌아갈 수 없음

            if (d != dir) { // 이동하던 방향이 아니라면 방향 전환 cmd 필요
                if ((dir + 1) % 4 == d) changeDir = LEFT; // 북서남동 순서니까
                else changeDir = RIGHT;
            }

            if (nnr < 0 || nnr >= n || nnc < 0 || nnc >= m) continue; // 두 칸 이동한 위치가 범위 밖이라면 불가능
            if (isWall[nr * m + nc] || visited[nr * m + nc]
                || isWall[nnr * m + nnc] || visited[nnr * m + nnc]) continue; // 다음 칸과 다다음칸이 모두 방문하지 않았고 이동할 수 있어야 함
            
            isEnd = false; // 세 방향 중 하나라도 가능하다면? 현재 위치에서 더 탐색할 곳이 있음
            
            visited[nr * m + nc] = true; // 다음 칸
            visited[nnr * m + nnc] = true; // 다다음 칸
            if (d != dir) cmd.offerLast(changeDir); // 방향 전환이 필요한 경우 cmd 추가
            cmd.offerLast(ADVANCE); // 두 칸 전진(현재 방향 또는 방향 전환 후 해당 방향으로)

            dfs(nnr, nnc, d, visitCount + 2);

            cmd.pollLast();
            if (d != dir) cmd.pollLast(); // 방향 전환에 썼던 명령어가 있다면 취소
            visited[nr * m + nc] = false;
            visited[nnr * m + nnc] = false;
        }

        if (isEnd) { // 현재 위치에서 더 이상 이동이 불가능하면
            if (visitCount != totalVisitCount) return; // 모든 곳을 방문했는지 체크
            minCmd = new ArrayList<>(cmd); // 최소 명령어 업데이트
        }
    }

    private static char changeDirIntToChar(int dir) { // 숫자 방향을 문자로 변환하는 함수
        switch (dir) {
            case 0: return '^';
            case 1: return '<';
            case 2: return 'v';
            case 3: return '>';
            default: return ' ';
        }
    }
}