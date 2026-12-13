import java.util.*;

class Solution {
    int[][] land, visited;
    int N, M;
    ArrayList<Integer> groups;
    int[] dr = new int[] {-1, 1, 0, 0};
    int[] dc = new int[] {0, 0, -1, 1};
    
    public int solution(int[][] land) {
        int answer = 0;
        this.land = land;
        N = land.length;
        M = land[0].length;
        visited = new int[N][M];
        groups = new ArrayList<>();
        for (int[] row:visited) Arrays.fill(row, -1);
        
        int idx = 0;
        for (int c=0; c<M; c++){
            HashSet<Integer> set = new HashSet<>();
            for (int r=0; r<N; r++){
                if (land[r][c] == 1 && visited[r][c] == -1) groups.add(bfs(r, c, idx++));
                if(visited[r][c] != -1) set.add(visited[r][c]);
            }
            int cnt = 0;
            for (int i:set) cnt += groups.get(i);
            answer = Math.max(answer, cnt);
        }
        
        
        return answer;
    }
    
    private int bfs(int r, int c, int idx){
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        queue.offer(r*M+c);
        visited[r][c] = idx;
        int res = 0;
        
        while (!queue.isEmpty()){
            int curr = queue.poll();
            r = curr/M;
            c = curr%M;
            res++;
            for (int d=0; d<4; d++){
                int nr=r+dr[d], nc=c+dc[d];
                if(nr<0 || nr>=N || nc<0 || nc>=M) continue;
                if(land[nr][nc] == 0 || visited[nr][nc] != -1) continue;
                visited[nr][nc] = idx;
                queue.offer(nr*M+nc);
            }
        }
        
        return res;
    }
}

/*
r, c <= 500


*/