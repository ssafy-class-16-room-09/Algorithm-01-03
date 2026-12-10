import java.util.*;

class Solution {
    int[] dr = {0, 1, 0, -1};
    int[] dc = {1, 0, -1, 0};
    int[][] visited;
    
    public int solution(int[][] land) {
        int answer = 0;
        int r = land.length;
        int c = land[0].length;
        int[] oil = new int[c];
        ArrayList<int[]> cc = new ArrayList<>();
        visited = new int[r][c];
        
        for(int i=0; i<r; i++) {
            for(int j=0; j<c; j++) {
                if(visited[i][j]==1)
                    continue;
                if(land[i][j]==0)
                    continue;
                cc.add(bfs(i, j, land));
            }
        }
        
        for(int[] curr : cc) {
            int min = curr[1];
            int max = curr[2];
            
            for(int i=min; i<=max; i++)
                oil[i] += curr[0];
        }
        
        for(int curr : oil)
            answer = Math.max(answer, curr);
        
        return answer;
    }
    
    public int[] bfs(int sR, int sC, int[][] land) {
        int cnt=0;
        int maxC = sC;
        int minC = sC;
        Queue<int[]> q = new ArrayDeque<>();
        visited[sR][sC] = 1;
        q.offer(new int[]{sR, sC});
        cnt++;
        
        while(!q.isEmpty()) {
            int[] curr = q.poll();
            
            for(int i=0; i<4; i++) {
                int nr = curr[0] + dr[i];
                int nc = curr[1] + dc[i];
                
                if(nr<0 || nr>=visited.length || nc<0 || nc>=visited[0].length)
                    continue;
                else if(land[nr][nc]==0)
                    continue;
                else if(visited[nr][nc]==1)
                    continue;
                
                visited[nr][nc] = 1;
                q.offer(new int[]{nr, nc});
                minC = Math.min(minC, nc);
                maxC = Math.max(maxC, nc);
                cnt++;
            }
        }
        return new int[]{cnt, minC, maxC};
    }
}