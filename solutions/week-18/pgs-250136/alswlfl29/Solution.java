import java.util.*;

class Solution {
    private static int N, M; // 땅 세로 길이, 땅 가로 길이
    private static int[][] land;
    private static int[] visited; // 석유 캤냐?
    private static int oilNum; // 석유 덩어리 인덱스
    private static List<Integer> oilCount; // 석유 덩어리 개수
    
    private static int[] dr = {-1, 0, 1, 0};
    private static int[] dc = {0, -1, 0, 1};
    
    public int solution(int[][] land) {
        this.N = land.length;
        this.M = land[0].length;
        this.land = land;
        visited = new int[N*M];
        Arrays.fill(visited, -1);
        oilNum = 0;
        oilCount = new ArrayList<>();
        
        int answer = 0;
        for(int m=0; m<M; m++) { // 각 가로 탐색(시추관 관통)
            Set<Integer> searchArea = new HashSet<>(); // 탐색한 석유 덩어리 번호 집합
            int total = 0;
            for(int n=0; n<N; n++) {
                // System.out.println("n>" + n + ", land> " + land[n][m]);
                if(land[n][m] == 0) continue; // 땅인 경우
                int pos = n * M + m;
                // System.out.println("pos>" + visited[pos]);
                if(visited[pos] != -1) {
                    if(searchArea.contains(visited[pos])) continue; // 이미 석유 개수 구했고 아직 해당 석유 덩어리 더한 경우
                    total += oilCount.get(visited[pos]);
                    searchArea.add(visited[pos]);
                    continue;
                }
                // 아예 처음 석유를 만난 경우
                int oilN = bfs(n, m);
                // System.out.println("oil> " + oilN + "oilNum> " + oilNum);
                // System.out.println("count> " + oilCount.get(oilN));
                total += oilCount.get(oilN);
                searchArea.add(oilN);
            }
            answer = Math.max(answer, total);
        }

        return answer;
    }
    
    private static int bfs(int r, int c) {
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        int pos = r*M+c;
        
        queue.offer(pos);
        visited[pos] = oilNum;
        int count = 1;
        while(!queue.isEmpty()) {
            Integer oil = queue.poll();
            int cr = oil / M;
            int cc = oil % M;
            
            
            for(int d=0; d<4; d++) {
                int nr = cr + dr[d];
                int nc = cc + dc[d];
                if(nr < 0 || nc < 0 || nr >= N || nc >= M || visited[nr*M+nc] != -1 || land[nr][nc] == 0) continue; // 영역 벗어나거나 이미 방문한 배열인 경우
                count++;
                int nPos = nr * M + nc;
                queue.offer(nPos);
                visited[nPos] = oilNum;
            }
        }
        oilCount.add(count); // 해당 석유 덩어리의 총 개수
        return oilNum++;
    }
}
